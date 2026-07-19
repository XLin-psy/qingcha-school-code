package com.service;

import com.entity.Zoushi;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ZoushiService
 * @Description 走失记录模块业务层
 */
public interface ZoushiService {

    //保存或更新走失记录表数据
    Integer saveOrUpdate(Zoushi instance);

    //查询所有走失记录表数据
    List<Zoushi> findAll();
    List<Zoushi> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询走失记录表数据
    List<Zoushi> find(Zoushi instance);
    List<Zoushi> find(Zoushi instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询走失记录表数据
    List<Zoushi> findByEqualTo(Zoushi instance);
    List<Zoushi> findByEqualTo(Zoushi instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条走失记录表数据
    Zoushi findOne(Zoushi instance);

    //根据条件(字符类型完全匹配)查询查询第一条走失记录表数据
    Zoushi findOneByEqualTo(Zoushi instance);

    //根据id列查询走失记录表数据
    Zoushi findById(Integer id);

    //根据id列删除走失记录表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询走失记录表数据
    PageData<Zoushi> findPage(PageWrap<Zoushi> pageWrap);

    //根据条件(字符类型完全匹配)分页查询走失记录表数据
    PageData<Zoushi> findPageByEqualTo(PageWrap<Zoushi> pageWrap);

    //根据条件统计走失记录表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和走失记录表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计走失记录表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和走失记录表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计走失记录表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和走失记录表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计走失记录表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和走失记录表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询走失记录表数据
    List<Zoushi> findByusersIds(Zoushi instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询走失记录表数据
    List<Zoushi> equalToFindByusersIds(Zoushi instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询走失记录表数据
    PageData<Zoushi> findPageByusersIds(PageWrap<Zoushi> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询走失记录表数据
    PageData<Zoushi> equalToFindPageByusersIds(PageWrap<Zoushi> pageWrap, List<Integer> usersIds);


}
