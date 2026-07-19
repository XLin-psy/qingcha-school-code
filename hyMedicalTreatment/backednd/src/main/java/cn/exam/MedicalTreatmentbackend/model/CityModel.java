package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.City;
import lombok.Getter;
import lombok.Setter;

/**
 * 城市信息业务模型
 * 继承自City领域模型，用于返回前端城市信息数据
 */
@Getter
@Setter
public class CityModel extends City {
    /**
     * 省份名称
     */
    private String province;  
    
    /**
     * 城市名称
     */
    private String city;  
}
