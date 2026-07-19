package com.j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.j.pojo.Doctor;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @ClassName:DoctorMapper
 * @Author:J
 * @Description:
 * @DateTime:2023/10/20 10:00
 **/
@Repository
public interface DoctorMapper extends BaseMapper<Doctor> {
    List<Doctor> findDoctorBySection(String dSection);
    Boolean updateStar(@Param("dId")int dId, @Param("dStar")Double dStar);
}
