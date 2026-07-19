package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.entity.MaterialEntity;
import cn.exam.MedicalTreatmentbackend.mapper.MaterialMapper;
import cn.exam.MedicalTreatmentbackend.model.MaterialModel;
import cn.exam.MedicalTreatmentbackend.param.MaterialParam;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.joda.time.DateTime;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 必备材料服务类，提供必备材料信息的增删改查及相关业务操作
 */
@Service
public class MaterialService {

    @Autowired
    private MaterialMapper materialMapper;

    /**
     * 分页、关键字查询必备材料信息
     * 
     * @param param 包含页码、每页大小和查询关键字的参数对象
     * @return 操作结果信息，包含分页后的必备材料列表
     */
    public Msg getAllMaterialWithPage(MaterialParam param) {
        // 校验并设置默认分页大小
        if (param.getSize() == 0) {
            param.setSize(1);
        }
        
        // 设置分页参数
        PageHelper.startPage(param.getPn(), param.getSize());
        
        // 执行查询获取材料列表
        List<MaterialModel> materialList = materialMapper.getAllMaterial(param);
        
        // 封装分页信息，显示5个导航页
        PageInfo<MaterialModel> pageInfo = new PageInfo<>(materialList, 5);
        
        return Msg.success().data("materialInfo", pageInfo);
    }

    /**
     * 添加必备材料
     * 
     * @param param 包含必备材料信息的参数对象
     * @return 操作结果信息，包含添加成功或失败的消息及总页数
     */
    public Msg saveMaterial(MaterialParam param) {
        // 设置创建时间和更新时间
        param.setCreateTime(new DateTime().toDate());
        param.setUpdateTime(new DateTime().toDate());
        
        // 转换为实体对象
        MaterialEntity materialEntity = new MaterialEntity();
        BeanUtils.copyProperties(param, materialEntity);
        
        // 执行添加操作
        int saveResult = materialMapper.saveMaterial(materialEntity);
        
        // 获取所有材料信息以计算总页数
        List<MaterialModel> allMaterialList = materialMapper.getAllMaterial(null);
        materialEntity.setTotal((long) allMaterialList.size());
        
        if (saveResult > 0) {
            // 计算总页数（每页5条数据）
            Long totalPages = materialEntity.getTotal() % 5 == 0 ? (materialEntity.getTotal() / 5) : (materialEntity.getTotal() / 5) + 1;
            return Msg.success().mess("添加成功").data("numberOfAdd", saveResult).data("pages", totalPages);
        }
        
        return Msg.fail().mess("添加失败");
    }

    /**
     * 更新必备材料
     * 
     * @param id 必备材料ID
     * @param param 包含更新后材料信息的参数对象
     * @return 操作结果信息，包含更新成功或失败的消息及更新后的数据
     */
    public Msg updateMaterial(Integer id, MaterialParam param) {
        // 创建实体对象并复制属性
        MaterialEntity materialEntity = new MaterialEntity();
        BeanUtils.copyProperties(param, materialEntity);
        
        // 设置更新时间和材料ID
        materialEntity.setUpdateTime(new DateTime().toDate());
        materialEntity.setId(id);
        
        // 执行更新操作
        int updateResult = materialMapper.updateMaterial(materialEntity);
        
        if (updateResult > 0) {
            return Msg.success().mess("修改成功").data("updateData", materialEntity);
        }
        
        return Msg.fail().mess("修改失败");
    }

    /**
     * 根据ID删除必备材料
     * 
     * @param id 必备材料ID
     * @return 操作结果信息，包含删除成功或失败的消息及删除的记录数
     */
    public Msg deleteMaterial(Long id) {
        // 执行删除操作
        int deleteResult = materialMapper.deleteMaterial(id);
        
        if (deleteResult > 0) {
            return Msg.success().mess("删除成功").data("numberOfDelete", deleteResult);
        }
        
        return Msg.fail().mess("删除失败");
    }

    /**
     * 获取首页所需的必备材料（默认显示前4条）
     * 
     * @return 首页展示的必备材料列表
     */
     public List<MaterialModel> getFirstMaterialWithPage() {
        // 设置分页参数为第1页4条记录
        PageHelper.startPage(1, 4);
        
        // 执行查询获取材料列表
        List<MaterialModel> materialList = materialMapper.getAllMaterial(new MaterialParam());
        
        // 封装分页信息，显示4个导航页
        PageInfo<MaterialModel> pageInfo = new PageInfo<>(materialList, 4);
        
        return pageInfo.getList();
    }
}
