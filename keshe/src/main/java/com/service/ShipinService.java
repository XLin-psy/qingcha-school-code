package com.service;

import com.entity.Shipin;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ShipinService
 * @Description 早教课程模块业务层
 */
public interface ShipinService {

    //保存或更新早教课程表数据
    Integer saveOrUpdate(Shipin instance);

    //查询所有早教课程表数据
    List<Shipin> findAll();
    List<Shipin> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询早教课程表数据
    List<Shipin> find(Shipin instance);
    List<Shipin> find(Shipin instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询早教课程表数据
    List<Shipin> findByEqualTo(Shipin instance);
    List<Shipin> findByEqualTo(Shipin instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条早教课程表数据
    Shipin findOne(Shipin instance);

    //根据条件(字符类型完全匹配)查询查询第一条早教课程表数据
    Shipin findOneByEqualTo(Shipin instance);

    //根据id列查询早教课程表数据
    Shipin findById(Integer id);

    //根据id列删除早教课程表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询早教课程表数据
    PageData<Shipin> findPage(PageWrap<Shipin> pageWrap);

    //根据条件(字符类型完全匹配)分页查询早教课程表数据
    PageData<Shipin> findPageByEqualTo(PageWrap<Shipin> pageWrap);

    //根据条件统计早教课程表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和早教课程表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计早教课程表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和早教课程表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计早教课程表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和早教课程表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计早教课程表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和早教课程表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询早教课程表数据
    List<Shipin> findByleibieIds(Shipin instance, List<Integer> leibieIds);

    //根据条件(字符类型完全匹配)查询早教课程表数据
    List<Shipin> equalToFindByleibieIds(Shipin instance, List<Integer> leibieIds);



    //根据条件(字符类型模糊)分页查询早教课程表数据
    PageData<Shipin> findPageByleibieIds(PageWrap<Shipin> pageWrap, List<Integer> leibieIds);

    //根据条件(字符类型完全匹配)分页查询早教课程表数据
    PageData<Shipin> equalToFindPageByleibieIds(PageWrap<Shipin> pageWrap, List<Integer> leibieIds);


}
