package com.service;

import com.entity.Yinger;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName YingerService
 * @Description 婴儿信息模块业务层
 */
public interface YingerService {

    //保存或更新婴儿信息表数据
    Integer saveOrUpdate(Yinger instance);

    //查询所有婴儿信息表数据
    List<Yinger> findAll();
    List<Yinger> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询婴儿信息表数据
    List<Yinger> find(Yinger instance);
    List<Yinger> find(Yinger instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询婴儿信息表数据
    List<Yinger> findByEqualTo(Yinger instance);
    List<Yinger> findByEqualTo(Yinger instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条婴儿信息表数据
    Yinger findOne(Yinger instance);

    //根据条件(字符类型完全匹配)查询查询第一条婴儿信息表数据
    Yinger findOneByEqualTo(Yinger instance);

    //根据id列查询婴儿信息表数据
    Yinger findById(Integer id);

    //根据id列删除婴儿信息表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询婴儿信息表数据
    PageData<Yinger> findPage(PageWrap<Yinger> pageWrap);

    //根据条件(字符类型完全匹配)分页查询婴儿信息表数据
    PageData<Yinger> findPageByEqualTo(PageWrap<Yinger> pageWrap);

    //根据条件统计婴儿信息表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和婴儿信息表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计婴儿信息表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和婴儿信息表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计婴儿信息表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和婴儿信息表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计婴儿信息表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和婴儿信息表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询婴儿信息表数据
    List<Yinger> findByusersIds(Yinger instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询婴儿信息表数据
    List<Yinger> equalToFindByusersIds(Yinger instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询婴儿信息表数据
    PageData<Yinger> findPageByusersIds(PageWrap<Yinger> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询婴儿信息表数据
    PageData<Yinger> equalToFindPageByusersIds(PageWrap<Yinger> pageWrap, List<Integer> usersIds);


}
