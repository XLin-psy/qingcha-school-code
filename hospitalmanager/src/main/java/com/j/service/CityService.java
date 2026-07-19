package com.j.service;


import com.j.pojo.City;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public interface CityService {
    /**
     * 分页查询所有销售地点
     */
    HashMap<String, Object> findAllCities(int pageNumber, int size, String query);

    /**
     * 根据ID查找销售地点
     */
    City findCityById(int cityId);

    /**
     * 增加销售地点
     */
    Boolean addCity(City city);

    /**
     * 删除销售地点
     */
    Boolean deleteCity(int cityId);

    /**
     * 修改销售地点
     */
    Boolean modifyCity(City city);

    /**
     * 根据省份查询销售地点
     */
    List<City> findCityByProvince(String province);

    /**
     * 根据城市名称查询销售地点
     */
    List<City> findCityByName(String cityName);

    /**
     * 上传Excel导入数据
     */
    Boolean uploadExcel(MultipartFile multipartFile) throws Exception;

    /**
     * Excel导出数据
     */
    Boolean downloadExcel(HttpServletResponse response) throws IOException;

    /**
     * 查询所有销售地点不分页
     */
    List<City> findAll();
}
