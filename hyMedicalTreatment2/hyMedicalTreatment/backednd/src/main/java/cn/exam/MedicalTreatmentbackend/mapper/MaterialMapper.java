package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.entity.MaterialEntity;
import cn.exam.MedicalTreatmentbackend.model.MaterialModel;
import cn.exam.MedicalTreatmentbackend.param.MaterialParam;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 材料管理数据访问接口
 * 提供材料信息的查询、新增、更新和删除等数据库操作
 */
@Component
public interface MaterialMapper {

    /**
     * 查询所有材料信息
     * @param param 查询参数对象，包含过滤条件
     * @return 材料模型列表
     */
    List<MaterialModel> getAllMaterial(MaterialParam param);

    /**
     * 新增材料信息
     * @param entity 材料实体对象，包含待保存的材料信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int saveMaterial(MaterialEntity entity);

    /**
     * 更新材料信息
     * @param entity 材料实体对象，包含待更新的材料信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updateMaterial(MaterialEntity entity);

    /**
     * 删除材料信息
     * @param id 材料ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deleteMaterial(Long id);
}
