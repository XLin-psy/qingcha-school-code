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
 * @ClassName ChengzhangServiceImpl
 * @Description 成长记录模块业务实现层
 */
@Service
public class ChengzhangServiceImpl implements ChengzhangService {

    @Autowired
    private ChengzhangMapper chengzhangMapper;

    @Autowired
    private YingerMapper yingerMapper;
    @Autowired
    private UsersMapper usersMapper;


    //保存或更新成长记录表chengzhang
    @Override
    public Integer saveOrUpdate(Chengzhang instance) {
        if(null != instance.getId() && instance.getId() > 0) {
            chengzhangMapper.updateByPrimaryKeySelective(instance);
        }else {
            chengzhangMapper.insertSelective(instance);
        }
        return instance.getId();
    }

    //查询成长记录表chengzhang
    @Override
    public List<Chengzhang> findAll() {
        return findAll("id","desc");
    }

    @Override
    public List<Chengzhang> findAll(String sortProperty, String orderType) {
        ChengzhangExample chengzhangExample = new ChengzhangExample();
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        chengzhangExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)查询成长记录表chengzhang
    @Override
    public List<Chengzhang> find(Chengzhang instance) {
        return find(instance,"id","desc");
    }

    @Override
    public List<Chengzhang> find(Chengzhang instance, String sortProperty, String orderType) {
        ChengzhangExample chengzhangExample = getChengzhangExampleByLike(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        chengzhangExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询成长记录表chengzhang
    @Override
    public List<Chengzhang> findByEqualTo(Chengzhang instance) {
        return findByEqualTo(instance,"id","desc");
    }

    @Override
    public List<Chengzhang> findByEqualTo(Chengzhang instance, String sortProperty, String orderType) {
        ChengzhangExample chengzhangExample = getChengzhangExampleByEqualTo(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        chengzhangExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return list;
    }


    //根据条件(字符类型模糊匹配)查询成长记录表chengzhang最后一条数据
    @Override
    public Chengzhang findOne(Chengzhang instance) {
        List<Chengzhang> list = find(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据条件(字符类型完全匹配)查询成长记录表chengzhang最后一条数据
    @Override
    public Chengzhang findOneByEqualTo(Chengzhang instance) {
        List<Chengzhang> list = findByEqualTo(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据id列查询成长记录表chengzhang数据
    @Override
    public Chengzhang findById(Integer id) {
        Chengzhang info = chengzhangMapper.selectByPrimaryKey(id);
        setFatherInfo(info);
        return info;
    }

    //根据主键id列删除成长记录表chengzhang数据
    @Override
    public int deleteById(Integer id) {
        return chengzhangMapper.deleteByPrimaryKey(id);
    }


    //根据条件(字符类型模糊匹配)分页查询成长记录表chengzhang数据
    @Override
    public PageData<Chengzhang> findPage(PageWrap<Chengzhang> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ChengzhangExample chengzhangExample = getChengzhangExampleByLike(pageWrap.getModel());
        chengzhangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询成长记录表chengzhang数据
    @Override
    public PageData<Chengzhang> findPageByEqualTo(PageWrap<Chengzhang> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ChengzhangExample chengzhangExample = getChengzhangExampleByEqualTo(pageWrap.getModel());
        chengzhangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件统计成长记录表count
    @Override
    public Integer selectCount(Map<String, Object> params) {
        return chengzhangMapper.selectCount(params);
    }

    //根据条件求和成长记录表sum
    @Override
    public Integer selectSum(Map<String, Object> params) {
        return chengzhangMapper.selectSum(params);
    }

    //按字段分组统计成长记录表count
    @Override
    public List<Map<String, Object>> selectCountGroup(Map<String, Object> params) {
        return chengzhangMapper.selectCountGroup(params);
    }

    //按字段分组求和成长记录表sum
    @Override
    public List<Map<String, Object>> selectSumGroup(Map<String, Object> params) {
        return chengzhangMapper.selectSumGroup(params);
    }

    //按日期或时间统计成长记录表count
    @Override
    public List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params) {
        return chengzhangMapper.selectCountGroupByDate(params);
    }

    //按日期或时间求和成长记录表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params) {
        return chengzhangMapper.selectSumGroupByDate(params);
    }

    //关联父表按父表列统计成长记录表count
    @Override
    public List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params) {
        return chengzhangMapper.selectCountGroupByFatherId(params);
    }

    //关联父表按父表列求和成长记录表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params) {
        return chengzhangMapper.selectSumGroupByFatherId(params);
    }

    //父表信息
    private void setFatherInfo(Chengzhang info){
        if (null != info){
            Yinger yinger= yingerMapper.selectByPrimaryKey(info.getYingerid());
            info.setYinger(yinger);
            Users users= usersMapper.selectByPrimaryKey(info.getUsersid());
            info.setUsers(users);


        }
    }

    //字符类型模糊查询条件构造器
    private ChengzhangExample getChengzhangExampleByLike(Chengzhang instance) {
        ChengzhangExample chengzhangExample = new ChengzhangExample();
        ChengzhangExample.Criteria criteria = chengzhangExample.createCriteria();
        //成长记录id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名yingerid完全匹配
        if (null != instance.getYingerid()) {
            criteria.andYingeridEqualTo(instance.getYingerid());
        }
        //身高shengao模糊匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoLike("%" + instance.getShengao() + "%");
        }
        //体重tizhong模糊匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongLike("%" + instance.getTizhong() + "%");
        }
        //医疗记录neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //添加日期riqi模糊匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiLike("%" + instance.getRiqi() + "%");
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return chengzhangExample;
    }

    //字符类型完全相等查询条件构造器
    private ChengzhangExample getChengzhangExampleByEqualTo(Chengzhang instance) {
        ChengzhangExample chengzhangExample = new ChengzhangExample();
        ChengzhangExample.Criteria criteria = chengzhangExample.createCriteria();
        //成长记录id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名yingerid完全匹配
        if (null != instance.getYingerid()) {
            criteria.andYingeridEqualTo(instance.getYingerid());
        }
        //身高shengao完全匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoEqualTo(instance.getShengao());
        }
        //体重tizhong完全匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongEqualTo(instance.getTizhong());
        }
        //医疗记录neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //添加日期riqi完全匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiEqualTo(instance.getRiqi());
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return chengzhangExample;
    }


    //根据条件(字符类型模糊匹配)查询成长记录表chengzhang
    @Override
    public List<Chengzhang> findByyingerIds(Chengzhang instance, List<Integer> yingerIds) {
        ChengzhangExample chengzhangExample = getChengzhangLikeExampleByyingerIds(instance , yingerIds);
        chengzhangExample.setOrderByClause(" id desc");
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询成长记录表chengzhang
    @Override
    public List<Chengzhang> equalToFindByyingerIds(Chengzhang instance, List<Integer> yingerIds) {
        ChengzhangExample chengzhangExample = getChengzhangEqualToExampleByyingerIds(instance , yingerIds);
        chengzhangExample.setOrderByClause(" id desc");
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询成长记录表chengzhang数据
    @Override
    public PageData<Chengzhang> findPageByyingerIds(PageWrap<Chengzhang> pageWrap, List<Integer> yingerIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ChengzhangExample chengzhangExample = getChengzhangLikeExampleByyingerIds(pageWrap.getModel() , yingerIds);
        chengzhangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询成长记录表chengzhang数据
    @Override
    public PageData<Chengzhang> equalToFindPageByyingerIds(PageWrap<Chengzhang> pageWrap, List<Integer> yingerIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ChengzhangExample chengzhangExample = getChengzhangEqualToExampleByyingerIds(pageWrap.getModel() , yingerIds);
        chengzhangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private ChengzhangExample getChengzhangLikeExampleByyingerIds(Chengzhang instance, List<Integer> yingerIds) {
        ChengzhangExample chengzhangExample = new ChengzhangExample();
        ChengzhangExample.Criteria criteria = chengzhangExample.createCriteria();
        //成长记录id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名yingerid完全匹配
        if (null != instance.getYingerid()) {
            criteria.andYingeridEqualTo(instance.getYingerid());
        }
        //身高shengao模糊匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoLike("%" + instance.getShengao() + "%");
        }
        //体重tizhong模糊匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongLike("%" + instance.getTizhong() + "%");
        }
        //医疗记录neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //添加日期riqi模糊匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiLike("%" + instance.getRiqi() + "%");
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != yingerIds && yingerIds.size()>0)
        {
            criteria.andYingeridIn(yingerIds);
        }
        return chengzhangExample;
    }

    //字符类型完全相等查询条件构造器
    private ChengzhangExample getChengzhangEqualToExampleByyingerIds(Chengzhang instance, List<Integer> yingerIds) {
            ChengzhangExample chengzhangExample = new ChengzhangExample();
            ChengzhangExample.Criteria criteria = chengzhangExample.createCriteria();
        //成长记录id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名yingerid完全匹配
        if (null != instance.getYingerid()) {
            criteria.andYingeridEqualTo(instance.getYingerid());
        }
        //身高shengao完全匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoEqualTo(instance.getShengao());
        }
        //体重tizhong完全匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongEqualTo(instance.getTizhong());
        }
        //医疗记录neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //添加日期riqi完全匹配
        if (null != instance.getRiqi() && !instance.getRiqi().equals("")) {
            criteria.andRiqiEqualTo(instance.getRiqi());
        }
        //家长usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != yingerIds && yingerIds.size()>0)
        {
            criteria.andYingeridIn(yingerIds);
        }
        return chengzhangExample;
    }

