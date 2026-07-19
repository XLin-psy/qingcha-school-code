package com.example.keshe.controller;

import com.example.keshe.entity.Fireman;
import com.example.keshe.service.FiremanService;
import com.example.keshe.util.FileUploadUtil;
import com.example.keshe.util.PageResult;
import com.example.keshe.util.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * 2. 控制器类：消防员管理API
 * 路径前缀：/api/firemen
 * @RestController 作用：
 *  * 1. 组合注解 = @Controller + @ResponseBody
 *  * 2. 标记该类为RESTful风格控制器，方法返回值自动序列化为JSON
 *  * 3. 替代传统@Controller + @ResponseBody组合，简化开发
 * 职责：处理HTTP请求，调用Service层，返回统一格式响应
 * 特性：RESTful风格，统一异常处理，文件上传支持
 * @RequestMapping 作用：
 *  * 1. 设置类级路径前缀，所有方法路径均基于此前缀
 *  * 2. 示例：类路径为/api/firemen，方法路径/list → 完整URL为/api/firemen/list
 *  * 3. 支持HTTP方法、请求头、请求参数等条件限制（本类未使用）
 */
@RestController
@RequestMapping("/api/firemen")
public class FiremanController {
    private static final Logger logger = LoggerFactory.getLogger(FiremanController.class); // 3. 日志记录器
    // 依赖注入注解：@Autowired（注入Service层） + @Value（注入配置）
    @Autowired private FiremanService firemanService; // 4. 注入服务层，处理核心业务逻辑
    @Value("${file.upload-dir}") private String uploadDir; // 5. 注入文件上传目录（从配置文件读取）


    /**
     * 6. 获取所有消防员（无分页）
     * 路径：GET /api/firemen/list
     * 响应：Result<List<Fireman>> 包含所有消防员信息
     */
    /**
     * @GetMapping作用：
     * 1. 处理GET请求，路径为/api/firemen/list
     * 2. 等价于@RequestMapping(method = RequestMethod.GET, path = "/list")
     * 3. 返回Result.success()封装的JSON数据（@RestController自动处理）
     */
    @GetMapping("/list")
    public Result<List<Fireman>> getFiremanList() {
        return Result.success(firemanService.findAllFiremen()); // 直接调用Service层全量查询
    }

    /**
     * 7. 分页查询（带搜索）
     * 路径：GET /api/firemen/page
     * 参数：
     * - pageNum: 当前页码（默认1）
     * - pageSize: 每页数量（默认10）
     * - search: 搜索关键词（默认空，模糊匹配姓名/电话）
     * 响应：PageResult 包含数据列表、总记录数、分页参数
     * * @PathVariable 作用：
     *      * 1. 绑定URL路径中的占位符（如/{id}）到方法参数
     *      * 2. 示例：URL为/api/firemen/123 → id=123
     *      * 3. 支持自定义参数名：@PathVariable("customId") Integer id（默认同名绑定）
     *      */
    @GetMapping("/page")
    public Result<PageResult<Fireman>> getFiremenByPage(
            @RequestParam(defaultValue = "1") int pageNum,  // 页码，默认第1页
            @RequestParam(defaultValue = "10") int pageSize, // 每页大小，默认10条
            @RequestParam(defaultValue = "") String search) { // 搜索关键词，默认空
        List<Fireman> firemen = firemanService.findFiremenByPage(pageNum, pageSize, search);
        int total = firemanService.getTotalCount(search); // 获取总记录数
        // 封装分页结果（自定义PageResult包含数据+分页元信息）
        PageResult<Fireman> pageResult = new PageResult<>(firemen, total, pageNum, pageSize);
        return Result.success(pageResult);
    }



    /**
     * 8. 根据ID查询单个消防员
     * 路径：GET /api/firemen/{id}
     * 参数：@PathVariable id 消防员ID
     * 响应：
     * - 存在：Result<Fireman> 包含详细信息
     * - 不存在：Result.error("消防员不存在")
     */
    @GetMapping("/{id}")
    public Result<Fireman> getFiremanById(@PathVariable Integer id) {
        Fireman fireman = firemanService.findFiremanById(id);
        return fireman != null ? Result.success(fireman) : Result.error("消防员不存在");
    }


