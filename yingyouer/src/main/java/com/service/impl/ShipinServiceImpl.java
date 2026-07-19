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
 * @ClassName ShipinServiceImpl
 * @Description 早教课程模块业务实现层
 */
@Service
public class ShipinServiceImpl implements ShipinService {

    @Autowired
    private ShipinMapper shipinMapper;

    @Autowired
    private LeibieMapper leibieMapper;


    //保存或更新早教课程表shipin
    @Override
    public Integer saveOrUpdate(Shipin instance) {
        if(null != instance.getId() && instance.getId() > 0) {
            shipinMapper.updateByPrimaryKeySelective(instance);
        }else {
            shipinMapper.insertSelective(instance);
        }
        return instance.getId();
    }

    //查询早教课程表shipin
    @Override
    public List<Shipin> findAll() {
        return findAll("id","desc");
    }

    @Override
    public List<Shipin> findAll(String sortProperty, String orderType) {
        ShipinExample shipinExample = new ShipinExample();
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        shipinExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)查询早教课程表shipin
    @Override
    public List<Shipin> find(Shipin instance) {
        return find(instance,"id","desc");
    }

    @Override
    public List<Shipin> find(Shipin instance, String sortProperty, String orderType) {
        ShipinExample shipinExample = getShipinExampleByLike(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        shipinExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询早教课程表shipin
    @Override
    public List<Shipin> findByEqualTo(Shipin instance) {
        return findByEqualTo(instance,"id","desc");
    }

    @Override
    public List<Shipin> findByEqualTo(Shipin instance, String sortProperty, String orderType) {
        ShipinExample shipinExample = getShipinExampleByEqualTo(instance);
        if (null == sortProperty || sortProperty.equals("")) {
            sortProperty = "id";
        }
        if (null == orderType || orderType.equals("")) {
            orderType = "desc";
        }
        shipinExample.setOrderByClause(" " + sortProperty + " " + orderType);
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return list;
    }


    //根据条件(字符类型模糊匹配)查询早教课程表shipin最后一条数据
    @Override
    public Shipin findOne(Shipin instance) {
        List<Shipin> list = find(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据条件(字符类型完全匹配)查询早教课程表shipin最后一条数据
    @Override
    public Shipin findOneByEqualTo(Shipin instance) {
        List<Shipin> list = findByEqualTo(instance);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    //根据id列查询早教课程表shipin数据
    @Override
    public Shipin findById(Integer id) {
        Shipin info = shipinMapper.selectByPrimaryKey(id);
        setFatherInfo(info);
        return info;
    }

    //根据主键id列删除早教课程表shipin数据
    @Override
    public int deleteById(Integer id) {
        return shipinMapper.deleteByPrimaryKey(id);
    }


    //根据条件(字符类型模糊匹配)分页查询早教课程表shipin数据
    @Override
    public PageData<Shipin> findPage(PageWrap<Shipin> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShipinExample shipinExample = getShipinExampleByLike(pageWrap.getModel());
        shipinExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询早教课程表shipin数据
    @Override
    public PageData<Shipin> findPageByEqualTo(PageWrap<Shipin> pageWrap) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShipinExample shipinExample = getShipinExampleByEqualTo(pageWrap.getModel());
        shipinExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件统计早教课程表count
    @Override
    public Integer selectCount(Map<String, Object> params) {
        return shipinMapper.selectCount(params);
    }

    //根据条件求和早教课程表sum
    @Override
    public Integer selectSum(Map<String, Object> params) {
        return shipinMapper.selectSum(params);
    }

    //按字段分组统计早教课程表count
    @Override
    public List<Map<String, Object>> selectCountGroup(Map<String, Object> params) {
        return shipinMapper.selectCountGroup(params);
    }

    //按字段分组求和早教课程表sum
    @Override
    public List<Map<String, Object>> selectSumGroup(Map<String, Object> params) {
        return shipinMapper.selectSumGroup(params);
    }

    //按日期或时间统计早教课程表count
    @Override
    public List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params) {
        return shipinMapper.selectCountGroupByDate(params);
    }

    //按日期或时间求和早教课程表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params) {
        return shipinMapper.selectSumGroupByDate(params);
    }

    //关联父表按父表列统计早教课程表count
    @Override
    public List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params) {
        return shipinMapper.selectCountGroupByFatherId(params);
    }

    //关联父表按父表列求和早教课程表sum
    @Override
    public List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params) {
        return shipinMapper.selectSumGroupByFatherId(params);
    }

    //父表信息
    private void setFatherInfo(Shipin info){
        if (null != info){
            Leibie leibie= leibieMapper.selectByPrimaryKey(info.getLeibieid());
            info.setLeibie(leibie);


        }
    }

    //字符类型模糊查询条件构造器
    private ShipinExample getShipinExampleByLike(Shipin instance) {
        ShipinExample shipinExample = new ShipinExample();
        ShipinExample.Criteria criteria = shipinExample.createCriteria();
        //早教课程id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //名称biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //封面image模糊匹配
        if (null != instance.getImage() && !instance.getImage().equals("")) {
            criteria.andImageLike("%" + instance.getImage() + "%");
        }
        //视频video模糊匹配
        if (null != instance.getVideo() && !instance.getVideo().equals("")) {
            criteria.andVideoLike("%" + instance.getVideo() + "%");
        }
        //类别leibieid完全匹配
        if (null != instance.getLeibieid()) {
            criteria.andLeibieidEqualTo(instance.getLeibieid());
        }
        //介绍neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //点击量dianjicishu完全匹配
        if (null != instance.getDianjicishu()) {
            criteria.andDianjicishuEqualTo(instance.getDianjicishu());
        }
        //时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }

        return shipinExample;
    }

    //字符类型完全相等查询条件构造器
    private ShipinExample getShipinExampleByEqualTo(Shipin instance) {
        ShipinExample shipinExample = new ShipinExample();
        ShipinExample.Criteria criteria = shipinExample.createCriteria();
        //早教课程id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //名称biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //封面image完全匹配
        if (null != instance.getImage() && !instance.getImage().equals("")) {
            criteria.andImageEqualTo(instance.getImage());
        }
        //视频video完全匹配
        if (null != instance.getVideo() && !instance.getVideo().equals("")) {
            criteria.andVideoEqualTo(instance.getVideo());
        }
        //类别leibieid完全匹配
        if (null != instance.getLeibieid()) {
            criteria.andLeibieidEqualTo(instance.getLeibieid());
        }
        //介绍neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //点击量dianjicishu完全匹配
        if (null != instance.getDianjicishu()) {
            criteria.andDianjicishuEqualTo(instance.getDianjicishu());
        }
        //时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }

        return shipinExample;
    }


    //根据条件(字符类型模糊匹配)查询早教课程表shipin
    @Override
    public List<Shipin> findByleibieIds(Shipin instance, List<Integer> leibieIds) {
        ShipinExample shipinExample = getShipinLikeExampleByleibieIds(instance , leibieIds);
        shipinExample.setOrderByClause(" id desc");
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return list;
     }

    //根据条件(字符类型完全匹配)查询早教课程表shipin
    @Override
    public List<Shipin> equalToFindByleibieIds(Shipin instance, List<Integer> leibieIds) {
        ShipinExample shipinExample = getShipinEqualToExampleByleibieIds(instance , leibieIds);
        shipinExample.setOrderByClause(" id desc");
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return list;
    }

    //根据条件(字符类型模糊匹配)分页查询早教课程表shipin数据
    @Override
    public PageData<Shipin> findPageByleibieIds(PageWrap<Shipin> pageWrap, List<Integer> leibieIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShipinExample shipinExample = getShipinLikeExampleByleibieIds(pageWrap.getModel() , leibieIds);
        shipinExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //根据条件(字符类型完全匹配)分页查询早教课程表shipin数据
    @Override
    public PageData<Shipin> equalToFindPageByleibieIds(PageWrap<Shipin> pageWrap, List<Integer> leibieIds) {
        PageHelper.startPage(pageWrap.getPageNum(), pageWrap.getPageSize());
        ShipinExample shipinExample = getShipinEqualToExampleByleibieIds(pageWrap.getModel() , leibieIds);
        shipinExample.setOrderByClause(pageWrap.getOrderByClause());
        List<Shipin> list = shipinMapper.selectByExample(shipinExample);
        for (Shipin info:list) {
            setFatherInfo(info);
        }
        return PageData.from(new PageInfo<>(list));
    }

    //字符类型模糊查询条件构造器
    private ShipinExample getShipinLikeExampleByleibieIds(Shipin instance, List<Integer> leibieIds) {
        ShipinExample shipinExample = new ShipinExample();
        ShipinExample.Criteria criteria = shipinExample.createCriteria();
        //早教课程id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //名称biaoti模糊匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiLike("%" + instance.getBiaoti() + "%");
        }
        //封面image模糊匹配
        if (null != instance.getImage() && !instance.getImage().equals("")) {
            criteria.andImageLike("%" + instance.getImage() + "%");
        }
        //视频video模糊匹配
        if (null != instance.getVideo() && !instance.getVideo().equals("")) {
            criteria.andVideoLike("%" + instance.getVideo() + "%");
        }
        //类别leibieid完全匹配
        if (null != instance.getLeibieid()) {
            criteria.andLeibieidEqualTo(instance.getLeibieid());
        }
        //介绍neirong模糊匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongLike("%" + instance.getNeirong() + "%");
        }
        //点击量dianjicishu完全匹配
        if (null != instance.getDianjicishu()) {
            criteria.andDianjicishuEqualTo(instance.getDianjicishu());
        }
        //时间shijian模糊匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianLike("%" + instance.getShijian() + "%");
        }

        if(null != leibieIds && leibieIds.size()>0)
        {
            criteria.andLeibieidIn(leibieIds);
        }
        return shipinExample;
    }

