package com.service;

import com.entity.Chengzhang;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ChengzhangService
 * @Description 成长记录模块业务层
 */

public interface ChengzhangService {

    //保存或更新成长记录表数据
    Integer saveOrUpdate(Chengzhang instance);

    //查询所有成长记录表数据
    List<Chengzhang> findAll();
    List<Chengzhang> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询成长记录表数据
    List<Chengzhang> find(Chengzhang instance);
    List<Chengzhang> find(Chengzhang instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询成长记录表数据
    List<Chengzhang> findByEqualTo(Chengzhang instance);
    List<Chengzhang> findByEqualTo(Chengzhang instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条成长记录表数据
    Chengzhang findOne(Chengzhang instance);

    //根据条件(字符类型完全匹配)查询查询第一条成长记录表数据
    Chengzhang findOneByEqualTo(Chengzhang instance);

    //根据id列查询成长记录表数据
    Chengzhang findById(Integer id);

    //根据id列删除成长记录表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询成长记录表数据
    PageData<Chengzhang> findPage(PageWrap<Chengzhang> pageWrap);

    //根据条件(字符类型完全匹配)分页查询成长记录表数据
    PageData<Chengzhang> findPageByEqualTo(PageWrap<Chengzhang> pageWrap);

    //根据条件统计成长记录表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和成长记录表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计成长记录表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和成长记录表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计成长记录表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和成长记录表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计成长记录表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和成长记录表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询成长记录表数据
    List<Chengzhang> findByyingerIds(Chengzhang instance, List<Integer> yingerIds);

    //根据条件(字符类型完全匹配)查询成长记录表数据
    List<Chengzhang> equalToFindByyingerIds(Chengzhang instance, List<Integer> yingerIds);



    //根据条件(字符类型模糊)分页查询成长记录表数据
    PageData<Chengzhang> findPageByyingerIds(PageWrap<Chengzhang> pageWrap, List<Integer> yingerIds);

    //根据条件(字符类型完全匹配)分页查询成长记录表数据
    PageData<Chengzhang> equalToFindPageByyingerIds(PageWrap<Chengzhang> pageWrap, List<Integer> yingerIds);

    //根据条件(字符类型模糊)查询成长记录表数据
    List<Chengzhang> findByusersIds(Chengzhang instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询成长记录表数据
    List<Chengzhang> equalToFindByusersIds(Chengzhang instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询成长记录表数据
    PageData<Chengzhang> findPageByusersIds(PageWrap<Chengzhang> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询成长记录表数据
    PageData<Chengzhang> equalToFindPageByusersIds(PageWrap<Chengzhang> pageWrap, List<Integer> usersIds);


}
