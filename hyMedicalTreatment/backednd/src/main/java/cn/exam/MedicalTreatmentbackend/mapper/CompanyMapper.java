package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.domain.DrugCompany;
import cn.exam.MedicalTreatmentbackend.entity.DrugCompanyEntity;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 医药公司数据访问接口
 * 提供医药公司信息的查询、添加、更新和删除等数据库操作
 */
@Component
public interface CompanyMapper {

    /**
     * 获取所有医药公司信息
     * @param name 公司名称关键字，为空时查询所有公司，不为空时进行模糊查询
     * @return 医药公司列表
     */
    List<DrugCompany> getAllCompany(String name);

    /**
     * 根据ID查找医药公司信息
     * @param id 公司ID
     * @return 医药公司对象
     */
    DrugCompany getCompanyById(Integer id);

    /**
     * 添加医药公司信息
     * @param company 医药公司实体对象，包含待添加的公司信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int saveCompany(DrugCompanyEntity company);

    /**
     * 根据ID删除医药公司信息
     * @param id 公司ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deleteCompanyById(Integer id);

    /**
     * 根据ID更新医药公司信息
     * @param company 医药公司对象，包含待更新的公司信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updateCompanyById(DrugCompany company);
}
