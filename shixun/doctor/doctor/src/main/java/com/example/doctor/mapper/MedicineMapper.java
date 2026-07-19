package com.example.doctor.mapper;

import com.example.doctor.entity.Medicine;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface MedicineMapper {
    @Insert("INSERT INTO medicine(name, specification, manufacturer, price, image_url, description, create_time) " +
            "VALUES(#{name}, #{specification}, #{manufacturer}, #{price}, #{imageUrl}, #{description}, #{createTime})")
    void insert(Medicine medicine);

    @Select("SELECT * FROM medicine WHERE id = #{id}")
    Medicine selectById(Long id);

    @Select("SELECT * FROM medicine")
    List<Medicine> selectAll();
    @Select("SELECT COUNT(*) FROM medicine")
    int countAll();
    @Update("UPDATE medicine SET name=#{name}, specification=#{specification}, " +
            "manufacturer=#{manufacturer}, price=#{price}, image_url=#{imageUrl}, " +
            "description=#{description}, update_time=#{updateTime} WHERE id=#{id}")
    void update(Medicine medicine);

    @Delete("DELETE FROM medicine WHERE id = #{id}")
    void deleteById(Long id);
}