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

import com.phjr.entity.FriendlinkEntity;
import com.phjr.entity.view.FriendlinkView;

import com.phjr.service.FriendlinkService;

/**
 * 友情链接
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
@RestController
@RequestMapping("/friendlink")
public class FriendlinkController {
    @Autowired
    private FriendlinkService friendlinkService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FriendlinkEntity friendlink,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<FriendlinkEntity> ew = new QueryWrapper<FriendlinkEntity>();


        //查询结果
		PageUtils page = friendlinkService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, friendlink), params), params));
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
    public R list(@RequestParam Map<String, Object> params,FriendlinkEntity friendlink,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<FriendlinkEntity> ew = new QueryWrapper<FriendlinkEntity>();

        //查询结果
		PageUtils page = friendlinkService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, friendlink), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FriendlinkEntity friendlink){
       	QueryWrapper<FriendlinkEntity> ew = new QueryWrapper<FriendlinkEntity>();
      	ew.allEq(MPUtil.allEQMapPre( friendlink, "friendlink"));
        return R.ok().put("data", friendlinkService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FriendlinkEntity friendlink){
        QueryWrapper< FriendlinkEntity> ew = new QueryWrapper< FriendlinkEntity>();
 		ew.allEq(MPUtil.allEQMapPre( friendlink, "friendlink"));
		FriendlinkView friendlinkView =  friendlinkService.selectView(ew);
		return R.ok("查询友情链接成功").put("data", friendlinkView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FriendlinkEntity friendlink = friendlinkService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(friendlink,deSens);
        return R.ok().put("data", friendlink);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FriendlinkEntity friendlink = friendlinkService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(friendlink,deSens);
        return R.ok().put("data", friendlink);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody FriendlinkEntity friendlink, HttpServletRequest request){
        //ValidatorUtils.validateEntity(friendlink);
        friendlinkService.save(friendlink);
        return R.ok().put("data",friendlink.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody FriendlinkEntity friendlink, HttpServletRequest request){
        //ValidatorUtils.validateEntity(friendlink);
        friendlinkService.save(friendlink);
        return R.ok().put("data",friendlink.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        FriendlinkEntity friendlink = friendlinkService.getOne(new QueryWrapper<FriendlinkEntity>().eq("", username));
        return R.ok().put("data", friendlink);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody FriendlinkEntity friendlink, HttpServletRequest request){
        //ValidatorUtils.validateEntity(friendlink);
        //全部更新
        friendlinkService.updateById(friendlink);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        friendlinkService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,FriendlinkEntity friendlink, HttpServletRequest request,String pre){
        QueryWrapper<FriendlinkEntity> ew = new QueryWrapper<FriendlinkEntity>();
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

		PageUtils page = friendlinkService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, friendlink), params), params));
        return R.ok().put("data", page);
    }




    // hasAlipay:$hasAlipay




}
