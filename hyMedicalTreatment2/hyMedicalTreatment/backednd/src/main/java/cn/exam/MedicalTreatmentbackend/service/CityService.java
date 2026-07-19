package cn.exam.MedicalTreatmentbackend.service;

import cn.exam.MedicalTreatmentbackend.domain.City;
import cn.exam.MedicalTreatmentbackend.entity.CityEntity;
import cn.exam.MedicalTreatmentbackend.mapper.CityMapper;
import cn.exam.MedicalTreatmentbackend.mapper.MedicalPolicyMapper;
import cn.exam.MedicalTreatmentbackend.model.CityModel;
import cn.exam.MedicalTreatmentbackend.util.Msg;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 城市服务类，提供城市信息的增删改查及相关业务操作
 */
@Service
public class CityService {
    @Autowired
    private CityMapper cityMapper;
    
    @Autowired
    private MedicalPolicyMapper medicalPolicyMapper;

    /**
     * 获取所有城市信息并分页，name不为空则模糊查询,当pn和size为null,则整页查询
     * 
     * @param pn 当前页码
     * @param size 每页显示数量
     * @param name 城市名称（模糊查询关键字）
     * @return 包含分页信息的城市列表
     */
    public PageInfo<CityModel> getCityWithPage(Integer pn, Integer size, String name) {
        // 设置默认分页参数
        if (pn == null && size == null) {
            pn = 1;
            size = 0;
        }
        
        // 设置分页参数
        PageHelper.startPage(pn, size);
        
        // 执行查询获取城市列表
        List<CityModel> cityList = cityMapper.getAllCity(name);
        
        // 封装分页信息，显示5个导航页
        PageInfo<CityModel> pageInfo = new PageInfo<>(cityList, 5);
        
        return pageInfo;
    }

    /**
     * 根据ID查找单个城市信息
     * 
     * @param id 城市ID
     * @return 操作结果信息，包含查询到的城市信息或未找到的提示
     */
    public Msg getCityById(Integer id) {
        // 根据ID查询城市信息
        City city = cityMapper.getCityById(id);
        
        if (city == null) {
            return Msg.fail().mess("没有找到");
        }
        
        return Msg.success().data("city", city);
    }

    /**
     * 添加一个城市信息
     * 
     * @param cityNumber 城市编号
     * @return 操作结果信息，包含添加成功或失败的消息及总页数
     */
    public Msg saveCity(Integer cityNumber) {
        // 创建城市对象
        City city = new City();
        Date currentDate = new Date();
        
        // 设置城市属性
        city.setCityNumber(cityNumber);
        city.setCreatetime(currentDate);
        city.setUpdatetime(currentDate);
        
        // 转换为实体对象
        CityEntity cityEntity = new CityEntity();
        BeanUtils.copyProperties(city, cityEntity);
        
        // 执行添加操作
        int saveResult = cityMapper.saveCity(cityEntity);
        
        if (saveResult > 0) {
            // 计算总页数（每页5条数据）
            Long totalPages = cityEntity.getTotal() % 5 == 0 ? (cityEntity.getTotal() / 5) : (cityEntity.getTotal() / 5) + 1;
            return Msg.success().data("pages", totalPages).mess("添加成功");
        }
        
        return Msg.fail().mess("添加失败");
    }

    /**
     * 根据ID删除城市信息及关联的医保政策
     * 
     * @param id 城市ID
     * @return 操作结果信息，包含删除成功或失败的消息
     */
    public Msg deleteCityById(Integer id) {
        // 删除城市基本信息
        int deleteCityResult = cityMapper.deleteCityById(id);
        
        // 删除与该城市关联的医保政策
        medicalPolicyMapper.deleteByCity(id);
        
        if (deleteCityResult > 0) {
            return Msg.success().mess("删除成功");
        } else {
            return Msg.fail().mess("删除失败");
        }
    }

    /**
     * 检查指定编号的城市是否存在
     * 
     * @param number 城市编号
     * @return 存在返回1，不存在返回0
     */
    public int checkCityByName(Integer number) {
        return cityMapper.checkCityByName(number);
    }
}
