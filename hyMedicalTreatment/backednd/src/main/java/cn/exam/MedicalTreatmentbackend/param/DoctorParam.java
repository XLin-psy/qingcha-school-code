package cn.exam.MedicalTreatmentbackend.param;

import cn.exam.MedicalTreatmentbackend.domain.Doctor;
import lombok.Data;

/**
 * 医师查询参数类
 * 用于接收前端传入的医师查询参数和新增/更新医师的表单数据
 * 继承自Doctor领域模型，扩展了密码字段用于新增医师账户
 * 支持分页查询、关键字搜索以及医师信息的完整CRUD操作
 */
@Data
public class DoctorParam extends Doctor {
    /**
     * 新增医师的密码
     * 仅用于医师账户创建时，不会在查询结果中返回
     */
    private String pwd;
}
