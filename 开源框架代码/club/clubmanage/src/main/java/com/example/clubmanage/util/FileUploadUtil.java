package com.example.clubmanage.util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public class FileUploadUtil {
    private static final Logger logger = LoggerFactory.getLogger(FileUploadUtil.class);

    public static String saveFile(String uploadDir, MultipartFile file) throws IOException {
        logger.info("开始保存文件，文件名: {}", file.getOriginalFilename());
        // 确保上传目录存在
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // 生成唯一文件名
        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String uniqueFilename = UUID.randomUUID().toString() + fileExtension;

        // 保存文件
        Path filePath = uploadPath.resolve(uniqueFilename);
        try {
            Files.copy(file.getInputStream(), filePath);
            logger.info("文件保存成功，保存路径: {}", filePath);
            return uniqueFilename;
        } catch (IOException e) {
            logger.error("文件保存失败，文件名: {}", file.getOriginalFilename(), e);
            throw e;
        }
    }
}