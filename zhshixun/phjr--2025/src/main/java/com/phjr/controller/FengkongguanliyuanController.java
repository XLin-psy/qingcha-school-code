package com.phjr.controller;

import java.math.BigDecimal;
import java.util.*;
import java.lang.*;

import com.phjr.utils.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import com.phjr.service.TokenService;
import com.phjr.entity.TokenEntity;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.phjr.annotation.IgnoreAuth;

import com.phjr.entity.FengkongguanliyuanEntity;
import com.phjr.entity.view.FengkongguanliyuanView;

import com.phjr.service.FengkongguanliyuanService;

/**
 * 风控管理员
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
@RestController
@RequestMapping("/fengkongguanliyuan")
public class FengkongguanliyuanController {
    @Autowired
    private FengkongguanliyuanService fengkongguanliyuanService;







	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        FengkongguanliyuanEntity u = fengkongguanliyuanService.getOne(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", username));
        // 当用户不存在或md5方式验证密码不通过时
        if(u==null || !u.getMima().equals(EncryptUtil.md5(password))) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"fengkongguanliyuan",  "风控管理员" );
        //返回token
		return R.ok().put("token", token);
	}

    /**
     * 人脸登录
     */
    @IgnoreAuth
    @RequestMapping(value = "/faceLogin")
    public R faceLogin(String face, HttpServletRequest request) {
        //获取所有用户信息
        List<FengkongguanliyuanEntity> uList = fengkongguanliyuanService.list(new QueryWrapper<FengkongguanliyuanEntity>());
        R result = null;
        FengkongguanliyuanEntity user = null;
        for(FengkongguanliyuanEntity u : uList) {
            if (null != CommonUtil.getPropertyByFieldNames(u, "touxiang", "headportrait")) {
                // 循环将集合中的用户头像跟前端提供的头像照片做比较
                result = CommonUtil.matchFace(face, CommonUtil.getPropertyByFieldNames(u, "touxiang", "headportrait").toString().substring(7));
                // 当照片相似度大于等于80时，则认为人脸匹配成功
                if (new BigDecimal(result.get("score").toString()).compareTo(new BigDecimal(80)) == 1) {
                    user = u;
                    break;
                }
            }
        }
        //当照片未匹配到相似度高于80的用户时，认为人脸识别失败，并返回提示
        if(user==null) {
            return R.error("人脸识别失败");
        }
        // 获取登录token
		String token = tokenService.generateToken(user.getId(), user.getGuanliyuanzhanghao(),"fengkongguanliyuan", "风控管理员");
                //返回token及登录账号
        return R.ok().put("token", token).put("username", user.getGuanliyuanzhanghao());
    }


	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody FengkongguanliyuanEntity fengkongguanliyuan){
    	//ValidatorUtils.validateEntity(fengkongguanliyuan);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	FengkongguanliyuanEntity u = fengkongguanliyuanService.getOne(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", fengkongguanliyuan.getGuanliyuanzhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同管理员账号，否则返回错误信息
        if(fengkongguanliyuanService.count(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", fengkongguanliyuan.getGuanliyuanzhanghao()))>0) {
            return R.error("管理员账号已存在");
        }
		Long uId = new Date().getTime();
		fengkongguanliyuan.setId(uId);
        //设置登录密码md5方式加密
        fengkongguanliyuan.setMima(EncryptUtil.md5(fengkongguanliyuan.getMima()));
        //保存用户
        fengkongguanliyuanService.save(fengkongguanliyuan);
        return R.ok();
    }



	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}

	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        FengkongguanliyuanEntity u = fengkongguanliyuanService.getById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        FengkongguanliyuanEntity u = fengkongguanliyuanService.getOne(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456，并使用md5方式加密
        u.setMima(EncryptUtil.md5("123456"));
        fengkongguanliyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,FengkongguanliyuanEntity fengkongguanliyuan){
        QueryWrapper<FengkongguanliyuanEntity> ew = new QueryWrapper<FengkongguanliyuanEntity>();
        QueryWrapper<FengkongguanliyuanEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fengkongguanliyuan), params), params);
        List<Map> list = fengkongguanliyuanService.list(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getGuanliyuanzhanghao());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FengkongguanliyuanEntity fengkongguanliyuan,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<FengkongguanliyuanEntity> ew = new QueryWrapper<FengkongguanliyuanEntity>();


        //查询结果
		PageUtils page = fengkongguanliyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fengkongguanliyuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,FengkongguanliyuanEntity fengkongguanliyuan,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<FengkongguanliyuanEntity> ew = new QueryWrapper<FengkongguanliyuanEntity>();

        //查询结果
		PageUtils page = fengkongguanliyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fengkongguanliyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FengkongguanliyuanEntity fengkongguanliyuan){
       	QueryWrapper<FengkongguanliyuanEntity> ew = new QueryWrapper<FengkongguanliyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fengkongguanliyuan, "fengkongguanliyuan"));
        return R.ok().put("data", fengkongguanliyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FengkongguanliyuanEntity fengkongguanliyuan){
        QueryWrapper< FengkongguanliyuanEntity> ew = new QueryWrapper< FengkongguanliyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fengkongguanliyuan, "fengkongguanliyuan"));
		FengkongguanliyuanView fengkongguanliyuanView =  fengkongguanliyuanService.selectView(ew);
		return R.ok("查询风控管理员成功").put("data", fengkongguanliyuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FengkongguanliyuanEntity fengkongguanliyuan = fengkongguanliyuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fengkongguanliyuan,deSens);
        return R.ok().put("data", fengkongguanliyuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FengkongguanliyuanEntity fengkongguanliyuan = fengkongguanliyuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fengkongguanliyuan,deSens);
        return R.ok().put("data", fengkongguanliyuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody FengkongguanliyuanEntity fengkongguanliyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(fengkongguanliyuanService.count(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", fengkongguanliyuan.getGuanliyuanzhanghao()))>0) {
            return R.error("管理员账号已存在");
        }
        //ValidatorUtils.validateEntity(fengkongguanliyuan);
        //验证账号唯一性，否则返回错误信息
        FengkongguanliyuanEntity u = fengkongguanliyuanService.getOne(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", fengkongguanliyuan.getGuanliyuanzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	fengkongguanliyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		fengkongguanliyuan.setId(new Date().getTime());
        //密码使用md5方式加密
        fengkongguanliyuan.setMima(EncryptUtil.md5(fengkongguanliyuan.getMima()));
        fengkongguanliyuanService.save(fengkongguanliyuan);
        return R.ok().put("data",fengkongguanliyuan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody FengkongguanliyuanEntity fengkongguanliyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(fengkongguanliyuanService.count(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", fengkongguanliyuan.getGuanliyuanzhanghao()))>0) {
            return R.error("管理员账号已存在");
        }
        //ValidatorUtils.validateEntity(fengkongguanliyuan);
        //验证账号唯一性，否则返回错误信息
        FengkongguanliyuanEntity u = fengkongguanliyuanService.getOne(new QueryWrapper<FengkongguanliyuanEntity>().eq("guanliyuanzhanghao", fengkongguanliyuan.getGuanliyuanzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	fengkongguanliyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		fengkongguanliyuan.setId(new Date().getTime());
        //密码使用md5方式加密
        fengkongguanliyuan.setMima(EncryptUtil.md5(fengkongguanliyuan.getMima()));
        fengkongguanliyuanService.save(fengkongguanliyuan);
        return R.ok().put("data",fengkongguanliyuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody FengkongguanliyuanEntity fengkongguanliyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fengkongguanliyuan);
        //验证字段唯一性，否则返回错误信息
        if(fengkongguanliyuanService.count(new QueryWrapper<FengkongguanliyuanEntity>().ne("id", fengkongguanliyuan.getId()).eq("guanliyuanzhanghao", fengkongguanliyuan.getGuanliyuanzhanghao()))>0) {
            return R.error("管理员账号已存在");
        }
	    FengkongguanliyuanEntity fengkongguanliyuanEntity = fengkongguanliyuanService.getById(fengkongguanliyuan.getId());
        //如果密码不为空，则判断是否和输入密码一致，不一致则重新设置
        if(StringUtils.isNotBlank(fengkongguanliyuan.getMima()) && !fengkongguanliyuan.getMima().equals(fengkongguanliyuanEntity.getMima())) {
            //密码使用md5方式加密
            fengkongguanliyuan.setMima(EncryptUtil.md5(fengkongguanliyuan.getMima()));
        }
        //全部更新
        fengkongguanliyuanService.updateById(fengkongguanliyuan);
        if(null!=fengkongguanliyuan.getGuanliyuanzhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(fengkongguanliyuan.getGuanliyuanzhanghao());
            tokenService.update(tokenEntity, new UpdateWrapper<TokenEntity>().eq("userid", fengkongguanliyuan.getId()));
        }
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        fengkongguanliyuanService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
