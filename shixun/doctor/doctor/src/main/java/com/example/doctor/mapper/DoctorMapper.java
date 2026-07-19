package com.example.doctor.mapper;

import com.example.doctor.entity.Doctor;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface DoctorMapper {
    @Insert("INSERT INTO doctor(name, department, title, specialty, introduction, image_url, create_time) " +
            "VALUES(#{name}, #{department}, #{title}, #{specialty}, #{introduction}, #{imageUrl}, #{createTime})")
    void insert(Doctor doctor);

    @Select("SELECT * FROM doctor WHERE id = #{id}")
    Doctor selectById(Long id);

    @Select("SELECT * FROM doctor")
    List<Doctor> selectAll();
    @Select("SELECT COUNT(*) FROM doctor")
    int countAll();
    @Update("UPDATE doctor SET name=#{name}, department=#{department}, " +
            "title=#{title}, specialty=#{specialty}, introduction=#{introduction}, " +
            "image_url=#{imageUrl}, update_time=#{updateTime} WHERE id=#{id}")
    void update(Doctor doctor);

    @Delete("DELETE FROM doctor WHERE id = #{id}")
    void deleteById(Long id);
}