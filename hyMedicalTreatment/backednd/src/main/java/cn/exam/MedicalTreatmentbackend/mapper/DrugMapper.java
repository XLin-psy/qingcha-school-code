package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.entity.DrugEntity;
import cn.exam.MedicalTreatmentbackend.model.DrugModel;
import cn.exam.MedicalTreatmentbackend.param.DrugParam;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 药品管理数据访问接口
 * 提供药品信息的查询、新增、更新、删除以及药品销售地点关联管理等数据库操作
 */
@Component
public interface DrugMapper {
    /**
     * 查询所有药品信息并封装药品销售地点
     * @param name 药品名称关键字，用于模糊查询
     * @return 药品模型列表，包含销售地点信息
     */
    List<DrugModel> getAllDrug(String name);

    /**
     * 新增药品信息
     * @param drugParam 药品参数对象，包含待保存的药品信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int saveDrug(DrugParam drugParam);

    /**
     * 根据ID更新药品数据
     * @param sale 药品实体对象，包含待更新的药品信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updateDrugById(DrugEntity sale);

    /**
     * 插入药品的售卖地点关联
     * @param drugId 药品ID
     * @param saleIds 销售地点ID数组
     * @return 影响的行数，表示成功插入的关联数量
     */
    int insertSalePlace(Long drugId, Long[] saleIds);

    /**
     * 根据药品ID删除对应的售卖地点关联
     * @param drugId 药品ID
     * @return 影响的行数，表示成功删除的关联数量
     */
    int deleteSaleByDrugId(Long drugId);

    /**
     * 根据ID删除药品信息
     * @param drugId 药品ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deleteDrugById(Long drugId);
}
