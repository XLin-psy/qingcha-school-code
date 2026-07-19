package com.j.controller;

import com.j.pojo.City;
import com.j.service.CityService;
import com.j.utils.ResponseData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/city")
public class CityController {
    @Autowired
    private CityService cityService;

    /**
     * 分页查询所有销售地点
     */
    @RequestMapping("findAllCities")
    public ResponseData findAllCities(int pageNumber, int size, String query) {
        return ResponseData.success("分页查询所有销售地点成功", this.cityService.findAllCities(pageNumber, size, query));
    }

    /**
     * 根据ID查找销售地点
     */
    @RequestMapping("findCityById")
    public ResponseData findCityById(int cityId) {
        City city = this.cityService.findCityById(cityId);
        if (city != null) {
            return ResponseData.success("查询销售地点成功", city);
        }
        return ResponseData.fail("未找到该销售地点");
    }

    /**
     * 增加销售地点
     */
    @RequestMapping(value = "addCity", method = RequestMethod.POST)
    public ResponseData addCity(@RequestBody City city) {
        if (this.cityService.addCity(city)) {
            return ResponseData.success("添加销售地点成功");
        }
        return ResponseData.fail("添加销售地点失败，城市ID可能已存在");
    }

    /**
     * 删除销售地点
     */
    @RequestMapping("deleteCity")
    public ResponseData deleteCity(int cityId) {
        if (this.cityService.deleteCity(cityId)) {
            return ResponseData.success("删除销售地点成功");
        }
        return ResponseData.fail("删除销售地点失败");
    }

    /**
     * 修改销售地点
     */
    @RequestMapping(value = "modifyCity", method = RequestMethod.POST)
    public ResponseData modifyCity(@RequestBody City city) {
        if (this.cityService.modifyCity(city)) {
            return ResponseData.success("修改销售地点成功");
        }
        return ResponseData.fail("修改销售地点失败");
    }

    /**
     * 根据省份查询销售地点
     */
    @RequestMapping("findCityByProvince")
    public ResponseData findCityByProvince(String province) {
        List<City> cities = this.cityService.findCityByProvince(province);
        return ResponseData.success("根据省份查询销售地点成功", cities);
    }

    /**
     * 根据城市名称查询销售地点
     */
    @RequestMapping("findCityByName")
    public ResponseData findCityByName(String cityName) {
        List<City> cities = this.cityService.findCityByName(cityName);
        return ResponseData.success("根据城市名称查询销售地点成功", cities);
    }

    /**
     * 上传Excel导入数据
     */
    @RequestMapping(value = "uploadExcel", method = RequestMethod.POST)
    public ResponseData uploadExcel(@RequestParam("file") MultipartFile multipartFile) throws Exception {
        if (this.cityService.uploadExcel(multipartFile)) {
            return ResponseData.success("上传Excel导入数据成功");
        }
        return ResponseData.fail("上传Excel导入数据失败");
    }

    /**
     * Excel导出数据
     */
    @RequestMapping("downloadExcel")
    public ResponseData downloadExcel(HttpServletResponse response) throws IOException, IOException {
        if (this.cityService.downloadExcel(response)) {
            return ResponseData.success("Excel导出数据成功");
        }
        return ResponseData.fail("Excel导出数据失败");
    }
}