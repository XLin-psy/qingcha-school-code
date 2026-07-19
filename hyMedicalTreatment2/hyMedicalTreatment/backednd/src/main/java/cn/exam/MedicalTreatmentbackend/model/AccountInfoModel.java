package cn.exam.MedicalTreatmentbackend.model;

import lombok.Data;

/**
 * 账户信息业务模型
 * 专门用于登录成功后向前端返回用户信息
 * 包含用户真实姓名和用户类型信息
 */
@Data
public class AccountInfoModel {
    /**
     * 用户真实姓名
     */
    private String realname;
    
    /**
     * 用户类型
     * 标识用户的角色类型，如管理员、普通用户等
     */
    private String utype;
}
