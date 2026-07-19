package com.example.doctor.mapper;

import com.example.doctor.entity.SalesLocation;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface SalesLocationMapper {
    @Select("SELECT * FROM sales_location")
    List<SalesLocation> selectAll();
    
    @Select("SELECT *, " +
            "(6371 * acos(cos(radians(#{latitude})) * cos(radians(latitude)) * " +
            "cos(radians(longitude) - radians(#{longitude})) + " +
            "sin(radians(#{latitude})) * sin(radians(latitude)))) AS distance " +
            "FROM sales_location " +
            "HAVING distance < #{radius} " +
            "ORDER BY distance")
    List<SalesLocation> selectNearby(Double longitude, Double latitude, Double radius);

    @Insert("INSERT INTO sales_location(name, address, longitude, latitude, description) " +
            "VALUES(#{name}, #{address}, #{longitude}, #{latitude}, #{description})")
    void insert(SalesLocation location);

    @Update("UPDATE sales_location SET name=#{name}, address=#{address}, " +
            "longitude=#{longitude}, latitude=#{latitude}, description=#{description} " +
            "WHERE id=#{id}")
    void update(SalesLocation location);

    @Select("SELECT * FROM sales_location WHERE id = #{id}")
    SalesLocation findById(Long id);

    @Select("SELECT * FROM sales_location")
    List<SalesLocation> findAll();
}