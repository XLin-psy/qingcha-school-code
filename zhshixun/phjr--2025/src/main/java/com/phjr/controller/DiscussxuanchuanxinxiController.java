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

import com.phjr.entity.DiscussxuanchuanxinxiEntity;
import com.phjr.entity.view.DiscussxuanchuanxinxiView;

import com.phjr.service.DiscussxuanchuanxinxiService;

/**
 * 评论
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
@RestController
@RequestMapping("/discussxuanchuanxinxi")
public class DiscussxuanchuanxinxiController {
    @Autowired
    private DiscussxuanchuanxinxiService discussxuanchuanxinxiService;

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussxuanchuanxinxiEntity discussxuanchuanxinxi,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscussxuanchuanxinxiEntity> ew = new QueryWrapper<DiscussxuanchuanxinxiEntity>();


        //查询结果
		PageUtils page = discussxuanchuanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussxuanchuanxinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiscussxuanchuanxinxiEntity discussxuanchuanxinxi,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscussxuanchuanxinxiEntity> ew = new QueryWrapper<DiscussxuanchuanxinxiEntity>();
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discussxuanchuanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussxuanchuanxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussxuanchuanxinxiEntity discussxuanchuanxinxi){
       	QueryWrapper<DiscussxuanchuanxinxiEntity> ew = new QueryWrapper<DiscussxuanchuanxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussxuanchuanxinxi, "discussxuanchuanxinxi"));
        return R.ok().put("data", discussxuanchuanxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussxuanchuanxinxiEntity discussxuanchuanxinxi){
        QueryWrapper< DiscussxuanchuanxinxiEntity> ew = new QueryWrapper< DiscussxuanchuanxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussxuanchuanxinxi, "discussxuanchuanxinxi"));
		DiscussxuanchuanxinxiView discussxuanchuanxinxiView =  discussxuanchuanxinxiService.selectView(ew);
		return R.ok("查询评论成功").put("data", discussxuanchuanxinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussxuanchuanxinxiEntity discussxuanchuanxinxi = discussxuanchuanxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussxuanchuanxinxi,deSens);
        return R.ok().put("data", discussxuanchuanxinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussxuanchuanxinxiEntity discussxuanchuanxinxi = discussxuanchuanxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussxuanchuanxinxi,deSens);
        return R.ok().put("data", discussxuanchuanxinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussxuanchuanxinxiEntity discussxuanchuanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussxuanchuanxinxi);
        discussxuanchuanxinxiService.save(discussxuanchuanxinxi);
        return R.ok().put("data",discussxuanchuanxinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussxuanchuanxinxiEntity discussxuanchuanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussxuanchuanxinxi);
        discussxuanchuanxinxiService.save(discussxuanchuanxinxi);
        return R.ok().put("data",discussxuanchuanxinxi.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussxuanchuanxinxiEntity discussxuanchuanxinxi = discussxuanchuanxinxiService.getOne(new QueryWrapper<DiscussxuanchuanxinxiEntity>().eq("", username));
        return R.ok().put("data", discussxuanchuanxinxi);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussxuanchuanxinxiEntity discussxuanchuanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussxuanchuanxinxi);
        //全部更新
        discussxuanchuanxinxiService.updateById(discussxuanchuanxinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussxuanchuanxinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussxuanchuanxinxiEntity discussxuanchuanxinxi, HttpServletRequest request,String pre){
        QueryWrapper<DiscussxuanchuanxinxiEntity> ew = new QueryWrapper<DiscussxuanchuanxinxiEntity>();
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

		PageUtils page = discussxuanchuanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussxuanchuanxinxi), params), params));
        return R.ok().put("data", page);
    }




    // hasAlipay:$hasAlipay




}
