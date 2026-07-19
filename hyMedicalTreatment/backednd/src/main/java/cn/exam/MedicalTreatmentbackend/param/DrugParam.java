package cn.exam.MedicalTreatmentbackend.param;

import cn.exam.MedicalTreatmentbackend.domain.Drug;
import lombok.Data;

/**
 * 药品信息查询参数类
 * 用于接收前端传入的药品查询参数和新增/更新药品的表单数据
 * 继承自Drug领域模型，扩展了药店关联信息
 * 支持分页查询、关键字搜索以及药品信息的完整CRUD操作
 */
@Data
public class DrugParam extends Drug {
    /**
     * 售卖该药品的药店ID数组
     * 用于药品与药店的关联查询和管理
     */
    private Long[] saleIds;
}