    //根据条件(字符类型模糊匹配)查询成长记录表chengzhang
    @Override
    public List<Chengzhang> findByusersIds(Chengzhang instance, List<Integer> usersIds) {
        ChengzhangExample chengzhangExample = getChengzhangLikeExampleByusersIds(instance , usersIds);
        chengzhangExample.setOrderByClause(" id desc");
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询成长记录表chengzhang
    @Override
    public List<Chengzhang> equalToFindByusersIds(Chengzhang instance, List<Integer> usersIds) {
        ChengzhangExample chengzhangExample = getChengzhangEqualToExampleByusersIds(instance , usersIds);
        chengzhangExample.setOrderByClause(" id desc");
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询成长记录表chengzhang数据
    @Override
    public PageData<Chengzhang> findPageByusersIds(PageWrap<Chengzhang> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ChengzhangExample chengzhangExample = getChengzhangLikeExampleByusersIds(pageWrap.getModel() , usersIds);
        chengzhangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询成长记录表chengzhang数据
    @Override
    public PageData<Chengzhang> equalToFindPageByusersIds(PageWrap<Chengzhang> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ChengzhangExample chengzhangExample = getChengzhangEqualToExampleByusersIds(pageWrap.getModel() , usersIds);
        chengzhangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Chengzhang> list = chengzhangMapper.selectByExample(chengzhangExample);
        for (Chengzhang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private ChengzhangExample getChengzhangLikeExampleByusersIds(Chengzhang instance, List<Integer> usersIds) {
        ChengzhangExample chengzhangExample = new ChengzhangExample();
        ChengzhangExample.Criteria criteria = chengzhangExample.createCriteria();
        //成长记录id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名yingerid完全匹配
        if (null != instance.getYingerid()) {
            criteria.andYingeridEqualTo(instance.getYingerid());
        }
        //身高shengao模糊匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoLike("%" + instance.getShengao() + "%");
        }
        //体重tizhong模糊匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongLike("%" + instance.getTizhong() + "%");
        }
        //医疗记录neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //添加日期riqi模糊匹配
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
        return chengzhangExample;
    }

    //字符类型完全相等查询条件构造器
    private ChengzhangExample getChengzhangEqualToExampleByusersIds(Chengzhang instance, List<Integer> usersIds) {
            ChengzhangExample chengzhangExample = new ChengzhangExample();
            ChengzhangExample.Criteria criteria = chengzhangExample.createCriteria();
        //成长记录id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //姓名yingerid完全匹配
        if (null != instance.getYingerid()) {
            criteria.andYingeridEqualTo(instance.getYingerid());
        }
        //身高shengao完全匹配
        if (null != instance.getShengao() && !instance.getShengao().equals("")) {
            criteria.andShengaoEqualTo(instance.getShengao());
        }
        //体重tizhong完全匹配
        if (null != instance.getTizhong() && !instance.getTizhong().equals("")) {
            criteria.andTizhongEqualTo(instance.getTizhong());
        }
        //医疗记录neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //添加日期riqi完全匹配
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
        return chengzhangExample;
    }

}
