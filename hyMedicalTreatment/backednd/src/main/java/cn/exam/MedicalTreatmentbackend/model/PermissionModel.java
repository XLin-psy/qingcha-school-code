package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.Permission;
import lombok.Getter;
import lombok.Setter;

/**
 * 菜单管理业务模型
 * 继承自Permission领域模型，用于向前端返回菜单权限信息
 * 添加了菜单元数据属性，包含图标、标题等显示相关信息
 */
@Getter
@Setter
public class PermissionModel extends Permission {
    /**
     * 菜单元数据模型
     * 包含菜单图标、标题等显示相关属性
     */
    private MetaModel meta;
}
