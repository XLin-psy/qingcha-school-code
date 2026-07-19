package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.domain.Sale;
import cn.exam.MedicalTreatmentbackend.entity.SaleEntity;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 药店管理数据访问接口
 * 提供药店信息的查询、添加、更新和删除等数据库操作
 */
@Component
public interface SaleMapper {

    /**
     * 获取所有药店信息
     * @param name 药店名称关键字，为空时查询所有药店，不为空时进行模糊查询
     * @return 药店列表
     */
    List<Sale> getAllSale(String name);

    /**
     * 根据ID查找药店信息
     * @param id 药店ID
     * @return 药店对象
     */
    Sale getSaleById(Integer id);

    /**
     * 添加药店信息
     * @param sale 药店实体对象，包含待添加的药店信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int saveSale(SaleEntity sale);

    /**
     * 根据ID删除药店信息
     * @param id 药店ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deleteSaleById(Integer id);

    /**
     * 根据ID更新药店数据
     * @param sale 药店对象，包含待更新的药店信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updateSaleById(Sale sale);

}