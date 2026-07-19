package cn.exam.MedicalTreatmentbackend.entity;

import cn.exam.MedicalTreatmentbackend.domain.City;
import lombok.Data;
/**
 * 城市信息实体类
 * 数据库层操作实体，继承自City领域模型
 * 用于在数据访问层（DAO/Mapper）与业务逻辑层之间传递城市数据
 * 扩展了基础领域模型，添加了分页所需的总记录数字段
 */
@Data
public class CityEntity extends City {

    /**
     * 总记录数
     * 用于分页查询时返回符合条件的城市总数
     */
    private Long total;
}
