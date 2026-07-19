package com.service;

import com.entity.Shoucang;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ShoucangService
 * @Description 收藏模块业务层
 */
public interface ShoucangService {

    //保存或更新收藏表数据
    Integer saveOrUpdate(Shoucang instance);

    //查询所有收藏表数据
    List<Shoucang> findAll();
    List<Shoucang> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询收藏表数据
    List<Shoucang> find(Shoucang instance);
    List<Shoucang> find(Shoucang instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询收藏表数据
    List<Shoucang> findByEqualTo(Shoucang instance);
    List<Shoucang> findByEqualTo(Shoucang instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条收藏表数据
    Shoucang findOne(Shoucang instance);

    //根据条件(字符类型完全匹配)查询查询第一条收藏表数据
    Shoucang findOneByEqualTo(Shoucang instance);

    //根据id列查询收藏表数据
    Shoucang findById(Integer id);

    //根据id列删除收藏表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询收藏表数据
    PageData<Shoucang> findPage(PageWrap<Shoucang> pageWrap);

    //根据条件(字符类型完全匹配)分页查询收藏表数据
    PageData<Shoucang> findPageByEqualTo(PageWrap<Shoucang> pageWrap);

    //根据条件统计收藏表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和收藏表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计收藏表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和收藏表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计收藏表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和收藏表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计收藏表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和收藏表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询收藏表数据
    List<Shoucang> findByshipinIds(Shoucang instance, List<Integer> shipinIds);

    //根据条件(字符类型完全匹配)查询收藏表数据
    List<Shoucang> equalToFindByshipinIds(Shoucang instance, List<Integer> shipinIds);



    //根据条件(字符类型模糊)分页查询收藏表数据
    PageData<Shoucang> findPageByshipinIds(PageWrap<Shoucang> pageWrap, List<Integer> shipinIds);

    //根据条件(字符类型完全匹配)分页查询收藏表数据
    PageData<Shoucang> equalToFindPageByshipinIds(PageWrap<Shoucang> pageWrap, List<Integer> shipinIds);

    //根据条件(字符类型模糊)查询收藏表数据
    List<Shoucang> findByusersIds(Shoucang instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询收藏表数据
    List<Shoucang> equalToFindByusersIds(Shoucang instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询收藏表数据
    PageData<Shoucang> findPageByusersIds(PageWrap<Shoucang> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询收藏表数据
    PageData<Shoucang> equalToFindPageByusersIds(PageWrap<Shoucang> pageWrap, List<Integer> usersIds);


}
