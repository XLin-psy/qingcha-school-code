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

import com.phjr.entity.YiqianyueEntity;
import com.phjr.entity.view.YiqianyueView;

import com.phjr.service.YiqianyueService;

/**
 * 已签约
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
@RestController
@RequestMapping("/yiqianyue")
public class YiqianyueController {
    @Autowired
    private YiqianyueService yiqianyueService;

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YiqianyueEntity yiqianyue,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yinxingguanliyuan")) {
			yiqianyue.setYinxingzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("qiye")) {
			yiqianyue.setQiyebianhao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<YiqianyueEntity> ew = new QueryWrapper<YiqianyueEntity>();


        //查询结果
		PageUtils page = yiqianyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiqianyue), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YiqianyueEntity yiqianyue,
                @RequestParam(required = false) Double daikuanqixianstart,
                @RequestParam(required = false) Double daikuanqixianend,
                @RequestParam(required = false) Double daikuanjinestart,
                @RequestParam(required = false) Double daikuanjineend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date qianyueshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date qianyueshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<YiqianyueEntity> ew = new QueryWrapper<YiqianyueEntity>();
        if(daikuanqixianstart!=null) ew.ge("daikuanqixian", daikuanqixianstart);
        if(daikuanqixianend!=null) ew.le("daikuanqixian", daikuanqixianend);
        if(daikuanjinestart!=null) ew.ge("daikuanjine", daikuanjinestart);
        if(daikuanjineend!=null) ew.le("daikuanjine", daikuanjineend);
        if(qianyueshijianstart!=null) ew.ge("qianyueshijian", qianyueshijianstart);
        if(qianyueshijianend!=null) ew.le("qianyueshijian", qianyueshijianend);

        //查询结果
		PageUtils page = yiqianyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiqianyue), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YiqianyueEntity yiqianyue){
       	QueryWrapper<YiqianyueEntity> ew = new QueryWrapper<YiqianyueEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yiqianyue, "yiqianyue"));
        return R.ok().put("data", yiqianyueService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YiqianyueEntity yiqianyue){
        QueryWrapper< YiqianyueEntity> ew = new QueryWrapper< YiqianyueEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yiqianyue, "yiqianyue"));
		YiqianyueView yiqianyueView =  yiqianyueService.selectView(ew);
		return R.ok("查询已签约成功").put("data", yiqianyueView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YiqianyueEntity yiqianyue = yiqianyueService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yiqianyue,deSens);
        return R.ok().put("data", yiqianyue);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YiqianyueEntity yiqianyue = yiqianyueService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yiqianyue,deSens);
        return R.ok().put("data", yiqianyue);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YiqianyueEntity yiqianyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yiqianyue);
        yiqianyueService.save(yiqianyue);
        return R.ok().put("data",yiqianyue.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YiqianyueEntity yiqianyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yiqianyue);
        yiqianyueService.save(yiqianyue);
        return R.ok().put("data",yiqianyue.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YiqianyueEntity yiqianyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yiqianyue);
        //全部更新
        yiqianyueService.updateById(yiqianyue);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yiqianyueService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