    /**
     * 9. 新增消防员
     * 路径：POST /api/firemen
     * 请求体：Fireman对象（JSON格式，不含ID）
     * 响应：
     * - 成功：Result.success("添加成功")
     * - 失败：Result.error（数据库异常等）
     * @PostMapping 处理新增消防员（请求体参数）
     *      * @RequestBody 作用：
     *      * 1. 读取请求体（Request Body），自动将JSON转换为Java对象
     *      * 2. 支持复杂对象、集合等类型（需Jackson库支持）
     */
    @PostMapping
    public Result<String> addFireman(@RequestBody Fireman fireman) {
        int result = firemanService.addFireman(fireman); // Service返回受影响行数
        return result > 0 ? Result.success("添加成功") : Result.error("添加失败");
    }

    /**
     * 10. 更新消防员（全量更新）
     * 路径：PUT /api/firemen
     * 请求体：Fireman对象（必须包含ID）
     * 校验：强制检查ID是否存在，避免无效更新
     * 响应：根据Service返回结果判断成功/失败
     * * @RequestBody 作用：
     *      * 1. 接收JSON数组作为删除的ID列表（如：[1,2,3]）
     *      * 2. 与单删除的区别：批量操作通过请求体传递多个ID，避免URL过长
     */
    @PutMapping
    public Result<String> updateFireman(@RequestBody Fireman fireman) {
        if (fireman == null || fireman.getId() == null) { // 强制校验ID（幂等性保障）
            return Result.error("更新失败，缺少必要参数（ID）");
        }
        int result = firemanService.updateFireman(fireman);
        return result > 0 ? Result.success("更新成功") : Result.error("更新失败");
    }

    /**
     * 11. 单个删除
     * 路径：DELETE /api/firemen/{id}
     * 参数：@PathVariable id 消防员ID
     * 响应：根据删除结果返回状态
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteFireman(@PathVariable Integer id) {
        int result = firemanService.deleteFireman(id);
        return result > 0 ? Result.success("删除成功") : Result.error("删除失败");
    }

    /**
     * 12. 批量删除
     * 路径：DELETE /api/firemen/batch
     * 请求体：List<Integer> ids 消防员ID列表
     * 优化：Service层使用批量SQL（非循环单删），提升性能
     */
    @DeleteMapping("/batch")
    public Result<String> batchDeleteFiremen(@RequestBody List<Integer> ids) {
        int result = firemanService.batchDeleteFiremen(ids);
        return result > 0 ? Result.success("批量删除成功（影响" + result + "条）")
                : Result.error("批量删除失败");
    }

    /**
     * 13. 模糊搜索（支持姓名/电话）
     * 路径：GET /api/firemen/search?keyword=张三
     * 参数：keyword 搜索关键词（必填）
     * 响应：匹配的消防员列表
     */
    @GetMapping("/search")
    public Result<List<Fireman>> searchFiremen(@RequestParam String keyword) {
        return Result.success(firemanService.searchFiremen(keyword));
    }


    /**
     * 14. 上传消防员照片
     * 路径：POST /api/firemen/uploadPhoto
     * 请求：MultipartFile file 照片文件（表单上传）
     * 处理：
     * 1. 校验文件非空
     * 2. 调用工具类保存到uploadDir
     * 3. 返回文件相对路径（供前端展示）
     * 异常：记录日志并返回友好错误
     */
    @PostMapping("/uploadPhoto")
    public Result<String> uploadPhoto(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) { // 前端校验的补充（防止空文件）
            return Result.error("请选择要上传的照片");
        }
        try {
            String photoPath = FileUploadUtil.saveFile(uploadDir, file); // 工具类封装存储逻辑
            return Result.success(photoPath); // 返回相对路径（如：/uploads/2023/10/xxx.jpg）
        } catch (IOException e) {
            logger.error("文件上传失败：{}", e.getMessage(), e); // 记录完整堆栈信息
            return Result.error("照片上传失败：" + e.getMessage()); // 返回用户友好信息
        }
    }
}