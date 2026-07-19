package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.MedicalPolicy;
import lombok.Getter;
import lombok.Setter;

/**
 * 医保政策业务模型
 * 继承自MedicalPolicy领域模型，用于向前端返回医保政策详细信息
 * 包含关联的城市信息，便于前端展示政策的地域属性
 */
@Getter
@Setter
public class MedicalPolicyModel extends MedicalPolicy {

    /**
     * 医保政策所属城市的业务模型
     * 包含城市名称和省份信息
     */
    private CityModel cityModel;
}

