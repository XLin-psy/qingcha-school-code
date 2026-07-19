package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.entity.AccountEntity;
import cn.exam.MedicalTreatmentbackend.entity.DoctorEntity;
import cn.exam.MedicalTreatmentbackend.model.TreatTypeModel;
import cn.exam.MedicalTreatmentbackend.mapper.AccountMapper;
import cn.exam.MedicalTreatmentbackend.mapper.DoctorMapper;
import cn.exam.MedicalTreatmentbackend.model.DoctorLevelModel;
import cn.exam.MedicalTreatmentbackend.model.DoctorModel;
import cn.exam.MedicalTreatmentbackend.param.DoctorParam;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.joda.time.DateTime;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 医师服务类
 * 提供医师信息的增删改查及相关业务操作
 */
@Service
@Transactional
public class DoctorService {
    @Autowired
    private DoctorMapper doctorMapper;
    
    @Autowired
    private AccountMapper accountMapper;

    /**
     * 添加医师信息并创建对应的账号密码
     * 
     * @param param 医师信息参数对象，包含医师的基本信息
     * @return 操作结果信息，成功时包含添加的数据和总页数，失败时包含错误信息
     */
    public Msg saveDoctor(DoctorParam param) {
        // 创建账号实体
        AccountEntity accountEntity = new AccountEntity();
        accountEntity.setPhoneNumber(param.getPhoneNumber());
        // 构建用户名：姓名+手机号后四位
        accountEntity.setUname(param.getName() + param.getPhoneNumber().substring(7));
        accountEntity.setRealname(param.getName());
        // 加密密码
        accountEntity.setPwd(new BCryptPasswordEncoder().encode(param.getPwd()));
        accountEntity.setCreatetime(new DateTime().toDate());
        accountEntity.setUpdatetime(new DateTime().toDate());
        // 设置用户角色为医生
        accountEntity.setUtype("ROLE_2");
        
        // 检查手机号是否已被使用
        int checkPhone = accountMapper.checkPhone(param.getPhoneNumber());
        if (checkPhone > 0) {
            return Msg.fail().code(10001).mess("手机号已被使用");
        }
        
        try {
            // 注册账号
            int accountResult = accountMapper.regist(accountEntity);
            
            // 创建医生实体
            DoctorEntity doctorEntity = new DoctorEntity();
            BeanUtils.copyProperties(param, doctorEntity);
            doctorEntity.setCreateTime(new DateTime().toDate());
            doctorEntity.setUpdateTime(new DateTime().toDate());
            doctorEntity.setAccountId(accountEntity.getId());
            
            // 保存医生信息
            int doctorResult = doctorMapper.saveDoctor(doctorEntity);
            
            if (accountResult > 0 && doctorResult > 0) {
                // 获取医生总数用于计算页数
                List<DoctorModel> allDoctor = doctorMapper.getAllDoctor(null);
                doctorEntity.setTotal((long) allDoctor.size());
                // 清空密码信息
                param.setPwd("");
                // 计算总页数，每页5条数据
                Long totalPages = doctorEntity.getTotal() % 5 == 0 ? 
                                 (doctorEntity.getTotal() / 5) : (doctorEntity.getTotal() / 5) + 1;
                
                return Msg.success()
                       .mess("添加成功")
                       .data("pages", totalPages)
                       .data("addData", param);
            }
        } catch (DuplicateKeyException e) {
            return Msg.fail().mess("该账号已经注册");
        }
        
        return Msg.fail().mess("添加失败");
    }
    /**
     * 修改医师信息
     * 
     * @param id 医师ID
     * @param param 包含更新后医师信息的参数对象
     * @return 操作结果信息，成功时包含更新后的数据，失败时包含错误信息
     */
    public Msg updateDoctor(Long id, DoctorParam param) {
        // 检查手机号是否已被使用
        int checkPhone = accountMapper.checkPhone(param.getPhoneNumber());
        if (checkPhone > 0) {
            return Msg.fail().code(10001).mess("手机号已被使用");
        }
        
        // 更新账号信息
        AccountEntity accountEntity = new AccountEntity();
        accountEntity.setId(param.getAccountId());
        accountEntity.setUpdatetime(new DateTime().toDate());
        accountEntity.setUname(param.getName() + param.getPhoneNumber().substring(7));
        accountEntity.setPhoneNumber(param.getPhoneNumber());
        int accountResult = accountMapper.updateAccount(accountEntity);
        
        // 更新医师信息
        DoctorEntity doctorEntity = new DoctorEntity();
        BeanUtils.copyProperties(param, doctorEntity);
        doctorEntity.setId(id);
        doctorEntity.setUpdateTime(new DateTime().toDate());
        int doctorResult = doctorMapper.updateDoctor(doctorEntity);
        
        if (accountResult > 0 && doctorResult > 0) {
            // 清空密码信息
            param.setPwd("");
            return Msg.success().mess("修改成功").data("updateData", param);
        }
        
        return Msg.fail().mess("修改失败");
    }

