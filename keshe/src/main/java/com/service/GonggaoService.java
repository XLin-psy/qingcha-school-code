package com.service;

import com.entity.Gonggao;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName GonggaoService
 * @Description 公告模块业务层
 */
public interface GonggaoService {

    //保存或更新公告表数据
    Integer saveOrUpdate(Gonggao instance);

    //查询所有公告表数据
    List<Gonggao> findAll();
    List<Gonggao> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询公告表数据
    List<Gonggao> find(Gonggao instance);
    List<Gonggao> find(Gonggao instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询公告表数据
    List<Gonggao> findByEqualTo(Gonggao instance);
    List<Gonggao> findByEqualTo(Gonggao instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条公告表数据
    Gonggao findOne(Gonggao instance);

    //根据条件(字符类型完全匹配)查询查询第一条公告表数据
    Gonggao findOneByEqualTo(Gonggao instance);

    //根据id列查询公告表数据
    Gonggao findById(Integer id);

    //根据id列删除公告表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询公告表数据
    PageData<Gonggao> findPage(PageWrap<Gonggao> pageWrap);

    //根据条件(字符类型完全匹配)分页查询公告表数据
    PageData<Gonggao> findPageByEqualTo(PageWrap<Gonggao> pageWrap);

    //根据条件统计公告表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和公告表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计公告表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和公告表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计公告表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和公告表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计公告表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和公告表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);


}
