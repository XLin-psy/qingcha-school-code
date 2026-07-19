package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.TreatType;

/**
 * 诊治类型业务模型
 * 继承自TreatType领域模型，专门用于向前端返回医师诊治类型信息
 * 目前保持与领域模型一致，如需扩展可在此添加额外属性
 */
public class TreatTypeModel extends TreatType {
}

