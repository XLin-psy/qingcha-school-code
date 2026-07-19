package com.example.doctor.mapper;

import com.example.doctor.entity.MedicalInsurancePolicy;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface MedicalInsurancePolicyMapper {
    @Insert("INSERT INTO medical_insurance_policy(title, content, effective_date, expiry_date, create_time) " +
            "VALUES(#{title}, #{content}, #{effectiveDate}, #{expiryDate}, #{createTime})")
    void insert(MedicalInsurancePolicy policy);

    @Select("SELECT * FROM medical_insurance_policy WHERE id = #{id}")
    MedicalInsurancePolicy selectById(Long id);
    @Select("SELECT COUNT(*) FROM medical_insurance_policy")
    int countAll();
    @Select("SELECT * FROM medical_insurance_policy")
    List<MedicalInsurancePolicy> selectAll();

    @Update("UPDATE medical_insurance_policy SET title=#{title}, content=#{content}, " +
            "effective_date=#{effectiveDate}, expiry_date=#{expiryDate}, update_time=#{updateTime} WHERE id=#{id}")
    void update(MedicalInsurancePolicy policy);

    @Delete("DELETE FROM medical_insurance_policy WHERE id = #{id}")
    void deleteById(Long id);
}