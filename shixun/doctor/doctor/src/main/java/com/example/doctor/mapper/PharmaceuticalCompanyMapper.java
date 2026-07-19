package com.example.doctor.mapper;

import com.example.doctor.entity.PharmaceuticalCompany;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface PharmaceuticalCompanyMapper {
    @Insert("INSERT INTO pharmaceutical_company(name, address, contact, phone, create_time) " +
            "VALUES(#{name}, #{address}, #{contact}, #{phone}, #{createTime})")
    void insert(PharmaceuticalCompany company);

    @Select("SELECT * FROM pharmaceutical_company WHERE id = #{id}")
    PharmaceuticalCompany selectById(Long id);

    @Select("SELECT * FROM pharmaceutical_company")
    List<PharmaceuticalCompany> selectAll();
    @Select("SELECT COUNT(*) FROM pharmaceutical_company")
    int countAll();
    @Update("UPDATE pharmaceutical_company SET name=#{name}, address=#{address}, " +
            "contact=#{contact}, phone=#{phone}, update_time=#{updateTime} WHERE id=#{id}")
    void update(PharmaceuticalCompany company);

    @Delete("DELETE FROM pharmaceutical_company WHERE id = #{id}")
    void deleteById(Long id);
}