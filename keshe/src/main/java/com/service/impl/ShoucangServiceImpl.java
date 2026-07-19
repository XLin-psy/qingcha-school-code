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
 * @ClassName ShoucangServiceImpl
 * @Description 收藏模块业务实现层
 */
@Service
public class ShoucangServiceImpl implements ShoucangService {

    @Autowired
    private ShoucangMapper shoucangMapper;

    @Autowired
    private ShipinMapper shipinMapper;
    @Autowired
    private UsersMapper usersMapper;


    //保存或更新收藏表shoucang
    @Override
    public Integer saveOrUpdate(Shoucang instance) {
        if(null != instance.getId() && instance.getId() > 0) {
            shoucangMapper.updateByPrimaryKeySelective(instance);
        }else {
            shoucangMapper.insertSelective(instance);
        }
        return instance.getId();
    }

    //查询收藏表shoucang
    @Override
    public List<Shoucang> findAll() {
        return findAll("id","desc");
    }

    @Override
    public List<Shoucang> findAll(String sortProperty, String orderType) {
        ShoucangExample shoucangExample = new ShoucangExample();
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        shoucangExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)查询收藏表shoucang
    @Override
    public List<Shoucang> find(Shoucang instance) {
        return find(instance,"id","desc");
    }

    @Override
    public List<Shoucang> find(Shoucang instance, String sortProperty, String orderType) {
        ShoucangExample shoucangExample = getShoucangExampleByLike(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        shoucangExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询收藏表shoucang
    @Override
    public List<Shoucang> findByEqualTo(Shoucang instance) {
        return findByEqualTo(instance,"id","desc");
    }

    @Override
    public List<Shoucang> findByEqualTo(Shoucang instance, String sortProperty, String orderType) {
        ShoucangExample shoucangExample = getShoucangExampleByEqualTo(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        shoucangExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return list;
    }


    //根据条件(字符类型模糊匹配)查询收藏表shoucang最后一条数据
    @Override
    public Shoucang findOne(Shoucang instance) {
        List<Shoucang> list = find(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据条件(字符类型完全匹配)查询收藏表shoucang最后一条数据
    @Override
    public Shoucang findOneByEqualTo(Shoucang instance) {
        List<Shoucang> list = findByEqualTo(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据id列查询收藏表shoucang数据
    @Override
    public Shoucang findById(Integer id) {
        Shoucang info = shoucangMapper.selectByPrimaryKey(id);
        setFatherInfo(info);
        return info;
    }

    //根据主键id列删除收藏表shoucang数据
    @Override
    public int deleteById(Integer id) {
        return shoucangMapper.deleteByPrimaryKey(id);
    }


    //根据条件(字符类型模糊匹配)分页查询收藏表shoucang数据
    @Override
    public PageData<Shoucang> findPage(PageWrap<Shoucang> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShoucangExample shoucangExample = getShoucangExampleByLike(pageWrap.getModel());
        shoucangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询收藏表shoucang数据
    @Override
    public PageData<Shoucang> findPageByEqualTo(PageWrap<Shoucang> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShoucangExample shoucangExample = getShoucangExampleByEqualTo(pageWrap.getModel());
        shoucangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件统计收藏表count
    @Override
    public Integer selectCount(Map<String, Object> params) {
        return shoucangMapper.selectCount(params);
    }

    //根据条件求和收藏表sum
    @Override
    public Integer selectSum(Map<String, Object> params) {
        return shoucangMapper.selectSum(params);
    }

    //按字段分组统计收藏表count
    @Override
    public List<Map<String, Object>> selectCountGroup(Map<String, Object> params) {
        return shoucangMapper.selectCountGroup(params);
    }

    //按字段分组求和收藏表sum
    @Override
    public List<Map<String, Object>> selectSumGroup(Map<String, Object> params) {
        return shoucangMapper.selectSumGroup(params);
    }

    //按日期或时间统计收藏表count
    @Override
    public List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params) {
        return shoucangMapper.selectCountGroupByDate(params);
    }

    //按日期或时间求和收藏表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params) {
        return shoucangMapper.selectSumGroupByDate(params);
    }

    //关联父表按父表列统计收藏表count
    @Override
    public List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params) {
        return shoucangMapper.selectCountGroupByFatherId(params);
    }

    //关联父表按父表列求和收藏表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params) {
        return shoucangMapper.selectSumGroupByFatherId(params);
    }

    //父表信息
    private void setFatherInfo(Shoucang info){
        if (null != info){
            Shipin shipin= shipinMapper.selectByPrimaryKey(info.getShipinid());
            info.setShipin(shipin);
            Users users= usersMapper.selectByPrimaryKey(info.getUsersid());
            info.setUsers(users);


        }
    }

    //字符类型模糊查询条件构造器
    private ShoucangExample getShoucangExampleByLike(Shoucang instance) {
        ShoucangExample shoucangExample = new ShoucangExample();
        ShoucangExample.Criteria criteria = shoucangExample.createCriteria();
        //收藏id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return shoucangExample;
    }

    //字符类型完全相等查询条件构造器
    private ShoucangExample getShoucangExampleByEqualTo(Shoucang instance) {
        ShoucangExample shoucangExample = new ShoucangExample();
        ShoucangExample.Criteria criteria = shoucangExample.createCriteria();
        //收藏id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return shoucangExample;
    }


    //根据条件(字符类型模糊匹配)查询收藏表shoucang
    @Override
    public List<Shoucang> findByshipinIds(Shoucang instance, List<Integer> shipinIds) {
        ShoucangExample shoucangExample = getShoucangLikeExampleByshipinIds(instance , shipinIds);
        shoucangExample.setOrderByClause(" id desc");
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询收藏表shoucang
    @Override
    public List<Shoucang> equalToFindByshipinIds(Shoucang instance, List<Integer> shipinIds) {
        ShoucangExample shoucangExample = getShoucangEqualToExampleByshipinIds(instance , shipinIds);
        shoucangExample.setOrderByClause(" id desc");
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询收藏表shoucang数据
    @Override
    public PageData<Shoucang> findPageByshipinIds(PageWrap<Shoucang> pageWrap, List<Integer> shipinIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShoucangExample shoucangExample = getShoucangLikeExampleByshipinIds(pageWrap.getModel() , shipinIds);
        shoucangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询收藏表shoucang数据
    @Override
    public PageData<Shoucang> equalToFindPageByshipinIds(PageWrap<Shoucang> pageWrap, List<Integer> shipinIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShoucangExample shoucangExample = getShoucangEqualToExampleByshipinIds(pageWrap.getModel() , shipinIds);
        shoucangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private ShoucangExample getShoucangLikeExampleByshipinIds(Shoucang instance, List<Integer> shipinIds) {
        ShoucangExample shoucangExample = new ShoucangExample();
        ShoucangExample.Criteria criteria = shoucangExample.createCriteria();
        //收藏id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != shipinIds && shipinIds.size()>0)
        {
            criteria.andShipinidIn(shipinIds);
        }
        return shoucangExample;
    }

    //字符类型完全相等查询条件构造器
    private ShoucangExample getShoucangEqualToExampleByshipinIds(Shoucang instance, List<Integer> shipinIds) {
            ShoucangExample shoucangExample = new ShoucangExample();
            ShoucangExample.Criteria criteria = shoucangExample.createCriteria();
        //收藏id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != shipinIds && shipinIds.size()>0)
        {
            criteria.andShipinidIn(shipinIds);
        }
        return shoucangExample;
    }

    //根据条件(字符类型模糊匹配)查询收藏表shoucang
    @Override
    public List<Shoucang> findByusersIds(Shoucang instance, List<Integer> usersIds) {
        ShoucangExample shoucangExample = getShoucangLikeExampleByusersIds(instance , usersIds);
        shoucangExample.setOrderByClause(" id desc");
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询收藏表shoucang
    @Override
    public List<Shoucang> equalToFindByusersIds(Shoucang instance, List<Integer> usersIds) {
        ShoucangExample shoucangExample = getShoucangEqualToExampleByusersIds(instance , usersIds);
        shoucangExample.setOrderByClause(" id desc");
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询收藏表shoucang数据
    @Override
    public PageData<Shoucang> findPageByusersIds(PageWrap<Shoucang> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShoucangExample shoucangExample = getShoucangLikeExampleByusersIds(pageWrap.getModel() , usersIds);
        shoucangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询收藏表shoucang数据
    @Override
    public PageData<Shoucang> equalToFindPageByusersIds(PageWrap<Shoucang> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShoucangExample shoucangExample = getShoucangEqualToExampleByusersIds(pageWrap.getModel() , usersIds);
        shoucangExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shoucang> list = shoucangMapper.selectByExample(shoucangExample);
        for (Shoucang info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private ShoucangExample getShoucangLikeExampleByusersIds(Shoucang instance, List<Integer> usersIds) {
        ShoucangExample shoucangExample = new ShoucangExample();
        ShoucangExample.Criteria criteria = shoucangExample.createCriteria();
        //收藏id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != usersIds && usersIds.size()>0)
        {
            criteria.andUsersidIn(usersIds);
        }
        return shoucangExample;
    }

    //字符类型完全相等查询条件构造器
    private ShoucangExample getShoucangEqualToExampleByusersIds(Shoucang instance, List<Integer> usersIds) {
            ShoucangExample shoucangExample = new ShoucangExample();
            ShoucangExample.Criteria criteria = shoucangExample.createCriteria();
        //收藏id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //视频名称shipinid完全匹配
        if (null != instance.getShipinid()) {
            criteria.andShipinidEqualTo(instance.getShipinid());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        if(null != usersIds && usersIds.size()>0)
        {
            criteria.andUsersidIn(usersIds);
        }
        return shoucangExample;
    }

}
