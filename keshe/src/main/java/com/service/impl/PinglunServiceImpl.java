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
 * @ClassName PinglunServiceImpl
 * @Description 评论模块业务实现层
 */
@Service
public class PinglunServiceImpl implements PinglunService {

    @Autowired
    private PinglunMapper pinglunMapper;

    @Autowired
    private ShipinMapper shipinMapper;
    @Autowired
    private UsersMapper usersMapper;


    //保存或更新评论表pinglun
    @Override
    public Integer saveOrUpdate(Pinglun instance) {
        if(null != instance.getId() && instance.getId() > 0) {
            pinglunMapper.updateByPrimaryKeySelective(instance);
        }else {
            pinglunMapper.insertSelective(instance);
        }
        return instance.getId();
    }

    //查询评论表pinglun
    @Override
    public List<Pinglun> findAll() {
        return findAll("id","desc");
    }

    @Override
    public List<Pinglun> findAll(String sortProperty, String orderType) {
        PinglunExample pinglunExample = new PinglunExample();
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        pinglunExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)查询评论表pinglun
    @Override
    public List<Pinglun> find(Pinglun instance) {
        return find(instance,"id","desc");
    }

    @Override
    public List<Pinglun> find(Pinglun instance, String sortProperty, String orderType) {
        PinglunExample pinglunExample = getPinglunExampleByLike(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        pinglunExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询评论表pinglun
    @Override
    public List<Pinglun> findByEqualTo(Pinglun instance) {
        return findByEqualTo(instance,"id","desc");
    }

    @Override
    public List<Pinglun> findByEqualTo(Pinglun instance, String sortProperty, String orderType) {
        PinglunExample pinglunExample = getPinglunExampleByEqualTo(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        pinglunExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return list;
    }


    //根据条件(字符类型模糊匹配)查询评论表pinglun最后一条数据
    @Override
    public Pinglun findOne(Pinglun instance) {
        List<Pinglun> list = find(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据条件(字符类型完全匹配)查询评论表pinglun最后一条数据
    @Override
    public Pinglun findOneByEqualTo(Pinglun instance) {
        List<Pinglun> list = findByEqualTo(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据id列查询评论表pinglun数据
    @Override
    public Pinglun findById(Integer id) {
        Pinglun info = pinglunMapper.selectByPrimaryKey(id);
        setFatherInfo(info);
        return info;
    }

    //根据主键id列删除评论表pinglun数据
    @Override
    public int deleteById(Integer id) {
        return pinglunMapper.deleteByPrimaryKey(id);
    }


    //根据条件(字符类型模糊匹配)分页查询评论表pinglun数据
    @Override
    public PageData<Pinglun> findPage(PageWrap<Pinglun> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        PinglunExample pinglunExample = getPinglunExampleByLike(pageWrap.getModel());
        pinglunExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询评论表pinglun数据
    @Override
    public PageData<Pinglun> findPageByEqualTo(PageWrap<Pinglun> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        PinglunExample pinglunExample = getPinglunExampleByEqualTo(pageWrap.getModel());
        pinglunExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件统计评论表count
    @Override
    public Integer selectCount(Map<String, Object> params) {
        return pinglunMapper.selectCount(params);
    }

    //根据条件求和评论表sum
    @Override
    public Integer selectSum(Map<String, Object> params) {
        return pinglunMapper.selectSum(params);
    }

    //按字段分组统计评论表count
    @Override
    public List<Map<String, Object>> selectCountGroup(Map<String, Object> params) {
        return pinglunMapper.selectCountGroup(params);
    }

    //按字段分组求和评论表sum
    @Override
    public List<Map<String, Object>> selectSumGroup(Map<String, Object> params) {
        return pinglunMapper.selectSumGroup(params);
    }

    //按日期或时间统计评论表count
    @Override
    public List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params) {
        return pinglunMapper.selectCountGroupByDate(params);
    }

    //按日期或时间求和评论表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params) {
        return pinglunMapper.selectSumGroupByDate(params);
    }

    //关联父表按父表列统计评论表count
    @Override
    public List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params) {
        return pinglunMapper.selectCountGroupByFatherId(params);
    }

    //关联父表按父表列求和评论表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params) {
        return pinglunMapper.selectSumGroupByFatherId(params);
    }

    //父表信息
    private void setFatherInfo(Pinglun info){
        if (null != info){
            Shipin shipin= shipinMapper.selectByPrimaryKey(info.getShipinid());
            info.setShipin(shipin);
            Users users= usersMapper.selectByPrimaryKey(info.getUsersid());
            info.setUsers(users);


        }
    }

    //字符类型模糊查询条件构造器
    private PinglunExample getPinglunExampleByLike(Pinglun instance) {
        PinglunExample pinglunExample = new PinglunExample();
        PinglunExample.Criteria criteria = pinglunExample.createCriteria();
        //评论id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //内容neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return pinglunExample;
    }

    //字符类型完全相等查询条件构造器
    private PinglunExample getPinglunExampleByEqualTo(Pinglun instance) {
        PinglunExample pinglunExample = new PinglunExample();
        PinglunExample.Criteria criteria = pinglunExample.createCriteria();
        //评论id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //内容neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return pinglunExample;
    }


    //根据条件(字符类型模糊匹配)查询评论表pinglun
    @Override
    public List<Pinglun> findByshipinIds(Pinglun instance, List<Integer> shipinIds) {
        PinglunExample pinglunExample = getPinglunLikeExampleByshipinIds(instance , shipinIds);
        pinglunExample.setOrderByClause(" id desc");
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询评论表pinglun
    @Override
    public List<Pinglun> equalToFindByshipinIds(Pinglun instance, List<Integer> shipinIds) {
        PinglunExample pinglunExample = getPinglunEqualToExampleByshipinIds(instance , shipinIds);
        pinglunExample.setOrderByClause(" id desc");
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询评论表pinglun数据
    @Override
    public PageData<Pinglun> findPageByshipinIds(PageWrap<Pinglun> pageWrap, List<Integer> shipinIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        PinglunExample pinglunExample = getPinglunLikeExampleByshipinIds(pageWrap.getModel() , shipinIds);
        pinglunExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询评论表pinglun数据
    @Override
    public PageData<Pinglun> equalToFindPageByshipinIds(PageWrap<Pinglun> pageWrap, List<Integer> shipinIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        PinglunExample pinglunExample = getPinglunEqualToExampleByshipinIds(pageWrap.getModel() , shipinIds);
        pinglunExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private PinglunExample getPinglunLikeExampleByshipinIds(Pinglun instance, List<Integer> shipinIds) {
        PinglunExample pinglunExample = new PinglunExample();
        PinglunExample.Criteria criteria = pinglunExample.createCriteria();
        //评论id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //内容neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != shipinIds && shipinIds.size()>0)
        {
            criteria.andShipinidIn(shipinIds);
        }
        return pinglunExample;
    }

    //字符类型完全相等查询条件构造器
    private PinglunExample getPinglunEqualToExampleByshipinIds(Pinglun instance, List<Integer> shipinIds) {
            PinglunExample pinglunExample = new PinglunExample();
            PinglunExample.Criteria criteria = pinglunExample.createCriteria();
        //评论id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //内容neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != shipinIds && shipinIds.size()>0)
        {
            criteria.andShipinidIn(shipinIds);
        }
        return pinglunExample;
    }

    //根据条件(字符类型模糊匹配)查询评论表pinglun
    @Override
    public List<Pinglun> findByusersIds(Pinglun instance, List<Integer> usersIds) {
        PinglunExample pinglunExample = getPinglunLikeExampleByusersIds(instance , usersIds);
        pinglunExample.setOrderByClause(" id desc");
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询评论表pinglun
    @Override
    public List<Pinglun> equalToFindByusersIds(Pinglun instance, List<Integer> usersIds) {
        PinglunExample pinglunExample = getPinglunEqualToExampleByusersIds(instance , usersIds);
        pinglunExample.setOrderByClause(" id desc");
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询评论表pinglun数据
    @Override
    public PageData<Pinglun> findPageByusersIds(PageWrap<Pinglun> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        PinglunExample pinglunExample = getPinglunLikeExampleByusersIds(pageWrap.getModel() , usersIds);
        pinglunExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询评论表pinglun数据
    @Override
    public PageData<Pinglun> equalToFindPageByusersIds(PageWrap<Pinglun> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        PinglunExample pinglunExample = getPinglunEqualToExampleByusersIds(pageWrap.getModel() , usersIds);
        pinglunExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Pinglun> list = pinglunMapper.selectByExample(pinglunExample);
        for (Pinglun info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private PinglunExample getPinglunLikeExampleByusersIds(Pinglun instance, List<Integer> usersIds) {
        PinglunExample pinglunExample = new PinglunExample();
        PinglunExample.Criteria criteria = pinglunExample.createCriteria();
        //评论id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //内容neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //时间shijian模糊匹配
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
        return pinglunExample;
    }

    //字符类型完全相等查询条件构造器
    private PinglunExample getPinglunEqualToExampleByusersIds(Pinglun instance, List<Integer> usersIds) {
            PinglunExample pinglunExample = new PinglunExample();
            PinglunExample.Criteria criteria = pinglunExample.createCriteria();
        //评论id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //内容neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //时间shijian完全匹配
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
        return pinglunExample;
    }

}
