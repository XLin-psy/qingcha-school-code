package com.phjr.controller;

import java.util.*;
import java.lang.*;

import com.phjr.utils.*;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.phjr.annotation.IgnoreAuth;

import com.phjr.entity.DiscussnewsEntity;
import com.phjr.entity.view.DiscussnewsView;

import com.phjr.service.DiscussnewsService;

/**
 * 活动资讯评论
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:36
 */
@RestController
@RequestMapping("/discussnews")
public class DiscussnewsController {
    @Autowired
    private DiscussnewsService discussnewsService;

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussnewsEntity discussnews,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscussnewsEntity> ew = new QueryWrapper<DiscussnewsEntity>();


        //查询结果
		PageUtils page = discussnewsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussnews), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiscussnewsEntity discussnews,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscussnewsEntity> ew = new QueryWrapper<DiscussnewsEntity>();
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discussnewsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussnews), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussnewsEntity discussnews){
       	QueryWrapper<DiscussnewsEntity> ew = new QueryWrapper<DiscussnewsEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussnews, "discussnews"));
        return R.ok().put("data", discussnewsService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussnewsEntity discussnews){
        QueryWrapper< DiscussnewsEntity> ew = new QueryWrapper< DiscussnewsEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussnews, "discussnews"));
		DiscussnewsView discussnewsView =  discussnewsService.selectView(ew);
		return R.ok("查询活动资讯评论成功").put("data", discussnewsView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussnewsEntity discussnews = discussnewsService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussnews,deSens);
        return R.ok().put("data", discussnews);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussnewsEntity discussnews = discussnewsService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussnews,deSens);
        return R.ok().put("data", discussnews);
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussnewsEntity discussnews, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussnews);
        discussnewsService.save(discussnews);
        return R.ok().put("data",discussnews.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussnewsEntity discussnews, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussnews);
        discussnewsService.save(discussnews);
        return R.ok().put("data",discussnews.getId());
    }

     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussnewsEntity discussnews = discussnewsService.getOne(new QueryWrapper<DiscussnewsEntity>().eq("", username));
        return R.ok().put("data", discussnews);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussnewsEntity discussnews, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussnews);
        //全部更新
        discussnewsService.updateById(discussnews);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussnewsService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussnewsEntity discussnews, HttpServletRequest request,String pre){
        QueryWrapper<DiscussnewsEntity> ew = new QueryWrapper<DiscussnewsEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discussnewsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussnews), params), params));
        return R.ok().put("data", page);
    }




    // hasAlipay:$hasAlipay




}
