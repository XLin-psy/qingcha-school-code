package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.entity.CompanyPolicyEntity;
import cn.exam.MedicalTreatmentbackend.mapper.CompanyPolicyMapper;
import cn.exam.MedicalTreatmentbackend.model.CompanyPolicyModel;
import cn.exam.MedicalTreatmentbackend.param.CompanyPolicyParam;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.joda.time.DateTime;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 医药公司政策服务类，提供医药公司政策的增删改查及相关业务操作
 */
@Service
public class CompanyPolicyService {

    @Autowired
    private CompanyPolicyMapper companyPolicyMapper;

    /**
     * 分页、关键字查询医药公司政策信息
     * 
     * @param param 包含分页参数和查询条件的参数对象
     * @return 操作结果信息，包含分页查询的政策列表
     */
    public Msg getAllPolicyWithPage(CompanyPolicyParam param) {
        // 校验并设置默认分页大小
        if (param.getSize() == 0) {
            param.setSize(1);
        }
        
        // 设置分页参数
        PageHelper.startPage(param.getPn(), param.getSize());
        
        // 执行查询获取政策列表
        List<CompanyPolicyModel> policyList = companyPolicyMapper.getAllPolicy(param);
        
        // 封装分页信息，显示5个导航页
        PageInfo<CompanyPolicyModel> pageInfo = new PageInfo<>(policyList, 5);
        
        return Msg.success().data("policyInfo", pageInfo);
    }

    /**
     * 添加医药公司政策
     * 
     * @param param 包含政策信息的参数对象
     * @return 操作结果信息，包含添加成功或失败的消息、影响行数和总页数
     */
    public Msg savePolicy(CompanyPolicyParam param) {
        // 设置创建时间和更新时间
        param.setCreateTime(new DateTime().toDate());
        param.setUpdateTime(new DateTime().toDate());
        
        // 转换为实体对象
        CompanyPolicyEntity policyEntity = new CompanyPolicyEntity();
        BeanUtils.copyProperties(param, policyEntity);
        
        // 执行添加操作
        int saveResult = companyPolicyMapper.savePolicy(policyEntity);
        
        // 获取所有政策信息以计算总页数
        List<CompanyPolicyModel> allPolicyList = companyPolicyMapper.getAllPolicy(null);
        policyEntity.setTotal((long) allPolicyList.size());
        
        if (saveResult > 0) {
            // 计算总页数（每页5条数据）
            Long totalPages = policyEntity.getTotal() % 5 == 0 ? (policyEntity.getTotal() / 5) : (policyEntity.getTotal() / 5) + 1;
            return Msg.success().mess("添加成功").data("numberOfAdd", saveResult).data("pages", totalPages);
        }
        
        return Msg.fail().mess("添加失败");
    }

    /**
     * 更新医药公司政策
     * 
     * @param id 政策ID
     * @param param 包含更新后政策信息的参数对象
     * @return 操作结果信息，包含更新成功或失败的消息及更新后的数据
     */
    public Msg updatePolicy(Long id, CompanyPolicyParam param) {
        // 创建实体对象并复制属性
        CompanyPolicyEntity policyEntity = new CompanyPolicyEntity();
        BeanUtils.copyProperties(param, policyEntity);
        
        // 设置更新时间和政策ID
        policyEntity.setUpdateTime(new DateTime().toDate());
        policyEntity.setId(id);
        
        // 执行更新操作
        int updateResult = companyPolicyMapper.updatePolicy(policyEntity);
        
        if (updateResult > 0) {
            return Msg.success().mess("修改成功").data("updateData", policyEntity);
        }
        
        return Msg.fail().mess("修改失败");
    }

    /**
     * 根据ID删除医药公司政策
     * 
     * @param id 政策ID
     * @return 操作结果信息，包含删除成功或失败的消息及删除的行数
     */
    public Msg deletePolicy(Long id) {
        // 执行删除操作
        int deleteResult = companyPolicyMapper.deletePolicy(id);
        
        if (deleteResult > 0) {
            return Msg.success().mess("删除成功").data("numberOfDelete", deleteResult);
        }
        
        return Msg.fail().mess("删除失败");
    }

    /**
     * 获取首页展示的医药公司政策（默认展示前4条）
     * 
     * @return 医药公司政策列表
     */
     public List<CompanyPolicyModel> getFirstPolicyWithPage() {
        // 设置分页参数，获取第1页，每页4条数据
        PageHelper.startPage(1, 4);
        
        // 执行查询获取政策列表
        List<CompanyPolicyModel> policyList = companyPolicyMapper.getAllPolicy(new CompanyPolicyParam());
        
        // 封装分页信息，显示4个导航页
        PageInfo<CompanyPolicyModel> pageInfo = new PageInfo<>(policyList, 4);
        
        // 返回查询到的政策列表
        return pageInfo.getList();
    }
}
