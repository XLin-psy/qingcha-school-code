package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.domain.Sale;
import cn.exam.MedicalTreatmentbackend.entity.SaleEntity;
import cn.exam.MedicalTreatmentbackend.mapper.SaleMapper;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 销售地点服务类
 * 提供药店信息的增删改查及相关业务操作
 */
@Service
public class SaleService {

    @Autowired
    private SaleMapper saleMapper;


    /**
     * 获取所有药店信息并分页，name不为空则模糊查询
     * 
     * @param pn 当前页码
     * @param size 每页显示数量
     * @param name 药店名称（模糊查询关键字）
     * @return 包含分页信息的药店列表
     */
    public PageInfo<Sale> getSaleWithPage(Integer pn, Integer size, String name) {
        // 设置默认分页参数
        if (pn == null && size == null) {
            pn = 1;
            size = 0;
        }
        
        // 设置分页参数
        PageHelper.startPage(pn, size);
        
        // 执行查询获取药店列表
        List<Sale> saleList = saleMapper.getAllSale(name);
        
        // 封装分页信息，显示5个导航页
        PageInfo<Sale> pageInfo = new PageInfo<>(saleList, 5);
        
        return pageInfo;
    }

    /**
     * 根据ID查找单个药店信息
     * 
     * @param id 药店ID
     * @return 操作结果信息，包含查询到的药店信息或未找到的提示
     */
    public Msg getSaleById(Integer id) {
        // 根据ID查询药店信息
        Sale sale = saleMapper.getSaleById(id);
        
        if (sale == null) {
            return Msg.fail().mess("没有找到");
        }
        
        return Msg.success().data("sale", sale);
    }
    /**
     * 添加一个药店信息
     * 
     * @param sale 药店信息对象
     * @return 操作结果信息，包含添加成功或失败的消息及总页数
     */
    public Msg saveSale(Sale sale) {
        // 设置创建时间和更新时间
        Date currentDate = new Date();
        sale.setCreatetime(currentDate);
        sale.setUpdatetime(currentDate);
        
        // 转换为实体对象
        SaleEntity saleEntity = new SaleEntity();
        BeanUtils.copyProperties(sale, saleEntity);
        
        try {
            // 执行添加操作
            int saveResult = saleMapper.saveSale(saleEntity);
            
            if (saveResult > 0) {
                // 计算总页数（每页5条数据）
                Long totalPages = saleEntity.getTotal() % 5 == 0 ? (saleEntity.getTotal() / 5) : (saleEntity.getTotal() / 5) + 1;
                return Msg.success().data("pages", totalPages).mess("添加成功");
            }
            
            return Msg.fail().mess("添加失败");
        } catch (Exception e) {
            // 捕获异常，通常是公司编号重复
            return Msg.fail().mess("公司编号已经存在");
        }
    }

    /**
     * 根据ID删除药店信息
     * 
     * @param id 药店ID
     * @return 操作结果信息，包含删除成功或失败的消息
     */
    public Msg deleteSaleById(Integer id) {
        // 执行删除操作
        int deleteResult = saleMapper.deleteSaleById(id);
        
        if (deleteResult > 0) {
            return Msg.success().mess("删除成功");
        } else {
            return Msg.fail().mess("删除失败");
        }
    }

    /**
     * 根据ID更新药店信息
     * 
     * @param id 药店ID
     * @param sale 包含更新后药店信息的对象
     * @return 操作结果信息，包含更新成功或失败的消息
     */
    public Msg updateSaleById(Long id, Sale sale) {
        // 设置更新时间和药店ID
        sale.setUpdatetime(new Date());
        sale.setSaleId(id);
        
        // 执行更新操作
        int updateResult = saleMapper.updateSaleById(sale);
        
        if (updateResult > 0) {
            return Msg.success().mess("修改成功");
        }
        
        return Msg.fail().mess("修改失败");
    }




}
