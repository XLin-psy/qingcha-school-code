package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.entity.MedicalPolicyEntity;
import cn.exam.MedicalTreatmentbackend.model.MedicalPolicyModel;
import cn.exam.MedicalTreatmentbackend.param.MedicalPolicyParam;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 医保政策数据访问接口
 * 提供医保政策的查询、新增、更新和删除等数据库操作
 */
@Component
public interface MedicalPolicyMapper {

    /**
     * 医保政策条件查询
     * @param param 查询参数对象，包含分页和过滤条件
     * @return 医保政策模型列表
     */
    List<MedicalPolicyModel> getAllPolicy(MedicalPolicyParam param);

    /**
     * 新增医保政策
     * @param param 医保政策实体对象，包含待保存的政策信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int saveMedicalPolicy(MedicalPolicyEntity param);

    /**
     * 更新医保政策
     * @param param 医保政策实体对象，包含待更新的政策信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updateMedicalPolicy(MedicalPolicyEntity param);

    /**
     * 根据ID删除医保政策
     * @param id 政策ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deleteMedicalPolicy(Long id);

    /**
     * 根据城市ID删除医保政策
     * @param city 城市ID
     * @return 影响的行数，表示成功删除的政策数量
     */
    int deleteByCity(Integer city);
}
