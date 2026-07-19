package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.entity.CompanyPolicyEntity;
import cn.exam.MedicalTreatmentbackend.model.CompanyPolicyModel;
import cn.exam.MedicalTreatmentbackend.param.CompanyPolicyParam;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 医药公司政策数据访问接口
 * 提供医药公司政策的查询、新增、更新和删除等数据库操作
 */
@Component
public interface CompanyPolicyMapper {

    /**
     * 查询所有医药公司政策
     * @param param 查询参数对象，包含过滤条件
     * @return 医药公司政策模型列表
     */
    List<CompanyPolicyModel> getAllPolicy(CompanyPolicyParam param);

    /**
     * 新增医药公司政策
     * @param entity 医药公司政策实体对象，包含待保存的政策信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int savePolicy(CompanyPolicyEntity entity);

    /**
     * 更新医药公司政策
     * @param entity 医药公司政策实体对象，包含待更新的政策信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updatePolicy(CompanyPolicyEntity entity);

    /**
     * 根据ID删除医药公司政策
     * @param id 政策ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deletePolicy(Long id);

    /**
     * 根据公司ID删除医药公司政策
     * @param id 公司ID
     * @return 影响的行数，表示成功删除的政策数量
     */
    int deletePolicyByCompany(Integer id);
}
