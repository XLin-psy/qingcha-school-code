package com.phjr.controller;

import java.util.*;
import java.lang.*;

import com.phjr.utils.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.phjr.annotation.IgnoreAuth;

import com.phjr.entity.DaiqianyueEntity;
import com.phjr.entity.view.DaiqianyueView;

import com.phjr.service.DaiqianyueService;

/**
 * 待签约
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
@RestController
@RequestMapping("/daiqianyue")
public class DaiqianyueController {
    @Autowired
    private DaiqianyueService daiqianyueService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DaiqianyueEntity daiqianyue,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yinxingguanliyuan")) {
			daiqianyue.setYinxingzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("qiye")) {
			daiqianyue.setQiyebianhao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<DaiqianyueEntity> ew = new QueryWrapper<DaiqianyueEntity>();


        //查询结果
		PageUtils page = daiqianyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, daiqianyue), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DaiqianyueEntity daiqianyue,
                @RequestParam(required = false) Double daikuanqixianstart,
                @RequestParam(required = false) Double daikuanqixianend,
                @RequestParam(required = false) Double daikuanjinestart,
                @RequestParam(required = false) Double daikuanjineend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DaiqianyueEntity> ew = new QueryWrapper<DaiqianyueEntity>();
        if(daikuanqixianstart!=null) ew.ge("daikuanqixian", daikuanqixianstart);
        if(daikuanqixianend!=null) ew.le("daikuanqixian", daikuanqixianend);
        if(daikuanjinestart!=null) ew.ge("daikuanjine", daikuanjinestart);
        if(daikuanjineend!=null) ew.le("daikuanjine", daikuanjineend);

        //查询结果
		PageUtils page = daiqianyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, daiqianyue), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DaiqianyueEntity daiqianyue){
       	QueryWrapper<DaiqianyueEntity> ew = new QueryWrapper<DaiqianyueEntity>();
      	ew.allEq(MPUtil.allEQMapPre( daiqianyue, "daiqianyue"));
        return R.ok().put("data", daiqianyueService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DaiqianyueEntity daiqianyue){
        QueryWrapper< DaiqianyueEntity> ew = new QueryWrapper< DaiqianyueEntity>();
 		ew.allEq(MPUtil.allEQMapPre( daiqianyue, "daiqianyue"));
		DaiqianyueView daiqianyueView =  daiqianyueService.selectView(ew);
		return R.ok("查询待签约成功").put("data", daiqianyueView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DaiqianyueEntity daiqianyue = daiqianyueService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(daiqianyue,deSens);
        return R.ok().put("data", daiqianyue);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DaiqianyueEntity daiqianyue = daiqianyueService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(daiqianyue,deSens);
        return R.ok().put("data", daiqianyue);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DaiqianyueEntity daiqianyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daiqianyue);
        daiqianyueService.save(daiqianyue);
        return R.ok().put("data",daiqianyue.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DaiqianyueEntity daiqianyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daiqianyue);
        daiqianyueService.save(daiqianyue);
        return R.ok().put("data",daiqianyue.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DaiqianyueEntity daiqianyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daiqianyue);
        //全部更新
        daiqianyueService.updateById(daiqianyue);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        daiqianyueService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
