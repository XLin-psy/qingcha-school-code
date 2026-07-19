package com.service;

import com.entity.Gexing;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName GexingService
 * @Description 成长计划模块业务层
 */
public interface GexingService {

    //保存或更新成长计划表数据
    Integer saveOrUpdate(Gexing instance);

    //查询所有成长计划表数据
    List<Gexing> findAll();
    List<Gexing> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询成长计划表数据
    List<Gexing> find(Gexing instance);
    List<Gexing> find(Gexing instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询成长计划表数据
    List<Gexing> findByEqualTo(Gexing instance);
    List<Gexing> findByEqualTo(Gexing instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条成长计划表数据
    Gexing findOne(Gexing instance);

    //根据条件(字符类型完全匹配)查询查询第一条成长计划表数据
    Gexing findOneByEqualTo(Gexing instance);

    //根据id列查询成长计划表数据
    Gexing findById(Integer id);

    //根据id列删除成长计划表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询成长计划表数据
    PageData<Gexing> findPage(PageWrap<Gexing> pageWrap);

    //根据条件(字符类型完全匹配)分页查询成长计划表数据
    PageData<Gexing> findPageByEqualTo(PageWrap<Gexing> pageWrap);

    //根据条件统计成长计划表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和成长计划表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计成长计划表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和成长计划表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计成长计划表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和成长计划表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计成长计划表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和成长计划表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询成长计划表数据
    List<Gexing> findByusersIds(Gexing instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询成长计划表数据
    List<Gexing> equalToFindByusersIds(Gexing instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询成长计划表数据
    PageData<Gexing> findPageByusersIds(PageWrap<Gexing> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询成长计划表数据
    PageData<Gexing> equalToFindPageByusersIds(PageWrap<Gexing> pageWrap, List<Integer> usersIds);


}
