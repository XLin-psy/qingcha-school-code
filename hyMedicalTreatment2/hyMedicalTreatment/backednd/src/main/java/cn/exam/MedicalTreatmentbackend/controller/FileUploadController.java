package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.service.FileUploadService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.security.RolesAllowed;

/**
 * 文件上传控制器
 * 提供文件上传功能，将上传的文件保存到服务器本地并返回文件访问URL
 */
@Api(tags = "文件上传管理")
@RestController
@RequestMapping("/api/base/upload")
@CrossOrigin
public class FileUploadController {

    @Autowired
    private FileUploadService fileUploadService;

    /**
     * 文件上传接口
     *
     * @param file 要上传的文件对象
     * @return 包含文件访问URL的响应
     */
    @ApiOperation(value = "文件上传", notes = "管理员和医生角色可操作")
    @RolesAllowed({"1","2"})
    @PostMapping
    public Msg fileUpload(MultipartFile file) {
        return fileUploadService.upload(file);
    }
}