    //字符类型完全相等查询条件构造器
    private ShipinExample getShipinEqualToExampleByleibieIds(Shipin instance, List<Integer> leibieIds) {
            ShipinExample shipinExample = new ShipinExample();
            ShipinExample.Criteria criteria = shipinExample.createCriteria();
        //早教课程id完全匹配
        if (null != instance.getId()) {
            criteria.andIdEqualTo(instance.getId());
        }
        //名称biaoti完全匹配
        if (null != instance.getBiaoti() && !instance.getBiaoti().equals("")) {
            criteria.andBiaotiEqualTo(instance.getBiaoti());
        }
        //封面image完全匹配
        if (null != instance.getImage() && !instance.getImage().equals("")) {
            criteria.andImageEqualTo(instance.getImage());
        }
        //视频video完全匹配
        if (null != instance.getVideo() && !instance.getVideo().equals("")) {
            criteria.andVideoEqualTo(instance.getVideo());
        }
        //类别leibieid完全匹配
        if (null != instance.getLeibieid()) {
            criteria.andLeibieidEqualTo(instance.getLeibieid());
        }
        //介绍neirong完全匹配
        if (null != instance.getNeirong() && !instance.getNeirong().equals("")) {
            criteria.andNeirongEqualTo(instance.getNeirong());
        }
        //点击量dianjicishu完全匹配
        if (null != instance.getDianjicishu()) {
            criteria.andDianjicishuEqualTo(instance.getDianjicishu());
        }
        //时间shijian完全匹配
        if (null != instance.getShijian() && !instance.getShijian().equals("")) {
            criteria.andShijianEqualTo(instance.getShijian());
        }

        if(null != leibieIds && leibieIds.size()>0)
        {
            criteria.andLeibieidIn(leibieIds);
        }
        return shipinExample;
    }

}
