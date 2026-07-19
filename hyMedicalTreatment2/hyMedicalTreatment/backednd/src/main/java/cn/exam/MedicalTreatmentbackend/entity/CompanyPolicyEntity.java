package cn.exam.MedicalTreatmentbackend.entity;

import cn.exam.MedicalTreatmentbackend.domain.CompanyPolicy;
import lombok.Data;

/**
 * 医药公司政策实体类
 * 数据库层操作实体，继承自CompanyPolicy领域模型
 * 用于在数据访问层（DAO/Mapper）与业务逻辑层之间传递数据
 * 扩展了基础领域模型，可根据需要添加数据层特定的属性或方法
 */
@Data

public class CompanyPolicyEntity extends CompanyPolicy {
    // 此类目前为纯继承，保持与基础领域模型的一致性
    // 如需添加数据层特定逻辑或字段，可在此类中扩展
}
