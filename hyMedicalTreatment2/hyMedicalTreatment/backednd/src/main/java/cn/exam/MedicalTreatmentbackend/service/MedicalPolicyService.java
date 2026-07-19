package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.entity.MedicalPolicyEntity;
import cn.exam.MedicalTreatmentbackend.mapper.MedicalPolicyMapper;
import cn.exam.MedicalTreatmentbackend.model.MedicalPolicyModel;
import cn.exam.MedicalTreatmentbackend.param.MedicalPolicyParam;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.joda.time.DateTime;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 医保政策服务类
 * 提供医保政策信息的增删改查及相关业务操作
 */
@Service
public class MedicalPolicyService {

    @Autowired
    private MedicalPolicyMapper medicalPolicyMapper;

    /**
     * 分页、条件查询医保政策信息
     * 
     * @param param 包含页码、每页大小和查询条件的参数对象
     * @return 操作结果信息，包含分页后的医保政策列表
     */
    public Msg getMedicalPolicyWithPage(MedicalPolicyParam param) {
        // 设置分页参数
        PageHelper.startPage(param.getPn(), param.getSize());
        
        // 执行查询获取医保政策列表
        List<MedicalPolicyModel> policyList = medicalPolicyMapper.getAllPolicy(param);
        
        // 封装分页信息，显示5个导航页
        PageInfo<MedicalPolicyModel> pageInfo = new PageInfo<>(policyList, 5);
        
        return Msg.success().data("policyInfo", pageInfo);
    }

    /**
     * 新增医保政策信息
     * 
     * @param param 包含医保政策信息的参数对象
     * @return 操作结果信息，包含添加成功或失败的消息及总页数
     */
    public Msg saveMedicalPolicy(MedicalPolicyParam param) {
        // 设置创建时间
        param.setCreateTime(new DateTime().toString("yyyy-MM-dd"));
        
        // 转换为实体对象
        MedicalPolicyEntity policyEntity = new MedicalPolicyEntity();
        BeanUtils.copyProperties(param, policyEntity);
        
        // 执行添加操作
        int saveResult = medicalPolicyMapper.saveMedicalPolicy(policyEntity);
        
        // 获取所有政策信息以计算总页数
        List<MedicalPolicyModel> allPolicyList = medicalPolicyMapper.getAllPolicy(null);
        policyEntity.setTotal((long) allPolicyList.size());
        
        if (saveResult > 0) {
            // 计算总页数（每页5条数据）
            Long totalPages = policyEntity.getTotal() % 5 == 0 ? (policyEntity.getTotal() / 5) : (policyEntity.getTotal() / 5) + 1;
            return Msg.success().mess("添加成功").data("numberOfAdd", saveResult).data("pages", totalPages);
        }
        
        return Msg.fail().mess("添加失败");
    }

    /**
     * 更新医保政策
     * 
     * @param id 医保政策ID
     * @param param 包含更新后政策信息的参数对象
     * @return 操作结果信息，包含更新成功或失败的消息及更新后的数据
     */
    public Msg updateMedicalPolicy(Long id, MedicalPolicyParam param) {
        // 创建实体对象并复制属性
        MedicalPolicyEntity policyEntity = new MedicalPolicyEntity();
        BeanUtils.copyProperties(param, policyEntity);
        
        // 设置政策ID
        policyEntity.setId(id);
        
        // 执行更新操作
        int updateResult = medicalPolicyMapper.updateMedicalPolicy(policyEntity);
        
        if (updateResult > 0) {
            return Msg.success().mess("修改成功").data("updateData", policyEntity);
        }
        
        return Msg.fail().mess("修改失败");
    }

    /**
     * 根据ID删除医保政策信息
     * 
     * @param id 医保政策ID
     * @return 操作结果信息，包含删除成功或失败的消息及删除的记录数
     */
    public Msg deleteMedicalPolicy(Long id) {
        // 执行删除操作
        int deleteResult = medicalPolicyMapper.deleteMedicalPolicy(id);
        
        if (deleteResult > 0) {
            return Msg.success().mess("删除成功").data("numberOfMPolicyDelete", deleteResult);
        }
        
        return Msg.fail().mess("删除失败");
    }
}
