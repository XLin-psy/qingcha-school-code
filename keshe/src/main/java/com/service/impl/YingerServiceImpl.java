package com.service.impl;

import com.dao.*;
import com.entity.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.service.*;
import com.util.encode;
import com.util.ExampleBuilder;
import com.util.PageData;
import com.util.PageWrap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

/**
 * @ClassName YingerServiceImpl
 * @Description 婴儿信息模块业务实现层
 */
@Service
public class YingerServiceImpl implements YingerService {

    @Autowired
    private YingerMapper yingerMapper;

    @Autowired
    private UsersMapper usersMapper;


    //保存或更新婴儿信息表yinger
    @Override
    public Integer saveOrUpdate(Yinger instance) {
        if(null != instance.getId() && instance.getId() > 0) {
            yingerMapper.updateByPrimaryKeySelective(instance);
        }else {
            yingerMapper.insertSelective(instance);
        }
        return instance.getId();
    }

    //查询婴儿信息表yinger
    @Override
    public List<Yinger> findAll() {
        return findAll("id","desc");
    }

    @Override
    public List<Yinger> findAll(String sortProperty, String orderType) {
        YingerExample yingerExample = new YingerExample();
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        yingerExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)查询婴儿信息表yinger
    @Override
    public List<Yinger> find(Yinger instance) {
        return find(instance,"id","desc");
    }

