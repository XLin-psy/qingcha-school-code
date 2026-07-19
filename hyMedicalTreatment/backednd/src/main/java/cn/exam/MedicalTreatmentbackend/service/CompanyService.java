package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.domain.DrugCompany;
import cn.exam.MedicalTreatmentbackend.entity.DrugCompanyEntity;
import cn.exam.MedicalTreatmentbackend.mapper.CompanyMapper;
import cn.exam.MedicalTreatmentbackend.mapper.CompanyPolicyMapper;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Date;
import java.util.List;

/**
 * 医药公司服务类，提供医药公司信息的增删改查及相关业务操作
 */
@Service
public class CompanyService {
    @Autowired
    private CompanyMapper companyMapper;
    
    @Autowired
    private CompanyPolicyMapper companyPolicyMapper;

    /**
     * 获取所有医药公司信息并分页，name不为空则模糊查询
     * 
     * @param pn 当前页码
     * @param size 每页显示数量
     * @param name 公司名称（模糊查询关键字）
     * @return 包含分页信息的医药公司列表
     */
    public PageInfo<DrugCompany> getCompanyWithPage(Integer pn, Integer size, String name) {
        // 设置默认分页参数
        if (pn == null) {
            pn = 1;
        }
        if (size == null) {
            size = Integer.MAX_VALUE;
        } else if (size == 0) {
            size = 1;
        }
        
        // 设置分页参数
        PageHelper.startPage(pn, size);
        
        // 执行查询获取公司列表
        List<DrugCompany> companyList = companyMapper.getAllCompany(name);
        
        // 封装分页信息，显示5个导航页
        PageInfo<DrugCompany> pageInfo = new PageInfo<>(companyList, 5);
        
        return pageInfo;
    }

    /**
     * 根据ID查找单个医药公司信息
     * 
     * @param id 医药公司ID
     * @return 操作结果信息，包含查询到的公司信息或未找到的提示
     */
    public Msg getCompanyById(Integer id) {
        // 根据ID查询公司信息
        DrugCompany company = companyMapper.getCompanyById(id);
        
        if (company == null) {
            return Msg.fail().mess("没有找到");
        }
        
        return Msg.success().data("company", company);
    }

    /**
     * 添加一个医药公司信息
     * 
     * @param company 医药公司信息对象
     * @return 操作结果信息，包含添加成功或失败的消息及总页数
     */
    public Msg saveCompany(DrugCompany company) {
        // 获取当前时间
        Date currentDate = new Date();
        
        // 设置创建时间和更新时间
        company.setCreatetime(currentDate);
        company.setUpdatetime(currentDate);
        
        // 转换为实体对象
        DrugCompanyEntity companyEntity = new DrugCompanyEntity();
        BeanUtils.copyProperties(company, companyEntity);
        
        // 执行添加操作
        int saveResult = companyMapper.saveCompany(companyEntity);
        
        if (saveResult > 0) {
            // 计算总页数（每页5条数据）
            Long totalPages = companyEntity.getTotal() % 5 == 0 ? (companyEntity.getTotal() / 5) : (companyEntity.getTotal() / 5) + 1;
            return Msg.success().data("pages", totalPages).mess("添加成功");
        }
        
        return Msg.fail().mess("添加失败");
    }

    /**
     * 根据ID更新医药公司信息
     * 
     * @param id 医药公司ID
     * @param company 包含更新后公司信息的对象
     * @return 操作结果信息，包含更新成功或失败的消息
     */
    public Msg updateCompanyById(Long id, DrugCompany company) {
        // 设置更新时间和公司ID
        company.setUpdatetime(new Date());
        company.setCompanyId(id);
        
        // 执行更新操作
        int updateResult = companyMapper.updateCompanyById(company);
        
        if (updateResult > 0) {
            return Msg.success().mess("修改成功");
        }
        
        return Msg.fail().mess("修改失败");
    }

    /**
     * 根据ID删除医药公司信息及关联的公司政策
     * 
     * @param id 医药公司ID
     * @return 操作结果信息，包含删除成功或失败的消息
     */
    public Msg deleteCompanyById(Integer id) {
        // 删除医药公司基本信息
        int deleteCompanyResult = companyMapper.deleteCompanyById(id);
        
        // 删除与该公司关联的公司政策
        companyPolicyMapper.deletePolicyByCompany(id);
        
        if (deleteCompanyResult > 0) {
            return Msg.success().mess("删除成功");
        } else {
            return Msg.fail().mess("删除失败");
        }
    }
}
