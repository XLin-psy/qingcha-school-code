package cn.exam.MedicalTreatmentbackend.entity;

import cn.exam.MedicalTreatmentbackend.domain.Sale;
import lombok.Data;

/**
 * 药店实体类
 * 数据库层操作实体，继承自Sale领域模型
 * 用于在数据访问层（DAO/Mapper）与业务逻辑层之间传递药店数据
 * 扩展了基础领域模型，添加了分页所需的总记录数字段
 */
@Data
public class SaleEntity extends Sale {

    /**
     * 总记录数
     * 用于插入或查询操作后返回符合条件的药店总数
     * 主要用于分页查询场景中计算总页数
     */
    private Long total;
}
