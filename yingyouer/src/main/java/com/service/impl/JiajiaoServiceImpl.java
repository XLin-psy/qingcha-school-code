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
 * @ClassName JiajiaoServiceImpl
 * @Description 招聘家教模块业务实现层
 */
@Service
public class JiajiaoServiceImpl implements JiajiaoService {

    @Autowired
    private JiajiaoMapper jiajiaoMapper;

    @Autowired
    private UsersMapper usersMapper;


    //保存或更新招聘家教表jiajiao
    @Override
    public Integer saveOrUpdate(Jiajiao instance) {
        if(null != instance.getId() && instance.getId() > 0) {
            jiajiaoMapper.updateByPrimaryKeySelective(instance);
        }else {
            jiajiaoMapper.insertSelective(instance);
        }
        return instance.getId();
    }

    //查询招聘家教表jiajiao
    @Override
    public List<Jiajiao> findAll() {
        return findAll("id","desc");
    }

    @Override
    public List<Jiajiao> findAll(String sortProperty, String orderType) {
        JiajiaoExample jiajiaoExample = new JiajiaoExample();
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        jiajiaoExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)查询招聘家教表jiajiao
    @Override
    public List<Jiajiao> find(Jiajiao instance) {
        return find(instance,"id","desc");
    }

    @Override
    public List<Jiajiao> find(Jiajiao instance, String sortProperty, String orderType) {
        JiajiaoExample jiajiaoExample = getJiajiaoExampleByLike(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        jiajiaoExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询招聘家教表jiajiao
    @Override
    public List<Jiajiao> findByEqualTo(Jiajiao instance) {
        return findByEqualTo(instance,"id","desc");
    }

    @Override
    public List<Jiajiao> findByEqualTo(Jiajiao instance, String sortProperty, String orderType) {
        JiajiaoExample jiajiaoExample = getJiajiaoExampleByEqualTo(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        jiajiaoExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return list;
    }


    //根据条件(字符类型模糊匹配)查询招聘家教表jiajiao最后一条数据
    @Override
    public Jiajiao findOne(Jiajiao instance) {
        List<Jiajiao> list = find(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据条件(字符类型完全匹配)查询招聘家教表jiajiao最后一条数据
    @Override
    public Jiajiao findOneByEqualTo(Jiajiao instance) {
        List<Jiajiao> list = findByEqualTo(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据id列查询招聘家教表jiajiao数据
    @Override
    public Jiajiao findById(Integer id) {
        Jiajiao info = jiajiaoMapper.selectByPrimaryKey(id);
        setFatherInfo(info);
        return info;
    }

    //根据主键id列删除招聘家教表jiajiao数据
    @Override
    public int deleteById(Integer id) {
        return jiajiaoMapper.deleteByPrimaryKey(id);
    }


    //根据条件(字符类型模糊匹配)分页查询招聘家教表jiajiao数据
    @Override
    public PageData<Jiajiao> findPage(PageWrap<Jiajiao> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        JiajiaoExample jiajiaoExample = getJiajiaoExampleByLike(pageWrap.getModel());
        jiajiaoExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询招聘家教表jiajiao数据
    @Override
    public PageData<Jiajiao> findPageByEqualTo(PageWrap<Jiajiao> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        JiajiaoExample jiajiaoExample = getJiajiaoExampleByEqualTo(pageWrap.getModel());
        jiajiaoExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件统计招聘家教表count
    @Override
    public Integer selectCount(Map<String, Object> params) {
        return jiajiaoMapper.selectCount(params);
    }

    //根据条件求和招聘家教表sum
    @Override
    public Integer selectSum(Map<String, Object> params) {
        return jiajiaoMapper.selectSum(params);
    }

    //按字段分组统计招聘家教表count
    @Override
    public List<Map<String, Object>> selectCountGroup(Map<String, Object> params) {
        return jiajiaoMapper.selectCountGroup(params);
    }

    //按字段分组求和招聘家教表sum
    @Override
    public List<Map<String, Object>> selectSumGroup(Map<String, Object> params) {
        return jiajiaoMapper.selectSumGroup(params);
    }

    //按日期或时间统计招聘家教表count
    @Override
    public List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params) {
        return jiajiaoMapper.selectCountGroupByDate(params);
    }

    //按日期或时间求和招聘家教表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params) {
        return jiajiaoMapper.selectSumGroupByDate(params);
    }

    //关联父表按父表列统计招聘家教表count
    @Override
    public List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params) {
        return jiajiaoMapper.selectCountGroupByFatherId(params);
    }

    //关联父表按父表列求和招聘家教表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params) {
        return jiajiaoMapper.selectSumGroupByFatherId(params);
    }

    //父表信息
    private void setFatherInfo(Jiajiao info){
        if (null != info){
            Users users= usersMapper.selectByPrimaryKey(info.getUsersid());
            info.setUsers(users);


        }
    }

    //字符类型模糊查询条件构造器
    private JiajiaoExample getJiajiaoExampleByLike(Jiajiao instance) {
        JiajiaoExample jiajiaoExample = new JiajiaoExample();
        JiajiaoExample.Criteria criteria = jiajiaoExample.createCriteria();
        //招聘家教id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //图片tupian模糊匹配
        if (null != instance.getTupian() && !instance.getTupian().equals("")) {
            criteria.andTupianLike("%" + instance.getTupian() + "%");
        }
        //内容neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //电话dianhua模糊匹配
        if (null != instance.getDianhua() && !instance.getDianhua().equals("")) {
            criteria.andDianhuaLike("%" + instance.getDianhua() + "%");
        }
        //发表时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return jiajiaoExample;
    }

    //字符类型完全相等查询条件构造器
    private JiajiaoExample getJiajiaoExampleByEqualTo(Jiajiao instance) {
        JiajiaoExample jiajiaoExample = new JiajiaoExample();
        JiajiaoExample.Criteria criteria = jiajiaoExample.createCriteria();
        //招聘家教id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //图片tupian完全匹配
        if (null != instance.getTupian() && !instance.getTupian().equals("")) {
            criteria.andTupianEqualTo(instance.getTupian());
        }
        //内容neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //电话dianhua完全匹配
        if (null != instance.getDianhua() && !instance.getDianhua().equals("")) {
            criteria.andDianhuaEqualTo(instance.getDianhua());
        }
        //发表时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }
        //用户usersid完全匹配
        if (null != instance.getUsersid()) {
            criteria.andUsersidEqualTo(instance.getUsersid());
        }

        return jiajiaoExample;
    }


    //根据条件(字符类型模糊匹配)查询招聘家教表jiajiao
    @Override
    public List<Jiajiao> findByusersIds(Jiajiao instance, List<Integer> usersIds) {
        JiajiaoExample jiajiaoExample = getJiajiaoLikeExampleByusersIds(instance , usersIds);
        jiajiaoExample.setOrderByClause(" id desc");
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询招聘家教表jiajiao
    @Override
    public List<Jiajiao> equalToFindByusersIds(Jiajiao instance, List<Integer> usersIds) {
        JiajiaoExample jiajiaoExample = getJiajiaoEqualToExampleByusersIds(instance , usersIds);
        jiajiaoExample.setOrderByClause(" id desc");
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询招聘家教表jiajiao数据
    @Override
    public PageData<Jiajiao> findPageByusersIds(PageWrap<Jiajiao> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        JiajiaoExample jiajiaoExample = getJiajiaoLikeExampleByusersIds(pageWrap.getModel() , usersIds);
        jiajiaoExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询招聘家教表jiajiao数据
    @Override
    public PageData<Jiajiao> equalToFindPageByusersIds(PageWrap<Jiajiao> pageWrap, List<Integer> usersIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        JiajiaoExample jiajiaoExample = getJiajiaoEqualToExampleByusersIds(pageWrap.getModel() , usersIds);
        jiajiaoExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Jiajiao> list = jiajiaoMapper.selectByExample(jiajiaoExample);
        for (Jiajiao info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private JiajiaoExample getJiajiaoLikeExampleByusersIds(Jiajiao instance, List<Integer> usersIds) {
        JiajiaoExample jiajiaoExample = new JiajiaoExample();
        JiajiaoExample.Criteria criteria = jiajiaoExample.createCriteria();
        //招聘家教id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //图片tupian模糊匹配
        if (null != instance.getTupian() && !instance.getTupian().equals("")) {
            criteria.andTupianLike("%" + instance.getTupian() + "%");
        }
        //内容neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //电话dianhua模糊匹配
        if (null != instance.getDianhua() && !instance.getDianhua().equals("")) {
            criteria.andDianhuaLike("%" + instance.getDianhua() + "%");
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
        return jiajiaoExample;
    }

    //字符类型完全相等查询条件构造器
    private JiajiaoExample getJiajiaoEqualToExampleByusersIds(Jiajiao instance, List<Integer> usersIds) {
            JiajiaoExample jiajiaoExample = new JiajiaoExample();
            JiajiaoExample.Criteria criteria = jiajiaoExample.createCriteria();
        //招聘家教id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //标题biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //图片tupian完全匹配
        if (null != instance.getTupian() && !instance.getTupian().equals("")) {
            criteria.andTupianEqualTo(instance.getTupian());
        }
        //内容neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //电话dianhua完全匹配
        if (null != instance.getDianhua() && !instance.getDianhua().equals("")) {
            criteria.andDianhuaEqualTo(instance.getDianhua());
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
        return jiajiaoExample;
    }

}
