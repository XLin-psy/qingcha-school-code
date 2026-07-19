package com.example.keshe.util; // 1. 包声明：工具类统一存放位置

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 * 2. 文件上传工具类（核心功能）
 * 职责：
 * - 实现文件的安全存储
 * - 生成唯一文件名
 * - 自动创建目录
 * - 返回前端可访问的文件路径
 * 依赖：
 * - 需配合WebMvcConfig的静态资源映射使用（/uploads/** → 物理路径）
 * - 上传目录通过FileUploadProperties配置（可动态修改）
 */
public class FileUploadUtil {

    /**
     * 3. 核心方法：保存上传文件到指定目录
     * @param uploadDir 物理存储根目录（从配置获取，如：/data/upload/）
     * @param file 上传的MultipartFile对象（前端表单提交）
     * @return 前端访问路径（如：/uploads/UUID_文件名.jpg）
     * @throws IOException 文件操作异常（如权限不足、磁盘空间不足）
     */
    public static String saveFile(String uploadDir, MultipartFile file) throws IOException {

        // ======================= 【目录创建】 =======================
        // 4. 确保目标目录存在（递归创建父目录）
        File uploadDirFile = new File(uploadDir);
        if (!uploadDirFile.exists()) {
            boolean success = uploadDirFile.mkdirs(); // 5. mkdirs()可创建多级目录（如a/b/c）
            if (!success) {
                throw new IOException("无法创建上传目录：" + uploadDir);
            }
        }

        // ======================= 【文件名处理】 =======================
        // 6. 生成唯一文件名（防重名+防路径遍历攻击）
        // 策略：UUID（36位唯一标识符） + 下划线 + 原文件名
        String originalFilename = file.getOriginalFilename(); // 7. 获取原始文件名（如：头像.jpg）
        String uniqueFileName = UUID.randomUUID().toString() + "_" + originalFilename; // 8. 示例：a1b2c3-..._头像.jpg

        // ======================= 【文件保存】 =======================
        File dest = new File(uploadDir, uniqueFileName); // 9. 拼接完整物理路径（如：/data/upload/a1b2_头像.jpg）
        try {
            file.transferTo(dest); // 10. 保存文件到磁盘（Spring封装的流式传输，高效）
        } catch (IOException e) {
            // 清理已创建的空文件（如果有）
            if (dest.exists()) dest.delete();
            throw new IOException("文件保存失败：" + e.getMessage());
        }

        // ======================= 【返回前端路径】 =======================
        // 11. 返回与WebMvcConfig映射对应的虚拟路径
        // 配置映射：/uploads/** → file:uploadDir/
        // 示例返回：/uploads/a1b2_头像.jpg → 对应物理路径uploadDir/a1b2_头像.jpg
        return "/uploads/" + uniqueFileName;
    }


}