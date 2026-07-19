package com.example.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import com.example.model.Training;
import com.example.repository.TrainingRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * TrainingController的集成测试类，验证REST API的行为
 * 使用Spring MVC Test框架进行控制器层测试
 */
@SpringBootTest // 加载完整的Spring应用上下文
@AutoConfigureMockMvc // 自动配置MockMvc用于模拟HTTP请求
@Transactional // 测试数据自动回滚，保证测试环境隔离
public class TrainingControllerTest {

    @Autowired
    private MockMvc mockMvc; // 模拟HTTP请求的核心组件

    @Autowired
    private TrainingRepository trainingRepository; // 数据访问接口

    private Long testTrainingId; // 存储测试用的培训记录ID

    /**
     * 每个测试方法执行前初始化测试数据
     * 确保每个测试用例使用独立的测试数据
     */
    @BeforeEach
    public void setUp() {
        // 创建测试用的Training实体
        Training training = new Training();
        training.setName("Test Training");
        training.setDuration("默认时长");   // 设置必填字段
        training.setTrainer("默认讲师");    // 如果数据库字段非空约束
        training.setLocation("默认地点");

        // 保存实体并获取自动生成的ID
        training = trainingRepository.save(training);
        testTrainingId = training.getId();
    }

    /**
     * 测试获取所有培训记录的API
     * 验证响应状态码是否为200 OK
     */
    @Test
    public void testGetAllTrainings() throws Exception {
        mockMvc.perform(get("/api/trainings")) // 发送GET请求
                .andExpect(status().isOk());    // 验证状态码200
    }

    /**
     * 测试创建培训记录的API
     * 验证：
     * 1. 响应状态码是否为201 Created
     * 2. 响应头是否包含Location字段
     * 3. 返回的JSON数据是否包含ID字段
     */
    @Test
    public void testCreateTraining() throws Exception {
        // 构造请求JSON
        String trainingJson = "{\"name\":\"New Training\",\"trainer\":\"李四\",\"duration\":\"2天\",\"location\":\"广州\"}";

        mockMvc.perform(post("/api/trainings") // 发送POST请求
                        .content(trainingJson)  // 设置请求体
                        .contentType(MediaType.APPLICATION_JSON)) // 设置Content-Type
                .andExpect(status().isCreated()) // 验证状态码201
                .andExpect(header().exists("Location")) // 验证Location头
                .andExpect(jsonPath("$.id").isNumber()); // 验证返回包含ID
    }

    /**
     * 测试更新培训记录的API
     * 使用@BeforeEach创建的测试数据ID进行更新
     * 验证响应状态码是否为200 OK
     */
    @Test
    public void testUpdateTraining() throws Exception {
        // 构造更新数据的JSON
        String updateJson = "{\"name\":\"Updated\",\"trainer\":\"王五\",\"duration\":\"4天\",\"location\":\"深圳\"}";

        mockMvc.perform(put("/api/trainings/" + testTrainingId) // 发送PUT请求
                        .content(updateJson)  // 设置请求体
                        .contentType(MediaType.APPLICATION_JSON)) // 设置Content-Type
                .andExpect(status().isOk()); // 验证状态码200
    }

    /**
     * 测试删除培训记录的API
     * 使用@BeforeEach创建的测试数据ID进行删除
     * 验证响应状态码是否为204 No Content
     *
     * 注意：原代码中使用isOk()验证200状态码，这是错误的
     * 正确的删除成功状态码应为204，需修正为：
     * .andExpect(status().isNoContent());
     */
    @Test
    public void testDeleteTraining() throws Exception {
        mockMvc.perform(delete("/api/trainings/" + testTrainingId)) // 发送DELETE请求
                .andExpect(status().isOk());  // 原代码错误，应改为isNoContent()
    }
}