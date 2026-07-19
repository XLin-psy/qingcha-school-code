package cn.exam.MedicalTreatmentbackend.mapper;

import cn.exam.MedicalTreatmentbackend.domain.City;
import cn.exam.MedicalTreatmentbackend.entity.CityEntity;
import cn.exam.MedicalTreatmentbackend.model.CityModel;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 城市管理数据访问接口
 * 提供城市信息的查询、添加、删除等数据库操作
 */
@Component
public interface CityMapper {

    /**
     * 获取所有城市信息
     * @param name 城市名称关键字，为空时查询所有城市，不为空时进行模糊查询
     * @return 城市模型列表
     */
    List<CityModel> getAllCity(String name);

    /**
     * 根据ID查找城市信息
     * @param id 城市ID
     * @return 城市对象
     */
    City getCityById(Integer id);

    /**
     * 添加城市信息
     * @param city 城市实体对象，包含待添加的城市信息
     * @return 影响的行数，1表示成功，0表示失败
     */
    int saveCity(CityEntity city);

    /**
     * 根据ID删除城市信息
     * @param id 城市ID
     * @return 影响的行数，1表示成功，0表示失败
     */
    int deleteCityById(Integer id);

    /**
     * 查询城市是否存在
     * @param number 城市编号
     * @return 存在数量，大于0表示存在
     */
    int checkCityByName(Integer number);

}
