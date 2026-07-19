package cn.exam.MedicalTreatmentbackend.param;

import cn.exam.MedicalTreatmentbackend.domain.CompanyPolicy;
import lombok.Data;

/**
 * 医药公司政策查询参数类
 * 用于接收前端传入的医药公司政策查询参数和新增/更新政策的表单数据
 * 继承自CompanyPolicy领域模型，支持分页查询和关键字搜索
 */
@Data
public class CompanyPolicyParam extends CompanyPolicy {
    // 此类目前保持与基础领域模型一致，如需添加额外的查询参数或表单字段，可在此扩展
}