    /**
     * 根据ID删除医师信息及其对应的账号
     * 
     * @param id 医师ID
     * @return 操作结果信息，成功时包含删除状态，失败时包含错误信息
     *         注：返回值中deleteDocInfo和deleteDocAccount都为1表示医师信息和账号都删除成功
     */
    public Msg deleteDoctorById(Long id) {
        // 执行删除操作（根据mapper实现，可能同时删除医师信息和账号）
        int deleteResult = doctorMapper.deleteDoctorById(id);
        
        // 根据返回结果判断是否删除成功（这里假设返回值>=2表示同时删除了医师信息和账号）
        if (deleteResult >= 2) {
            return Msg.success()
                   .mess("删除成功")
                   .data("deleteDocInfo", 1)
                   .data("deleteDocAccount", 1);
        }
        
        return Msg.fail().mess("删除失败");
    }

    /**
     * 重置医师密码为默认密码
     * 
     * @param id 医师账号ID
     * @return 操作结果信息，包含重置成功或失败的消息
     *         注：默认密码为"666666"，会通过BCrypt加密后存储
     */
    public Msg resetPwd(Long id) {
        // 生成默认密码的加密版本
        String encryptedPwd = new BCryptPasswordEncoder().encode("666666");
        
        // 执行密码重置操作
        int resetResult = accountMapper.resetPwd(id, encryptedPwd);
        
        if (resetResult > 0) {
            return Msg.success().mess("重置成功");
        }
        
        return Msg.fail().mess("重置失败");
    }
    /**
     * 关键字搜索和分页查询医师列表
     * 
     * @param param 查询参数对象，包含分页信息和搜索关键字
     * @return 操作结果信息，包含分页后的医师列表数据
     */
    public Msg getDoctorWithPage(DoctorParam param) {
        // 校验并设置默认分页大小
        if (param.getSize() == 0) {
            param.setSize(1);
        }
        
        // 设置分页参数
        PageHelper.startPage(param.getPn(), param.getSize());
        
        // 执行查询获取医师列表
        List<DoctorModel> doctorList = doctorMapper.getAllDoctor(param);
        
        // 封装分页信息（5表示导航页码数）
        PageInfo<DoctorModel> pageInfo = new PageInfo<>(doctorList, 5);
        
        return Msg.success().data("doctorInfo", pageInfo);
    }
    /**
     * 获取所有的医生级别信息和诊治类型信息
     * 
     * @return 操作结果信息，包含所有医生级别列表和诊治类型列表
     */
    public Msg getLevelAndType() {
        // 获取所有诊治类型信息
        List<TreatTypeModel> treatTypeList = doctorMapper.getAllTreatType();
        
        // 获取所有医生级别信息
        List<DoctorLevelModel> doctorLevelList = doctorMapper.getAllLevel();
        
        return Msg.success()
               .data("allTreatType", treatTypeList)
               .data("allLevel", doctorLevelList);
    }
}