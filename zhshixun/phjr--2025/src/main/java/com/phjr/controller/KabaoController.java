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

import com.phjr.entity.KabaoEntity;
import com.phjr.entity.view.KabaoView;

import com.phjr.service.KabaoService;

import java.io.File;

import org.springframework.util.ResourceUtils;
import java.io.FileNotFoundException;

/**
 * 卡包
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
@RestController
@RequestMapping("/kabao")
public class KabaoController {
    @Autowired
    private KabaoService kabaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KabaoEntity kabao,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiye")) {
			kabao.setQiyebianhao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<KabaoEntity> ew = new QueryWrapper<KabaoEntity>();


        //查询结果
		PageUtils page = kabaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kabao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,KabaoEntity kabao,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<KabaoEntity> ew = new QueryWrapper<KabaoEntity>();

        //查询结果
		PageUtils page = kabaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kabao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KabaoEntity kabao){
       	QueryWrapper<KabaoEntity> ew = new QueryWrapper<KabaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kabao, "kabao"));
        return R.ok().put("data", kabaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KabaoEntity kabao){
        QueryWrapper< KabaoEntity> ew = new QueryWrapper< KabaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kabao, "kabao"));
		KabaoView kabaoView =  kabaoService.selectView(ew);
		return R.ok("查询卡包成功").put("data", kabaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KabaoEntity kabao = kabaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kabao,deSens);
        return R.ok().put("data", kabao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KabaoEntity kabao = kabaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kabao,deSens);
        return R.ok().put("data", kabao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KabaoEntity kabao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kabao);
        kabaoService.save(kabao);
        return R.ok().put("data",kabao.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KabaoEntity kabao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kabao);
        kabaoService.save(kabao);
        return R.ok().put("data",kabao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KabaoEntity kabao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kabao);
        //全部更新
        kabaoService.updateById(kabao);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kabaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




    /**
     * 文字识别
     */
    @RequestMapping("/baidu/ocr")
    @IgnoreAuth
    public R baiduOcr(@RequestParam("fileName") String fileName,HttpServletRequest request) {
        String ss = "";
        try {
            File path = new File(ResourceUtils.getURL("classpath:static").getPath());
            if(!path.exists()) {
                path = new File("");
            }
            File upload = new File(path.getAbsolutePath(),"/upload/");
            if(!upload.exists()) {
                upload.mkdirs();
            }
            File file = new File(upload.getAbsolutePath()+"/"+fileName);
            if(file.exists()){
                ss = BaiduUtil.generalString(file.getAbsolutePath(), false);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return R.ok().put("data", ss);
    }

}
