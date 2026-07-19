package com.service;

import com.entity.Pinglun;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName PinglunService
 * @Description 评论模块业务层
 */
public interface PinglunService {

    //保存或更新评论表数据
    Integer saveOrUpdate(Pinglun instance);

    //查询所有评论表数据
    List<Pinglun> findAll();
    List<Pinglun> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询评论表数据
    List<Pinglun> find(Pinglun instance);
    List<Pinglun> find(Pinglun instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询评论表数据
    List<Pinglun> findByEqualTo(Pinglun instance);
    List<Pinglun> findByEqualTo(Pinglun instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条评论表数据
    Pinglun findOne(Pinglun instance);

    //根据条件(字符类型完全匹配)查询查询第一条评论表数据
    Pinglun findOneByEqualTo(Pinglun instance);

    //根据id列查询评论表数据
    Pinglun findById(Integer id);

    //根据id列删除评论表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询评论表数据
    PageData<Pinglun> findPage(PageWrap<Pinglun> pageWrap);

    //根据条件(字符类型完全匹配)分页查询评论表数据
    PageData<Pinglun> findPageByEqualTo(PageWrap<Pinglun> pageWrap);

    //根据条件统计评论表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和评论表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计评论表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和评论表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计评论表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和评论表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计评论表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和评论表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询评论表数据
    List<Pinglun> findByshipinIds(Pinglun instance, List<Integer> shipinIds);

    //根据条件(字符类型完全匹配)查询评论表数据
    List<Pinglun> equalToFindByshipinIds(Pinglun instance, List<Integer> shipinIds);



    //根据条件(字符类型模糊)分页查询评论表数据
    PageData<Pinglun> findPageByshipinIds(PageWrap<Pinglun> pageWrap, List<Integer> shipinIds);

    //根据条件(字符类型完全匹配)分页查询评论表数据
    PageData<Pinglun> equalToFindPageByshipinIds(PageWrap<Pinglun> pageWrap, List<Integer> shipinIds);

    //根据条件(字符类型模糊)查询评论表数据
    List<Pinglun> findByusersIds(Pinglun instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询评论表数据
    List<Pinglun> equalToFindByusersIds(Pinglun instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询评论表数据
    PageData<Pinglun> findPageByusersIds(PageWrap<Pinglun> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询评论表数据
    PageData<Pinglun> equalToFindPageByusersIds(PageWrap<Pinglun> pageWrap, List<Integer> usersIds);


}
