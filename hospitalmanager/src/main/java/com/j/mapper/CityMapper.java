package com.j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.j.pojo.City;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CityMapper extends BaseMapper<City> {
    List<City> findCityByProvince(String province);
    List<City> findCityByName(String cityName);
}