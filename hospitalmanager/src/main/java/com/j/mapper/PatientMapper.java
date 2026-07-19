package com.j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.j.pojo.Patient;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientMapper extends BaseMapper<Patient> {
    Integer patientAge(@Param("startAge") int startAge, @Param("endAge") int endAge);

}
