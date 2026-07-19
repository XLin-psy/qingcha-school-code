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
 * @ClassName GexingServiceImpl
 * @Description 成长计划模块业务实现层
 */
@Service
public class GexingServiceImpl implements GexingService {

    @Autowired
    private GexingMapper gexingMapper;

    @Autowired
    private UsersMapper usersMapper;


    //保存或更新成长计划表gexing
    @Override
    public Integer saveOrUpdate(Gexing instance) {
        if(null != instance.getId() && instance.getId() > 0) {
            gexingMapper.updateByPrimaryKeySelective(instance);
        }else {
            gexingMapper.insertSelective(instance);
        }
        return instance.getId();
    }

    //查询成长计划表gexing
    @Override
    public List<Gexing> findAll() {
        return findAll("id","desc");
    }

    @Override
    public List<Gexing> findAll(String sortProperty, String orderType) {
        GexingExample gexingExample = new GexingExample();
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        gexingExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)查询成长计划表gexing
    @Override
    public List<Gexing> find(Gexing instance) {
        return find(instance,"id","desc");
    }

    @Override
    public List<Gexing> find(Gexing instance, String sortProperty, String orderType) {
        GexingExample gexingExample = getGexingExampleByLike(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        gexingExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询成长计划表gexing
    @Override
    public List<Gexing> findByEqualTo(Gexing instance) {
        return findByEqualTo(instance,"id","desc");
    }

    @Override
    public List<Gexing> findByEqualTo(Gexing instance, String sortProperty, String orderType) {
        GexingExample gexingExample = getGexingExampleByEqualTo(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        gexingExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return list;
    }


    //根据条件(字符类型模糊匹配)查询成长计划表gexing最后一条数据
    @Override
    public Gexing findOne(Gexing instance) {
        List<Gexing> list = find(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据条件(字符类型完全匹配)查询成长计划表gexing最后一条数据
    @Override
    public Gexing findOneByEqualTo(Gexing instance) {
        List<Gexing> list = findByEqualTo(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据id列查询成长计划表gexing数据
    @Override
    public Gexing findById(Integer id) {
        Gexing info = gexingMapper.selectByPrimaryKey(id);
        setFatherInfo(info);
        return info;
    }

    //根据主键id列删除成长计划表gexing数据
    @Override
    public int deleteById(Integer id) {
        return gexingMapper.deleteByPrimaryKey(id);
    }


    //根据条件(字符类型模糊匹配)分页查询成长计划表gexing数据
    @Override
    public PageData<Gexing> findPage(PageWrap<Gexing> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        GexingExample gexingExample = getGexingExampleByLike(pageWrap.getModel());
        gexingExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询成长计划表gexing数据
    @Override
    public PageData<Gexing> findPageByEqualTo(PageWrap<Gexing> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        GexingExample gexingExample = getGexingExampleByEqualTo(pageWrap.getModel());
        gexingExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件统计成长计划表count
    @Override
    public Integer selectCount(Map<String, Object> params) {
        return gexingMapper.selectCount(params);
    }

    //根据条件求和成长计划表sum
    @Override
    public Integer selectSum(Map<String, Object> params) {
        return gexingMapper.selectSum(params);
    }

    //按字段分组统计成长计划表count
    @Override
    public List<Map<String, Object>> selectCountGroup(Map<String, Object> params) {
        return gexingMapper.selectCountGroup(params);
    }

    //按字段分组求和成长计划表sum
    @Override
    public List<Map<String, Object>> selectSumGroup(Map<String, Object> params) {
        return gexingMapper.selectSumGroup(params);
    }

    //按日期或时间统计成长计划表count
    @Override
    public List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params) {
        return gexingMapper.selectCountGroupByDate(params);
    }

    //按日期或时间求和成长计划表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params) {
        return gexingMapper.selectSumGroupByDate(params);
    }

    //关联父表按父表列统计成长计划表count
    @Override
    public List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params) {
        return gexingMapper.selectCountGroupByFatherId(params);
    }

    //关联父表按父表列求和成长计划表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params) {
        return gexingMapper.selectSumGroupByFatherId(params);
    }

    //父表信息
    private void setFatherInfo(Gexing info){
        if (null != info){
            Users users= usersMapper.selectByPrimaryKey(info.getUsersid());
            info.setUsers(users);


        }
    }

    //字符类型模糊查询条件构造器
    private GexingExample getGexingExampleByLike(Gexing instance) {
        GexingExample gexingExample = new GexingExample();
        GexingExample.Criteria criteria = gexingExample.createCriteria();
        //成长计划id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //介绍neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //附件fujian模糊匹配
        if (null != instance.getFujian() && !instance.getFujian().equals("")) {
            criteria.andFujianLike("%" + instance.getFujian() + "%");
        }
        //发表时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return gexingExample;
    }

    //字符类型完全相等查询条件构造器
    private GexingExample getGexingExampleByEqualTo(Gexing instance) {
        GexingExample gexingExample = new GexingExample();
        GexingExample.Criteria criteria = gexingExample.createCriteria();
        //成长计划id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //介绍neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //附件fujian完全匹配
        if (null != instance.getFujian() && !instance.getFujian().equals("")) {
            criteria.andFujianEqualTo(instance.getFujian());
        }
        //发表时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return gexingExample;
    }


    //根据条件(字符类型模糊匹配)查询成长计划表gexing
    @Override
    public List<Gexing> findByusersIds(Gexing instance, List<Integer> usersIds) {
        GexingExample gexingExample = getGexingLikeExampleByusersIds(instance , usersIds);
        gexingExample.setOrderByClause(" id desc");
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询成长计划表gexing
    @Override
    public List<Gexing> equalToFindByusersIds(Gexing instance, List<Integer> usersIds) {
        GexingExample gexingExample = getGexingEqualToExampleByusersIds(instance , usersIds);
        gexingExample.setOrderByClause(" id desc");
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询成长计划表gexing数据
    @Override
    public PageData<Gexing> findPageByusersIds(PageWrap<Gexing> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        GexingExample gexingExample = getGexingLikeExampleByusersIds(pageWrap.getModel() , usersIds);
        gexingExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询成长计划表gexing数据
    @Override
    public PageData<Gexing> equalToFindPageByusersIds(PageWrap<Gexing> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        GexingExample gexingExample = getGexingEqualToExampleByusersIds(pageWrap.getModel() , usersIds);
        gexingExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Gexing> list = gexingMapper.selectByExample(gexingExample);
        for (Gexing info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private GexingExample getGexingLikeExampleByusersIds(Gexing instance, List<Integer> usersIds) {
        GexingExample gexingExample = new GexingExample();
        GexingExample.Criteria criteria = gexingExample.createCriteria();
        //成长计划id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //介绍neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //附件fujian模糊匹配
        if (null != instance.getFujian() && !instance.getFujian().equals("")) {
            criteria.andFujianLike("%" + instance.getFujian() + "%");
        }
        //发表时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != usersIds && usersIds.size()>0)
        {
            criteria.andUsersidIn(usersIds);
        }
        return gexingExample;
    }

    //字符类型完全相等查询条件构造器
    private GexingExample getGexingEqualToExampleByusersIds(Gexing instance, List<Integer> usersIds) {
            GexingExample gexingExample = new GexingExample();
            GexingExample.Criteria criteria = gexingExample.createCriteria();
        //成长计划id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //介绍neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //附件fujian完全匹配
        if (null != instance.getFujian() && !instance.getFujian().equals("")) {
            criteria.andFujianEqualTo(instance.getFujian());
        }
        //发表时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != usersIds && usersIds.size()>0)
        {
            criteria.andUsersidIn(usersIds);
        }
        return gexingExample;
    }

}
