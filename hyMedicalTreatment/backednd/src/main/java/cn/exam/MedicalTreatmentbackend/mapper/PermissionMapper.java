package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.model.PermissionModel;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 权限管理数据访问接口
 * 提供基于用户角色获取菜单权限的数据库操作
 */
@Component
public interface PermissionMapper {
    /**
     * 根据用户角色名称获取权限菜单列表
     * @param roleName 用户角色名称
     * @return 权限模型列表，包含用户可访问的菜单权限信息
     */
    List<PermissionModel> getPermission(String roleName);
}
