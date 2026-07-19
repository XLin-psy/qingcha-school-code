package cn.exam.MedicalTreatmentbackend.entity;

import cn.exam.MedicalTreatmentbackend.domain.DrugCompany;
import lombok.Data;

/**
 * 医药公司实体类
 * 数据库层操作实体，继承自DrugCompany领域模型
 * 用于在数据访问层（DAO/Mapper）与业务逻辑层之间传递医药公司数据
 * 扩展了基础领域模型，添加了分页所需的总记录数字段
 */
@Data
public class DrugCompanyEntity extends DrugCompany {

    /**
     * 总记录数
     * 用于插入或查询操作后返回符合条件的医药公司总数
     * 主要用于分页查询场景中计算总页数
     */
    private Long total;

    /**
     * 获取总记录数
     * @return 符合条件的医药公司总数
     */
    public Long getTotal() {
        return total;
    }

    /**
     * 设置总记录数
     * @param total 符合条件的医药公司总数
     */
    public void setTotal(Long total) {
        this.total = total;
    }
}

