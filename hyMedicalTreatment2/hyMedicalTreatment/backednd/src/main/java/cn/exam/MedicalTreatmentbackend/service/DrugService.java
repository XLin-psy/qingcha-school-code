package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.entity.DrugEntity;
import cn.exam.MedicalTreatmentbackend.mapper.DrugMapper;
import cn.exam.MedicalTreatmentbackend.model.DrugModel;
import cn.exam.MedicalTreatmentbackend.param.DrugParam;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 药品信息服务类
 * 负责药品信息的全生命周期管理，包括药品的增删改查及相关业务操作
 * 包含药品信息与销售地点的关联管理功能
 * 所有方法均在事务控制下执行，确保数据一致性
 */
@Service
@Transactional
public class DrugService {

    @Autowired
    private DrugMapper drugMapper;

    /**
     * 获取所有药品信息并分页，支持按名称模糊查询
     * 利用PageHelper进行物理分页，提升大数据量下的查询性能
     * 当name不为空时，将进行药品名称的模糊匹配查询
     * 
     * @param pn 当前页码，从1开始计数
     * @param size 每页显示数量，用于控制单页数据量
     * @param name 药品名称，用于模糊查询，为空时查询所有药品
     * @return 封装了分页信息的PageInfo对象，包含当前页药品列表及导航页码信息
     */
    public PageInfo<DrugModel> getDrugWithPage(int pn, int size, String name) {
        // 设置分页参数
        PageHelper.startPage(pn, size);
        
        // 执行查询，name不为空时进行模糊查询
        List<DrugModel> drugList = drugMapper.getAllDrug(name);
        
        // 封装分页信息（5表示导航页码数）
        PageInfo<DrugModel> pageInfo = new PageInfo<>(drugList, 5);
        
        return pageInfo;
    }

    /**
     * 添加药品信息并关联销售地点
     * 自动设置创建时间和更新时间为当前时间
     * 操作成功后会计算并返回总页数，便于前端分页展示
     * 
     * @param drugParam 包含药品基本信息和销售地点ID列表的参数对象
     * @return 操作结果消息对象，成功时包含总页数，失败时包含错误信息
     */
    public Msg saveDrug(DrugParam drugParam) {
        // 设置创建时间和更新时间
        drugParam.setCreatetime(new Date());
        drugParam.setUpdatetime(new Date());
        
        // 保存药品基本信息
        int saveResult = drugMapper.saveDrug(drugParam);
        
        // 关联药品与销售地点
        int salePlaceResult = drugMapper.insertSalePlace(drugParam.getDrugId(), drugParam.getSaleIds());
        
        // 查询所有药品数量用于计算总页数（便于前端分页显示）
        List<DrugModel> allDrugList = drugMapper.getAllDrug(null);
        drugParam.setTotal((long) allDrugList.size());
        
        // 验证保存结果
        if (saveResult > 0 && salePlaceResult > 0) {
            // 计算总页数，每页显示5条数据
            Long totalPages = drugParam.getTotal() % 5 == 0 ? 
                             (drugParam.getTotal() / 5) : (drugParam.getTotal() / 5) + 1;
            
            return Msg.success()
                   .data("pages", totalPages)
                   .mess("添加成功");
        }
        
        return Msg.fail().mess("添加失败");
    }

    /**
     * 更新药品信息及其关联的销售地点
     * 先删除原有销售地点关联，再建立新的关联关系
     * 自动更新药品的最后修改时间
     * 
     * @param id 待更新的药品ID
     * @param drugParam 包含更新后药品信息和新销售地点ID列表的参数对象
     * @return 操作结果消息对象，包含更新成功或失败的提示信息
     */
    public Msg updateDrug(Long id, DrugParam drugParam) {
        // 设置更新时间和药品ID
        drugParam.setUpdatetime(new Date());
        drugParam.setDrugId(id);
        
        // 先删除原有的销售地点关联
        drugMapper.deleteSaleByDrugId(drugParam.getDrugId());
        
        // 添加新的销售地点关联
        drugMapper.insertSalePlace(drugParam.getDrugId(), drugParam.getSaleIds());
        
        // 转换参数对象为实体对象
        DrugEntity drugEntity = new DrugEntity();
        BeanUtils.copyProperties(drugParam, drugEntity);
        
        // 执行药品信息更新
        int updateResult = drugMapper.updateDrugById(drugEntity);
        
        if (updateResult > 0) {
            return Msg.success().mess("修改成功");
        }
        
        return Msg.fail().mess("修改失败");
    }

    /**
     * 根据ID删除药品信息及其关联的销售地点
     * 采用级联删除策略，确保数据完整性
     * 同时删除药品基本信息和药品与销售地点的关联记录
     * 
     * @param drugId 待删除的药品ID
     * @return 操作结果消息对象，包含删除成功或失败的提示信息
     */
    public Msg deleteDrug(Long drugId) {
        // 删除药品基本信息
        int deleteDrugResult = drugMapper.deleteDrugById(drugId);
        
        // 删除药品与销售地点的关联
        int deleteSaleRelationResult = drugMapper.deleteSaleByDrugId(drugId);
        
        if (deleteDrugResult > 0 && deleteSaleRelationResult > 0) {
            return Msg.success().mess("删除成功");
        }
        
        return Msg.fail().mess("删除失败");
    }
}