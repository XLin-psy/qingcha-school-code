package unit;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import java.net.URI;
import java.net.http.*;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 培训接口的端到端测试类
 * 测试API完整生命周期及边界条件
 */
class TrainingAPITest {

    private static final String BASE_URL = "http://localhost:8080/api/trainings"; // 基础API地址
    private static final HttpClient httpClient = HttpClient.newHttpClient(); // HTTP客户端
    private static final ObjectMapper objectMapper = new ObjectMapper(); // JSON序列化工具
    private static Long createdTrainingId; // 存储测试中创建的培训记录ID

    /**
     * 完整生命周期测试：创建→查询→更新→删除
     * 验证API核心功能的正确性
     */
    @Test
    @Order(1)
    @DisplayName("完整生命周期测试")
    void testFullLifecycle() throws Exception {
        // 生成随机测试数据（避免数据冲突）
        int randomId = ThreadLocalRandom.current().nextInt(1000, 9999);
        Map<String, Object> testData = new HashMap<>();
        testData.put("name", "Java测试课程" + randomId); // 随机名称
        testData.put("description", "JDK17测试课程");
        testData.put("trainer", "Java测试员");
        testData.put("duration", "3小时");
        testData.put("location", "Java虚拟会议室");

        // 1. 创建培训记录
        HttpRequest createRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(testData)))
                .build();

        HttpResponse<String> createResponse = httpClient.send(createRequest, BodyHandlers.ofString());
        assertEquals(201, createResponse.statusCode(), "创建培训应返回201状态码"); // 断言1：验证创建成功状态码

        // 解析创建响应，获取ID
        Map<String, Object> createdTraining = objectMapper.readValue(createResponse.body(), Map.class);
        createdTrainingId = Long.parseLong(createdTraining.get("id").toString());
        assertNotNull(createdTrainingId, "创建响应应包含有效ID"); // 断言2：验证ID非空

        // 2. 查询刚创建的培训记录
        HttpRequest getRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + createdTrainingId))
                .GET()
                .build();

        HttpResponse<String> getResponse = httpClient.send(getRequest, BodyHandlers.ofString());
        assertEquals(200, getResponse.statusCode(), "查询存在的培训应返回200状态码"); // 断言3：验证查询成功状态码
        Map<String, Object> fetchedTraining = objectMapper.readValue(getResponse.body(), Map.class);
        assertEquals(testData.get("name"), fetchedTraining.get("name"), "查询结果名称应与创建时一致"); // 断言4：验证名称一致性

        // 3. 更新培训记录
        Map<String, Object> updateData = new HashMap<>();
        updateData.put("name", "更新后的Java课程");
        updateData.put("duration", "4小时");

        HttpRequest updateRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + createdTrainingId))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(updateData)))
                .build();

        HttpResponse<String> updateResponse = httpClient.send(updateRequest, BodyHandlers.ofString());
        assertEquals(200, updateResponse.statusCode(), "更新培训应返回200状态码"); // 断言5：验证更新成功状态码

        // 验证更新后的内容
        HttpResponse<String> updatedResponse = httpClient.send(getRequest, BodyHandlers.ofString());
        Map<String, Object> updatedTraining = objectMapper.readValue(updatedResponse.body(), Map.class);
        assertEquals(updateData.get("name"), updatedTraining.get("name"), "更新后的名称应与修改一致"); // 断言6：验证更新生效

        // 4. 删除培训记录
        HttpRequest deleteRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + createdTrainingId))
                .DELETE()
                .build();

        HttpResponse<String> deleteResponse = httpClient.send(deleteRequest, BodyHandlers.ofString());
        assertEquals(204, deleteResponse.statusCode(), "删除成功应返回204状态码"); // 断言7：验证删除成功状态码

        // 验证数据已删除
        HttpResponse<String> verifyResponse = httpClient.send(getRequest, BodyHandlers.ofString());
        assertEquals(404, verifyResponse.statusCode(), "删除后查询应返回404状态码"); // 断言8：验证数据不存在
    }

    /**
     * 边界条件测试：空搜索、无效ID、无效数据、SQL注入
     * 验证API对异常输入的处理能力
     */
    @Test
    @Order(2)
    @DisplayName("边界条件测试")
    void testBoundaryConditions() throws Exception {
        // 1. 空搜索测试（验证返回所有数据或默认数据）
        HttpRequest emptySearchRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/search?keyword="))
                .GET()
                .build();

        HttpResponse<String> emptySearchResponse = httpClient.send(emptySearchRequest, BodyHandlers.ofString());
        assertEquals(200, emptySearchResponse.statusCode(), "空搜索请求应返回200状态码"); // 断言9：验证空搜索状态码
        List<?> emptyResults = objectMapper.readValue(emptySearchResponse.body(), List.class);
        assertTrue(emptyResults.size() > 0, "空搜索应返回非空结果列表"); // 断言10：验证空搜索返回数据

        // 2. 无效ID查询测试（验证404响应）
        HttpRequest invalidIdRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/999999"))
                .GET()
                .build();

        HttpResponse<String> invalidIdResponse = httpClient.send(invalidIdRequest, BodyHandlers.ofString());
        assertEquals(404, invalidIdResponse.statusCode(), "无效ID查询应返回404状态码"); // 断言11：验证无效ID处理

        // 3. 无效数据创建测试（缺少必填字段）
        Map<String, Object> invalidData = Map.of("name", "无效数据"); // 缺少description等必填字段
        HttpRequest invalidCreateRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(invalidData)))
                .build();

        HttpResponse<String> invalidCreateResponse = httpClient.send(invalidCreateRequest, BodyHandlers.ofString());
        assertTrue(invalidCreateResponse.statusCode() >= 400, "无效数据请求应返回4xx错误"); // 断言12：验证输入验证

        // 4. SQL注入测试（验证参数过滤）
        HttpRequest sqlInjectionRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/search?keyword=' OR '1'='1")) // 恶意查询参数
                .GET()
                .build();

        HttpResponse<String> sqlInjectionResponse = httpClient.send(sqlInjectionRequest, BodyHandlers.ofString());
        assertEquals(200, sqlInjectionResponse.statusCode(), "SQL注入测试应正常返回200状态码"); // 断言13：验证请求成功
        List<?> injectionResults = objectMapper.readValue(sqlInjectionResponse.body(), List.class);
        assertEquals(0, injectionResults.size(), "SQL注入测试应返回空结果，避免数据泄露"); // 断言14：验证无注入漏洞
    }

    /**
     * 测试类后置处理：清理测试数据
     * 确保测试数据不会污染后续测试
     */
    @AfterAll
    static void cleanUp() throws Exception {
        if (createdTrainingId != null) {
            // 删除测试中创建的培训记录（即使测试中途失败）
            HttpRequest deleteRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + createdTrainingId))
                    .DELETE()
                    .build();
            httpClient.send(deleteRequest, BodyHandlers.ofString());
        }
    }
}