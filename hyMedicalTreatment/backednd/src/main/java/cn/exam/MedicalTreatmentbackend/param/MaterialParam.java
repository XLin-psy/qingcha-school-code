package cn.exam.MedicalTreatmentbackend.param;

import cn.exam.MedicalTreatmentbackend.domain.Material;
import lombok.Data;

/**
 * 必备材料查询参数类
 * 用于接收前端传入的必备材料查询参数和新增/更新材料的表单数据
 * 继承自Material领域模型，可直接使用基础字段进行查询和数据传输
 */
@Data
public class MaterialParam extends Material {
    // 此类目前保持与基础领域模型一致，如需添加额外的查询参数或表单字段，可在此扩展
}
