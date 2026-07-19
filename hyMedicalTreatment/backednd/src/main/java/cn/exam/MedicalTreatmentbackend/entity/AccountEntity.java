package cn.exam.MedicalTreatmentbackend.entity;

import cn.exam.MedicalTreatmentbackend.domain.Account;
import lombok.Data;

/**
 * 用户账户实体类
 * 数据库层操作实体，继承自Account领域模型
 * 用于在数据访问层（DAO/Mapper）与业务逻辑层之间传递用户账户数据
 * 主要用于接收数据库查询结果，可根据需要扩展数据层特定功能
 */
@Data
public class AccountEntity extends Account {
    // 此类目前为纯继承，保持与基础领域模型的一致性
    // 如需添加数据层特定逻辑或字段，可在此类中扩展
}
