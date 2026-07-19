package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.domain.Permission;
import cn.exam.MedicalTreatmentbackend.mapper.PermissionMapper;
import cn.exam.MedicalTreatmentbackend.model.PermissionModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 权限管理服务类，提供权限菜单的查询和树形结构构建功能
 */
@Service
public class PermissionService {
    // 日志记录器
    private static final Logger logger = LoggerFactory.getLogger(PermissionService.class);

    @Autowired
    private PermissionMapper permissionMapper;

    /**
     * 根据角色名称获取所有权限菜单列表，并构建成树形结构
     * 
     * @param roleName 角色名称
     * @return 构建成树形结构的权限菜单列表
     */
    public List<PermissionModel> getAllPermission(String roleName) {
        // 构建完整的角色名称格式
        String finalRoleName = "ROLE_" + roleName;
        
        // 查询该角色的所有权限
        List<PermissionModel> allPermission = permissionMapper.getPermission(finalRoleName.trim());

        logger.info("查询到的权限菜单数量: {}", allPermission.size());

        // 存储构建好的树形权限菜单
        List<PermissionModel> permissionTree = new ArrayList<>();
        
        // 遍历所有权限，找到顶级菜单并递归构建子菜单
        for (PermissionModel permission : allPermission) {
            // pid为0表示顶级菜单
            if (permission.getPid() == 0) {
                logger.info("发现顶级菜单: {}", permission.getName());
                permissionTree.add(selectChildren(permission, allPermission, finalRoleName));
            }
        }

        return permissionTree;
    }


    /**
     * 递归为父节点添加子节点，构建树形结构
     * 
     * @param father 父节点权限
     * @param allPermission 所有权限列表
     * @param finalRoleName 完整角色名称
     * @return 包含子节点的父节点权限对象
     */
    public PermissionModel selectChildren(PermissionModel father, List<PermissionModel> allPermission, String finalRoleName) {
        // 初始化子节点列表
        List<Permission> childrenList = new ArrayList<>();

        // 遍历所有权限，查找当前节点的子节点
        allPermission.forEach(item -> {
            // 非管理员角色，将菜单标题中的"管理"替换为"查询"
            if (!finalRoleName.equals("ROLE_1")) {
                String title = item.getMeta().getTitle().replace("管理", "查询");
                item.getMeta().setTitle(title);
            }
            
            // 检查是否为当前节点的子节点
            if (father.getId() == item.getPid()) {
                // 设置子节点列表
                father.setChildren(childrenList);
                // 递归处理子节点的子节点
                father.getChildren().add(selectChildren(item, allPermission, finalRoleName));
            }
        });

        return father;
    }
}
