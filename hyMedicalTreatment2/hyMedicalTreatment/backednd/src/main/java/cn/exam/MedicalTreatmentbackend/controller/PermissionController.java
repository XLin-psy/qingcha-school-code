package cn.exam.MedicalTreatmentbackend.controller;

import cn.exam.MedicalTreatmentbackend.service.PermissionService;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 权限菜单控制器
 * 提供根据用户角色获取对应菜单权限的功能
 */
@Api(tags = "权限管理")
@RestController
@RequestMapping("/api/permissions")
public class PermissionController {
    @Autowired
    private PermissionService permissionService;
    /**
     * 根据角色名称获取权限菜单列表
     * @param roleName 角色名称
     * @return 包含权限菜单列表的响应
     */
    @ApiOperation(value = "获取权限菜单", notes = "根据角色名称获取对应的权限菜单列表")
    @GetMapping
    public Msg getAllPermission(String roleName) {
        return Msg.success().data("permissions", permissionService.getAllPermission(roleName));
    }
}
