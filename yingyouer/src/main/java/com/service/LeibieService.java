package com.service;

import com.entity.Leibie;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName LeibieService
 * @Description 类别模块业务层
 */
public interface LeibieService {

    //保存或更新类别表数据
    Integer saveOrUpdate(Leibie instance);

    //查询所有类别表数据
    List<Leibie> findAll();
    List<Leibie> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询类别表数据
    List<Leibie> find(Leibie instance);
    List<Leibie> find(Leibie instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询类别表数据
    List<Leibie> findByEqualTo(Leibie instance);
    List<Leibie> findByEqualTo(Leibie instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条类别表数据
    Leibie findOne(Leibie instance);

    //根据条件(字符类型完全匹配)查询查询第一条类别表数据
    Leibie findOneByEqualTo(Leibie instance);

    //根据id列查询类别表数据
    Leibie findById(Integer id);

    //根据id列删除类别表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询类别表数据
    PageData<Leibie> findPage(PageWrap<Leibie> pageWrap);

    //根据条件(字符类型完全匹配)分页查询类别表数据
    PageData<Leibie> findPageByEqualTo(PageWrap<Leibie> pageWrap);

    //根据条件统计类别表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和类别表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计类别表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和类别表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计类别表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和类别表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计类别表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和类别表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);


}
