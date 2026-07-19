package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.Drug;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * 药品信息业务模型
 * 继承自Drug领域模型，用于向前端返回药品详细信息
 * 添加了销售药店相关属性，便于前端展示药品销售渠道
 */
@Getter
@Setter
public class DrugModel extends Drug {

    /**
     * 销售该药的药店模型集合
     */
    private List<SaleModel> drugSales;

    /**
     * 销售该药的药店地址字符串（多个地址可能以特定分隔符拼接）
     */
    private String drugSale;

    @Override
    public String toString() {
        return "DrugModel{" +
                "drugSales=" + drugSales +
                ", drugSale='" + drugSale + '\'' +
                ", " + super.toString() +
                '}';
    }
}
