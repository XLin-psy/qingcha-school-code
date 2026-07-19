package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.DoctorLevel;

/**
 * 医师级别业务模型
 * 继承自DoctorLevel领域模型，专门用于向前端返回医师级别信息
 * 目前保持与领域模型一致，如需扩展可在此添加额外属性
 */
public class DoctorLevelModel extends DoctorLevel {
}
