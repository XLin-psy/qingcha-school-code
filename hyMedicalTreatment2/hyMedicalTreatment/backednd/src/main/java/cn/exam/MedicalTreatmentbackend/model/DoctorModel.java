package cn.exam.MedicalTreatmentbackend.model;

import cn.exam.MedicalTreatmentbackend.domain.Doctor;
import lombok.Data;

/**
 * 医师业务模型类
 * 继承自Doctor领域模型，用于向前端返回医师详细信息
 */
@Data
public class DoctorModel extends Doctor {
    /**
     * 医师诊治类型名称
     */
    private String treatType;
    
    /**
     * 医师级别名称
     */
    private String doctorLevel;
}
