package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.Material;

/**
 * 材料业务模型
 * 继承自Material领域模型，专门用于向前端返回材料信息
 * 目前保持与领域模型一致，如需扩展可在此添加额外属性
 */
public class MaterialModel extends Material {
}
