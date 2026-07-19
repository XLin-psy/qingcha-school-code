package com.phjr.controller;

import java.util.*;
import java.lang.*;

import com.phjr.utils.*;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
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

import com.phjr.entity.DaikuanfuwuEntity;
import com.phjr.entity.view.DaikuanfuwuView;

import com.phjr.service.DaikuanfuwuService;

import com.phjr.service.StoreupService;

/**
 * 贷款服务
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
@RestController
@RequestMapping("/daikuanfuwu")
public class DaikuanfuwuController {
    @Autowired
    private DaikuanfuwuService daikuanfuwuService;

    @Autowired
    private StoreupService storeupService;
    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DaikuanfuwuEntity daikuanfuwu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yinxingguanliyuan")) {
			daikuanfuwu.setYinxingzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<DaikuanfuwuEntity> ew = new QueryWrapper<DaikuanfuwuEntity>();

        //查询结果
		PageUtils page = daikuanfuwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, daikuanfuwu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DaikuanfuwuEntity daikuanfuwu,
                @RequestParam(required = false) Double daikuanqixianstart,
                @RequestParam(required = false) Double daikuanqixianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimeend,
                @RequestParam(required = false) Double clicknumstart,
                @RequestParam(required = false) Double clicknumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DaikuanfuwuEntity> ew = new QueryWrapper<DaikuanfuwuEntity>();
        if(daikuanqixianstart!=null) ew.ge("daikuanqixian", daikuanqixianstart);
        if(daikuanqixianend!=null) ew.le("daikuanqixian", daikuanqixianend);
        if(clicktimestart!=null) ew.ge("clicktime", clicktimestart);
        if(clicktimeend!=null) ew.le("clicktime", clicktimeend);
        if(clicknumstart!=null) ew.ge("clicknum", clicknumstart);
        if(clicknumend!=null) ew.le("clicknum", clicknumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = daikuanfuwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, daikuanfuwu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DaikuanfuwuEntity daikuanfuwu){
       	QueryWrapper<DaikuanfuwuEntity> ew = new QueryWrapper<DaikuanfuwuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( daikuanfuwu, "daikuanfuwu"));
        return R.ok().put("data", daikuanfuwuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DaikuanfuwuEntity daikuanfuwu){
        QueryWrapper< DaikuanfuwuEntity> ew = new QueryWrapper< DaikuanfuwuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( daikuanfuwu, "daikuanfuwu"));
		DaikuanfuwuView daikuanfuwuView =  daikuanfuwuService.selectView(ew);
		return R.ok("查询贷款服务成功").put("data", daikuanfuwuView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DaikuanfuwuEntity daikuanfuwu = daikuanfuwuService.getById(id);
        if(null==daikuanfuwu.getClicknum()){
            daikuanfuwu.setClicknum(0);
        }
		daikuanfuwu.setClicknum(daikuanfuwu.getClicknum()+1);
		daikuanfuwu.setClicktime(new Date());
		daikuanfuwuService.updateById(daikuanfuwu);
        daikuanfuwu = daikuanfuwuService.selectView(new QueryWrapper<DaikuanfuwuEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(daikuanfuwu,deSens);
        return R.ok().put("data", daikuanfuwu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DaikuanfuwuEntity daikuanfuwu = daikuanfuwuService.getById(id);
        if(null==daikuanfuwu.getClicknum()){
            daikuanfuwu.setClicknum(0);
        }
		daikuanfuwu.setClicknum(daikuanfuwu.getClicknum()+1);
		daikuanfuwu.setClicktime(new Date());
		daikuanfuwuService.updateById(daikuanfuwu);
        daikuanfuwu = daikuanfuwuService.selectView(new QueryWrapper<DaikuanfuwuEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(daikuanfuwu,deSens);
        return R.ok().put("data", daikuanfuwu);
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DaikuanfuwuEntity daikuanfuwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daikuanfuwu);
        daikuanfuwuService.save(daikuanfuwu);
        return R.ok().put("data",daikuanfuwu.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DaikuanfuwuEntity daikuanfuwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daikuanfuwu);
        daikuanfuwuService.save(daikuanfuwu);
        return R.ok().put("data",daikuanfuwu.getId());
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DaikuanfuwuEntity daikuanfuwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(daikuanfuwu);
        //全部更新
        daikuanfuwuService.updateById(daikuanfuwu);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        daikuanfuwuService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DaikuanfuwuEntity daikuanfuwu, HttpServletRequest request,String pre){
        QueryWrapper<DaikuanfuwuEntity> ew = new QueryWrapper<DaikuanfuwuEntity>();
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
		params.put("sort", "clicknum");
        params.put("order", "desc");

		PageUtils page = daikuanfuwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, daikuanfuwu), params), params));
        return R.ok().put("data", page);
    }
    // hasAlipay:否
}