    @Override
    public List<Yinger> find(Yinger instance, String sortProperty, String orderType) {
        YingerExample yingerExample = getYingerExampleByLike(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        yingerExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询婴儿信息表yinger
    @Override
    public List<Yinger> findByEqualTo(Yinger instance) {
        return findByEqualTo(instance,"id","desc");
    }

    @Override
    public List<Yinger> findByEqualTo(Yinger instance, String sortProperty, String orderType) {
        YingerExample yingerExample = getYingerExampleByEqualTo(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        yingerExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return list;
    }


    //根据条件(字符类型模糊匹配)查询婴儿信息表yinger最后一条数据
    @Override
    public Yinger findOne(Yinger instance) {
        List<Yinger> list = find(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据条件(字符类型完全匹配)查询婴儿信息表yinger最后一条数据
    @Override
    public Yinger findOneByEqualTo(Yinger instance) {
        List<Yinger> list = findByEqualTo(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据id列查询婴儿信息表yinger数据
    @Override
    public Yinger findById(Integer id) {
        Yinger info = yingerMapper.selectByPrimaryKey(id);
        setFatherInfo(info);
        return info;
    }

    //根据主键id列删除婴儿信息表yinger数据
    @Override
    public int deleteById(Integer id) {
        return yingerMapper.deleteByPrimaryKey(id);
    }


    //根据条件(字符类型模糊匹配)分页查询婴儿信息表yinger数据
    @Override
    public PageData<Yinger> findPage(PageWrap<Yinger> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        YingerExample yingerExample = getYingerExampleByLike(pageWrap.getModel());
        yingerExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询婴儿信息表yinger数据
    @Override
    public PageData<Yinger> findPageByEqualTo(PageWrap<Yinger> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        YingerExample yingerExample = getYingerExampleByEqualTo(pageWrap.getModel());
        yingerExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件统计婴儿信息表count
    @Override
    public Integer selectCount(Map<String, Object> params) {
        return yingerMapper.selectCount(params);
    }

    //根据条件求和婴儿信息表sum
    @Override
    public Integer selectSum(Map<String, Object> params) {
        return yingerMapper.selectSum(params);
    }

    //按字段分组统计婴儿信息表count
    @Override
    public List<Map<String, Object>> selectCountGroup(Map<String, Object> params) {
        return yingerMapper.selectCountGroup(params);
    }

    //按字段分组求和婴儿信息表sum
    @Override
    public List<Map<String, Object>> selectSumGroup(Map<String, Object> params) {
        return yingerMapper.selectSumGroup(params);
    }

    //按日期或时间统计婴儿信息表count
    @Override
    public List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params) {
        return yingerMapper.selectCountGroupByDate(params);
    }

    //按日期或时间求和婴儿信息表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params) {
        return yingerMapper.selectSumGroupByDate(params);
    }

    //关联父表按父表列统计婴儿信息表count
    @Override
    public List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params) {
        return yingerMapper.selectCountGroupByFatherId(params);
    }

    //关联父表按父表列求和婴儿信息表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params) {
        return yingerMapper.selectSumGroupByFatherId(params);
    }

    //父表信息
    private void setFatherInfo(Yinger info){
        if (null != info){
            Users users= usersMapper.selectByPrimaryKey(info.getUsersid());
            info.setUsers(users);


        }
    }

    //字符类型模糊查询条件构造器
    private YingerExample getYingerExampleByLike(Yinger instance) {
        YingerExample yingerExample = new YingerExample();
        YingerExample.Criteria criteria = yingerExample.createCriteria();
        //婴儿信息id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名xingming模糊匹配
        if (null != instance.getXingming() && !instance.getXingming().equals("")) {
            criteria.andXingmingLike("%" + instance.getXingming() + "%");
        }
        //性别xingbie模糊匹配
        if (null != instance.getXingbie() && !instance.getXingbie().equals("")) {
            criteria.andXingbieLike("%" + instance.getXingbie() + "%");
        }
        //年龄nianling模糊匹配
        if (null != instance.getNianling() && !instance.getNianling().equals("")) {
            criteria.andNianlingLike("%" + instance.getNianling() + "%");
        }
        //身高shengao模糊匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoLike("%" + instance.getShengao() + "%");
        }
        //体重tizhong模糊匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongLike("%" + instance.getTizhong() + "%");
        }
        //性格xingge模糊匹配
        if (null != instance.getXingge() && !instance.getXingge().equals("")) {
            criteria.andXinggeLike("%" + instance.getXingge() + "%");
        }
        //出生日期riqi模糊匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiLike("%" + instance.getRiqi() + "%");
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return yingerExample;
    }

    //字符类型完全相等查询条件构造器
    private YingerExample getYingerExampleByEqualTo(Yinger instance) {
        YingerExample yingerExample = new YingerExample();
        YingerExample.Criteria criteria = yingerExample.createCriteria();
        //婴儿信息id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名xingming完全匹配
        if (null != instance.getXingming() && !instance.getXingming().equals("")) {
            criteria.andXingmingEqualTo(instance.getXingming());
        }
        //性别xingbie完全匹配
        if (null != instance.getXingbie() && !instance.getXingbie().equals("")) {
            criteria.andXingbieEqualTo(instance.getXingbie());
        }
        //年龄nianling完全匹配
        if (null != instance.getNianling() && !instance.getNianling().equals("")) {
            criteria.andNianlingEqualTo(instance.getNianling());
        }
        //身高shengao完全匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoEqualTo(instance.getShengao());
        }
        //体重tizhong完全匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongEqualTo(instance.getTizhong());
        }
        //性格xingge完全匹配
        if (null != instance.getXingge() && !instance.getXingge().equals("")) {
            criteria.andXinggeEqualTo(instance.getXingge());
        }
        //出生日期riqi完全匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiEqualTo(instance.getRiqi());
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return yingerExample;
    }


    //根据条件(字符类型模糊匹配)查询婴儿信息表yinger
    @Override
    public List<Yinger> findByusersIds(Yinger instance, List<Integer> usersIds) {
        YingerExample yingerExample = getYingerLikeExampleByusersIds(instance , usersIds);
        yingerExample.setOrderByClause(" id desc");
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询婴儿信息表yinger
    @Override
    public List<Yinger> equalToFindByusersIds(Yinger instance, List<Integer> usersIds) {
        YingerExample yingerExample = getYingerEqualToExampleByusersIds(instance , usersIds);
        yingerExample.setOrderByClause(" id desc");
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询婴儿信息表yinger数据
    @Override
    public PageData<Yinger> findPageByusersIds(PageWrap<Yinger> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        YingerExample yingerExample = getYingerLikeExampleByusersIds(pageWrap.getModel() , usersIds);
        yingerExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询婴儿信息表yinger数据
    @Override
    public PageData<Yinger> equalToFindPageByusersIds(PageWrap<Yinger> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        YingerExample yingerExample = getYingerEqualToExampleByusersIds(pageWrap.getModel() , usersIds);
        yingerExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Yinger> list = yingerMapper.selectByExample(yingerExample);
        for (Yinger info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private YingerExample getYingerLikeExampleByusersIds(Yinger instance, List<Integer> usersIds) {
        YingerExample yingerExample = new YingerExample();
        YingerExample.Criteria criteria = yingerExample.createCriteria();
        //婴儿信息id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名xingming模糊匹配
        if (null != instance.getXingming() && !instance.getXingming().equals("")) {
            criteria.andXingmingLike("%" + instance.getXingming() + "%");
        }
        //性别xingbie模糊匹配
        if (null != instance.getXingbie() && !instance.getXingbie().equals("")) {
            criteria.andXingbieLike("%" + instance.getXingbie() + "%");
        }
        //年龄nianling模糊匹配
        if (null != instance.getNianling() && !instance.getNianling().equals("")) {
            criteria.andNianlingLike("%" + instance.getNianling() + "%");
        }
        //身高shengao模糊匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoLike("%" + instance.getShengao() + "%");
        }
        //体重tizhong模糊匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongLike("%" + instance.getTizhong() + "%");
        }
        //性格xingge模糊匹配
        if (null != instance.getXingge() && !instance.getXingge().equals("")) {
            criteria.andXinggeLike("%" + instance.getXingge() + "%");
        }
        //出生日期riqi模糊匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiLike("%" + instance.getRiqi() + "%");
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != usersIds && usersIds.size()>0)
        {
            criteria.andUsersidIn(usersIds);
        }
        return yingerExample;
    }

    //字符类型完全相等查询条件构造器
    private YingerExample getYingerEqualToExampleByusersIds(Yinger instance, List<Integer> usersIds) {
            YingerExample yingerExample = new YingerExample();
            YingerExample.Criteria criteria = yingerExample.createCriteria();
        //婴儿信息id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名xingming完全匹配
        if (null != instance.getXingming() && !instance.getXingming().equals("")) {
            criteria.andXingmingEqualTo(instance.getXingming());
        }
        //性别xingbie完全匹配
        if (null != instance.getXingbie() && !instance.getXingbie().equals("")) {
            criteria.andXingbieEqualTo(instance.getXingbie());
        }
        //年龄nianling完全匹配
        if (null != instance.getNianling() && !instance.getNianling().equals("")) {
            criteria.andNianlingEqualTo(instance.getNianling());
        }
        //身高shengao完全匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoEqualTo(instance.getShengao());
        }
        //体重tizhong完全匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongEqualTo(instance.getTizhong());
        }
        //性格xingge完全匹配
        if (null != instance.getXingge() && !instance.getXingge().equals("")) {
            criteria.andXinggeEqualTo(instance.getXingge());
        }
        //出生日期riqi完全匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiEqualTo(instance.getRiqi());
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != usersIds && usersIds.size()>0)
        {
            criteria.andUsersidIn(usersIds);
        }
        return yingerExample;
    }

}
