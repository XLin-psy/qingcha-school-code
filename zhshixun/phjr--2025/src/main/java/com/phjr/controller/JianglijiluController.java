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

import com.phjr.entity.JianglijiluEntity;
import com.phjr.entity.view.JianglijiluView;

import com.phjr.service.JianglijiluService;

/**
 * 奖励记录
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
@RestController
@RequestMapping("/jianglijilu")
public class JianglijiluController {
    @Autowired
    private JianglijiluService jianglijiluService;

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JianglijiluEntity jianglijilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jianglishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jianglishijianend,
		HttpServletRequest request){
        // 从session获取当前登录用户所属的表名
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiye")) {
			jianglijilu.setQiyebianhao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<JianglijiluEntity> ew = new QueryWrapper<JianglijiluEntity>();
        if(jianglishijianstart!=null) ew.ge("jianglishijian", jianglishijianstart);
        if(jianglishijianend!=null) ew.le("jianglishijian", jianglishijianend);


        //查询结果
		PageUtils page = jianglijiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianglijilu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JianglijiluEntity jianglijilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jianglishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jianglishijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<JianglijiluEntity> ew = new QueryWrapper<JianglijiluEntity>();
        if(jianglishijianstart!=null) ew.ge("jianglishijian", jianglishijianstart);
        if(jianglishijianend!=null) ew.le("jianglishijian", jianglishijianend);

        //查询结果
		PageUtils page = jianglijiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jianglijilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JianglijiluEntity jianglijilu){
       	QueryWrapper<JianglijiluEntity> ew = new QueryWrapper<JianglijiluEntity>();
        // MPUtil.allEQMapPre：将实体类参数转为等值查询条件，前缀为"jianglijilu"（避免字段冲突）
      	ew.allEq(MPUtil.allEQMapPre( jianglijilu, "jianglijilu"));
        return R.ok().put("data", jianglijiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JianglijiluEntity jianglijilu){
        QueryWrapper< JianglijiluEntity> ew = new QueryWrapper< JianglijiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jianglijilu, "jianglijilu"));
		JianglijiluView jianglijiluView =  jianglijiluService.selectView(ew);
		return R.ok("查询奖励记录成功").put("data", jianglijiluView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JianglijiluEntity jianglijilu = jianglijiluService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        DeSensUtil.desensitize(jianglijilu,deSens);
        return R.ok().put("data", jianglijilu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JianglijiluEntity jianglijilu = jianglijiluService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        DeSensUtil.desensitize(jianglijilu,deSens);
        return R.ok().put("data", jianglijilu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JianglijiluEntity jianglijilu, HttpServletRequest request){

        jianglijiluService.save(jianglijilu);
        return R.ok().put("data",jianglijilu.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JianglijiluEntity jianglijilu, HttpServletRequest request){

        jianglijiluService.save(jianglijilu);
        return R.ok().put("data",jianglijilu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JianglijiluEntity jianglijilu, HttpServletRequest request){

        //全部更新
        jianglijiluService.updateById(jianglijilu);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){// 接收批量删除的ID数组（JSON格式：[1,2,3]）
        // 批量删除：将数组转为List后调用MyBatis-Plus的批量删除方法
        jianglijiluService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
