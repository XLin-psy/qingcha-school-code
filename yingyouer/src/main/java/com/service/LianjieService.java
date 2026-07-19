package com.service;

import com.entity.Lianjie;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName LianjieService
 * @Description 友情链接模块业务层
 */
public interface LianjieService {

    //保存或更新友情链接表数据
    Integer saveOrUpdate(Lianjie instance);

    //查询所有友情链接表数据
    List<Lianjie> findAll();
    List<Lianjie> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询友情链接表数据
    List<Lianjie> find(Lianjie instance);
    List<Lianjie> find(Lianjie instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询友情链接表数据
    List<Lianjie> findByEqualTo(Lianjie instance);
    List<Lianjie> findByEqualTo(Lianjie instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条友情链接表数据
    Lianjie findOne(Lianjie instance);

    //根据条件(字符类型完全匹配)查询查询第一条友情链接表数据
    Lianjie findOneByEqualTo(Lianjie instance);

    //根据id列查询友情链接表数据
    Lianjie findById(Integer id);

    //根据id列删除友情链接表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询友情链接表数据
    PageData<Lianjie> findPage(PageWrap<Lianjie> pageWrap);

    //根据条件(字符类型完全匹配)分页查询友情链接表数据
    PageData<Lianjie> findPageByEqualTo(PageWrap<Lianjie> pageWrap);

    //根据条件统计友情链接表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和友情链接表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计友情链接表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和友情链接表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计友情链接表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和友情链接表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计友情链接表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和友情链接表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);


}
