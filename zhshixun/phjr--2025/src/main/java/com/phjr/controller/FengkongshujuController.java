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

import com.phjr.entity.FengkongshujuEntity;
import com.phjr.entity.view.FengkongshujuView;

import com.phjr.service.FengkongshujuService;

/**
 * 风控数据
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
@RestController
@RequestMapping("/fengkongshuju")
public class FengkongshujuController {
    @Autowired
    private FengkongshujuService fengkongshujuService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FengkongshujuEntity fengkongshuju,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiye")) {
			fengkongshuju.setQiyebianhao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yinxingguanliyuan")) {
			fengkongshuju.setYinxingzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<FengkongshujuEntity> ew = new QueryWrapper<FengkongshujuEntity>();


        //查询结果
		PageUtils page = fengkongshujuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fengkongshuju), params), params));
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
    public R list(@RequestParam Map<String, Object> params,FengkongshujuEntity fengkongshuju,
                @RequestParam(required = false) Double daikuanqixianstart,
                @RequestParam(required = false) Double daikuanqixianend,
                @RequestParam(required = false) Double daikuanjinestart,
                @RequestParam(required = false) Double daikuanjineend,
                @RequestParam(required = false) Double diyajiazhistart,
                @RequestParam(required = false) Double diyajiazhiend,
                @RequestParam(required = false) Double yuezuixiaozhistart,
                @RequestParam(required = false) Double yuezuixiaozhiend,
                @RequestParam(required = false) Double zongfuzhaizhistart,
                @RequestParam(required = false) Double zongfuzhaizhiend,
                @RequestParam(required = false) Double eduzhistart,
                @RequestParam(required = false) Double eduzhiend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<FengkongshujuEntity> ew = new QueryWrapper<FengkongshujuEntity>();
        if(daikuanqixianstart!=null) ew.ge("daikuanqixian", daikuanqixianstart);
        if(daikuanqixianend!=null) ew.le("daikuanqixian", daikuanqixianend);
        if(daikuanjinestart!=null) ew.ge("daikuanjine", daikuanjinestart);
        if(daikuanjineend!=null) ew.le("daikuanjine", daikuanjineend);
        if(diyajiazhistart!=null) ew.ge("diyajiazhi", diyajiazhistart);
        if(diyajiazhiend!=null) ew.le("diyajiazhi", diyajiazhiend);
        if(yuezuixiaozhistart!=null) ew.ge("yuezuixiaozhi", yuezuixiaozhistart);
        if(yuezuixiaozhiend!=null) ew.le("yuezuixiaozhi", yuezuixiaozhiend);
        if(zongfuzhaizhistart!=null) ew.ge("zongfuzhaizhi", zongfuzhaizhistart);
        if(zongfuzhaizhiend!=null) ew.le("zongfuzhaizhi", zongfuzhaizhiend);
        if(eduzhistart!=null) ew.ge("eduzhi", eduzhistart);
        if(eduzhiend!=null) ew.le("eduzhi", eduzhiend);

        //查询结果
		PageUtils page = fengkongshujuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fengkongshuju), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FengkongshujuEntity fengkongshuju){
       	QueryWrapper<FengkongshujuEntity> ew = new QueryWrapper<FengkongshujuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fengkongshuju, "fengkongshuju"));
        return R.ok().put("data", fengkongshujuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FengkongshujuEntity fengkongshuju){
        QueryWrapper< FengkongshujuEntity> ew = new QueryWrapper< FengkongshujuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fengkongshuju, "fengkongshuju"));
		FengkongshujuView fengkongshujuView =  fengkongshujuService.selectView(ew);
		return R.ok("查询风控数据成功").put("data", fengkongshujuView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FengkongshujuEntity fengkongshuju = fengkongshujuService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fengkongshuju,deSens);
        return R.ok().put("data", fengkongshuju);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FengkongshujuEntity fengkongshuju = fengkongshujuService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fengkongshuju,deSens);
        return R.ok().put("data", fengkongshuju);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody FengkongshujuEntity fengkongshuju, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fengkongshuju);
        fengkongshujuService.save(fengkongshuju);
        return R.ok().put("data",fengkongshuju.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody FengkongshujuEntity fengkongshuju, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fengkongshuju);
        fengkongshujuService.save(fengkongshuju);
        return R.ok().put("data",fengkongshuju.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody FengkongshujuEntity fengkongshuju, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fengkongshuju);
        //全部更新
        fengkongshujuService.updateById(fengkongshuju);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        fengkongshujuService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
