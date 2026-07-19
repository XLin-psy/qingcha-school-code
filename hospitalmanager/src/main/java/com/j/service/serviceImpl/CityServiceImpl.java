package com.j.service.serviceImpl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.j.mapper.CityMapper;
import com.j.pojo.City;
import com.j.service.CityService;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;

@Service
public class CityServiceImpl implements CityService {
    @Autowired
    private CityMapper cityMapper;

    @Override
    public HashMap<String, Object> findAllCities(int pageNumber, int size, String query) {
        Page<City> page = new Page<>(pageNumber, size);
        QueryWrapper<City> wrapper = new QueryWrapper<>();
        wrapper.like("city_name", query).or().like("province", query).or().like("address", query);
        IPage<City> iPage = this.cityMapper.selectPage(page, wrapper);

        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("total", iPage.getTotal());       //总条数
        hashMap.put("pages", iPage.getPages());       //总页数
        hashMap.put("pageNumber", iPage.getCurrent());//当前页
        hashMap.put("cities", iPage.getRecords());    //查询到的记录
        return hashMap;
    }

    @Override
    public City findCityById(int cityId) {
        return this.cityMapper.selectById(cityId);
    }

    // 修改：优化添加城市逻辑
    @Override
    public Boolean addCity(City city) {
        // 直接插入并根据影响行数判断是否成功
        int insertRows = this.cityMapper.insert(city);
        return insertRows > 0;
    }

    @Override
    public Boolean deleteCity(int cityId) {
        int result = this.cityMapper.deleteById(cityId);
        return result > 0;
    }

    @Override
    public Boolean modifyCity(City city) {
        int result = this.cityMapper.updateById(city);
        return result > 0;
    }

    @Override
    public List<City> findCityByProvince(String province) {
        QueryWrapper<City> wrapper = new QueryWrapper<>();
        wrapper.eq("province", province);
        return this.cityMapper.selectList(wrapper);
    }

    @Override
    public List<City> findCityByName(String cityName) {
        QueryWrapper<City> wrapper = new QueryWrapper<>();
        wrapper.eq("city_name", cityName);
        return this.cityMapper.selectList(wrapper);
    }

    @Override
    public Boolean uploadExcel(MultipartFile multipartFile) throws Exception {
        ImportParams params = new ImportParams();
        params.setHeadRows(1);
        List<City> cities = ExcelImportUtil.importExcel(multipartFile.getInputStream(), City.class, params);
        for (City city : cities) {
            this.addCity(city);
        }
        return true;
    }

    @Override
    public Boolean downloadExcel(HttpServletResponse response) throws IOException {
        List<City> cities = this.findAll();
        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams(), City.class, cities);
        ServletOutputStream stream = response.getOutputStream();
        response.setHeader("content-disposition", "attachment;fileName="+ URLEncoder.encode("销售地点信息.xlsx", "UTF-8"));
        workbook.write(stream);
        stream.close();
        workbook.close();
        return true;
    }

    @Override
    public List<City> findAll() {
        return this.cityMapper.selectList(null);
    }
}
