package cn.exam.MedicalTreatmentbackend.entity;

import cn.exam.MedicalTreatmentbackend.domain.Doctor;
import lombok.Data;

/**
 * 医师实体类
 * 数据库层操作实体，继承自Doctor领域模型
 * 用于在数据访问层（DAO/Mapper）与业务逻辑层之间传递医师数据
 * 主要用于接收数据库查询结果和进行数据持久化操作
 */
@Data

public class DoctorEntity extends Doctor {
    // 此类目前为纯继承，保持与基础领域模型的一致性
    // 如需添加数据层特定逻辑或字段，可在此类中扩展
}
