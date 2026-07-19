package com.service;

import com.entity.Liuyan;
import com.util.PageData;
import com.util.PageWrap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName LiuyanService
 * @Description 留言模块业务层
 */
public interface LiuyanService {

    //保存或更新留言表数据
    Integer saveOrUpdate(Liuyan instance);

    //查询所有留言表数据
    List<Liuyan> findAll();
    List<Liuyan> findAll(String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询留言表数据
    List<Liuyan> find(Liuyan instance);
    List<Liuyan> find(Liuyan instance, String sortProperty, String orderType);

    //根据条件(字符类型完全匹配)查询留言表数据
    List<Liuyan> findByEqualTo(Liuyan instance);
    List<Liuyan> findByEqualTo(Liuyan instance, String sortProperty, String orderType);

    //根据条件(字符类型模糊)查询查询第一条留言表数据
    Liuyan findOne(Liuyan instance);

    //根据条件(字符类型完全匹配)查询查询第一条留言表数据
    Liuyan findOneByEqualTo(Liuyan instance);

    //根据id列查询留言表数据
    Liuyan findById(Integer id);

    //根据id列删除留言表数据
    int deleteById(Integer id);

    //根据条件(字符类型模糊)分页查询留言表数据
    PageData<Liuyan> findPage(PageWrap<Liuyan> pageWrap);

    //根据条件(字符类型完全匹配)分页查询留言表数据
    PageData<Liuyan> findPageByEqualTo(PageWrap<Liuyan> pageWrap);

    //根据条件统计留言表count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和留言表sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计留言表count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和留言表sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计留言表count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和留言表sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计留言表count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和留言表sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);

    //根据条件(字符类型模糊)查询留言表数据
    List<Liuyan> findByusersIds(Liuyan instance, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)查询留言表数据
    List<Liuyan> equalToFindByusersIds(Liuyan instance, List<Integer> usersIds);



    //根据条件(字符类型模糊)分页查询留言表数据
    PageData<Liuyan> findPageByusersIds(PageWrap<Liuyan> pageWrap, List<Integer> usersIds);

    //根据条件(字符类型完全匹配)分页查询留言表数据
    PageData<Liuyan> equalToFindPageByusersIds(PageWrap<Liuyan> pageWrap, List<Integer> usersIds);


}
