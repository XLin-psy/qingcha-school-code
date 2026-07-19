package com.phjr.controller;

import java.util.*;
import java.lang.*;

import com.phjr.utils.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.phjr.annotation.IgnoreAuth;

import com.phjr.entity.XuanchuanxinxiEntity;
import com.phjr.entity.view.XuanchuanxinxiView;

import com.phjr.service.XuanchuanxinxiService;

import com.phjr.service.StoreupService;

/**
 * 宣传信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
@RestController
@RequestMapping("/xuanchuanxinxi")
public class XuanchuanxinxiController {
    @Autowired
    private XuanchuanxinxiService xuanchuanxinxiService;

    @Autowired
    private StoreupService storeupService;
    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XuanchuanxinxiEntity xuanchuanxinxi,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuanchuanshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuanchuanshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<XuanchuanxinxiEntity> ew = new QueryWrapper<XuanchuanxinxiEntity>();
        if(xuanchuanshijianstart!=null) ew.ge("xuanchuanshijian", xuanchuanshijianstart);
        if(xuanchuanshijianend!=null) ew.le("xuanchuanshijian", xuanchuanshijianend);


        //查询结果
		PageUtils page = xuanchuanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuanchuanxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XuanchuanxinxiEntity xuanchuanxinxi,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuanchuanshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuanchuanshijianend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<XuanchuanxinxiEntity> ew = new QueryWrapper<XuanchuanxinxiEntity>();
        if(xuanchuanshijianstart!=null) ew.ge("xuanchuanshijian", xuanchuanshijianstart);
        if(xuanchuanshijianend!=null) ew.le("xuanchuanshijian", xuanchuanshijianend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = xuanchuanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuanchuanxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XuanchuanxinxiEntity xuanchuanxinxi){
       	QueryWrapper<XuanchuanxinxiEntity> ew = new QueryWrapper<XuanchuanxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xuanchuanxinxi, "xuanchuanxinxi"));
        return R.ok().put("data", xuanchuanxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XuanchuanxinxiEntity xuanchuanxinxi){
        QueryWrapper< XuanchuanxinxiEntity> ew = new QueryWrapper< XuanchuanxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xuanchuanxinxi, "xuanchuanxinxi"));
		XuanchuanxinxiView xuanchuanxinxiView =  xuanchuanxinxiService.selectView(ew);
		return R.ok("查询宣传信息成功").put("data", xuanchuanxinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XuanchuanxinxiEntity xuanchuanxinxi = xuanchuanxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuanchuanxinxi,deSens);
        return R.ok().put("data", xuanchuanxinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XuanchuanxinxiEntity xuanchuanxinxi = xuanchuanxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuanchuanxinxi,deSens);
        return R.ok().put("data", xuanchuanxinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XuanchuanxinxiEntity xuanchuanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuanchuanxinxi);
        xuanchuanxinxiService.save(xuanchuanxinxi);
        return R.ok().put("data",xuanchuanxinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XuanchuanxinxiEntity xuanchuanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuanchuanxinxi);
        xuanchuanxinxiService.save(xuanchuanxinxi);
        return R.ok().put("data",xuanchuanxinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XuanchuanxinxiEntity xuanchuanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuanchuanxinxi);
        //全部更新
        xuanchuanxinxiService.updateById(xuanchuanxinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xuanchuanxinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
