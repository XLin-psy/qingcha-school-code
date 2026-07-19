package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.CompanyPolicy;
import lombok.Getter;
import lombok.Setter;

/**
 * 医药公司政策业务模型
 * 继承自CompanyPolicy领域模型，用于前端数据交互
 */
@Getter
@Setter
public class CompanyPolicyModel extends CompanyPolicy {

    /**
     * 关联的医药公司信息模型
     */
    private DrugCompanyModel drugCompanyModel;
}
