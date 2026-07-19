package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.entity.DoctorEntity;
import cn.exam.MedicalTreatmentbackend.model.TreatTypeModel;
import cn.exam.MedicalTreatmentbackend.model.DoctorLevelModel;
import cn.exam.MedicalTreatmentbackend.model.DoctorModel;
import cn.exam.MedicalTreatmentbackend.param.DoctorParam;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * 医师管理数据访问接口
 * 提供医师信息、医师级别和诊治类型的查询、新增、更新和删除等数据库操作
 */
@Component
public interface DoctorMapper {
    /**
     * 获取所有医师信息
     * @param param 查询参数对象，包含过滤条件
     * @return 医师模型列表
     */
    List<DoctorModel> getAllDoctor(DoctorParam param);
    
    /**
     * 获取所有医师级别信息
     * @return 医师级别模型列表
     */
    List<DoctorLevelModel> getAllLevel();
    
    /**
     * 获取所有诊治类型信息
     * @return 诊治类型模型列表
     */
    List<TreatTypeModel> getAllTreatType();

    /**
     * 新增医师信息
     * @param param 医师实体对象，包含待保存的医师信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int saveDoctor(DoctorEntity param);

    /**
     * 更新医师信息
     * @param param 医师实体对象，包含待更新的医师信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int updateDoctor(DoctorEntity param);

    /**
     * 根据ID删除医师信息
     * @param id 医师ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deleteDoctorById(Long id);
}
