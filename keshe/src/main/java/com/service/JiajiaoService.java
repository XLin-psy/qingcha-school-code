package com.service;

import com.entity.Jiajiao;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName JiajiaoService
 * @Description 招聘家教模块业务层
 */
public interface JiajiaoService {

    //保存或更新招聘家教表数据
    Integer saveOrUpdate(Jiajiao instance);

    //查询所有招聘家教表数据
    List<Jiajiao> findAll();
    List<Jiajiao> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询招聘家教表数据
    List<Jiajiao> find(Jiajiao instance);
    List<Jiajiao> find(Jiajiao instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询招聘家教表数据
    List<Jiajiao> findByEqualTo(Jiajiao instance);
    List<Jiajiao> findByEqualTo(Jiajiao instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条招聘家教表数据
    Jiajiao findOne(Jiajiao instance);

    //根据条件(字符类型完全匹配)查询查询第一条招聘家教表数据
    Jiajiao findOneByEqualTo(Jiajiao instance);

    //根据id列查询招聘家教表数据
    Jiajiao findById(Integer id);

    //根据id列删除招聘家教表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询招聘家教表数据
    PageData<Jiajiao> findPage(PageWrap<Jiajiao> pageWrap);

    //根据条件(字符类型完全匹配)分页查询招聘家教表数据
    PageData<Jiajiao> findPageByEqualTo(PageWrap<Jiajiao> pageWrap);

    //根据条件统计招聘家教表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和招聘家教表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计招聘家教表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和招聘家教表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计招聘家教表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和招聘家教表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计招聘家教表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和招聘家教表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询招聘家教表数据
    List<Jiajiao> findByusersIds(Jiajiao instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询招聘家教表数据
    List<Jiajiao> equalToFindByusersIds(Jiajiao instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询招聘家教表数据
    PageData<Jiajiao> findPageByusersIds(PageWrap<Jiajiao> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询招聘家教表数据
    PageData<Jiajiao> equalToFindPageByusersIds(PageWrap<Jiajiao> pageWrap, List<Integer> usersIds);


}
