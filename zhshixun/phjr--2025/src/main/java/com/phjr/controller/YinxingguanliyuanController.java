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

import com.phjr.entity.YinxingguanliyuanEntity;
import com.phjr.entity.view.YinxingguanliyuanView;

import com.phjr.service.YinxingguanliyuanService;

/**
 * 银行管理员
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
@RestController
@RequestMapping("/yinxingguanliyuan")
public class YinxingguanliyuanController {
    @Autowired
    private YinxingguanliyuanService yinxingguanliyuanService;

	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        YinxingguanliyuanEntity u = yinxingguanliyuanService.getOne(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", username));
        // 当用户不存在或md5方式验证密码不通过时
        if(u==null || !u.getMima().equals(EncryptUtil.md5(password))) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 如果用户是待审核状态，返回请联系管理员审核提示
        if(!"是".equals(u.getSfsh())) return R.error("账号已锁定，请联系管理员审核。");
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"yinxingguanliyuan",  "银行管理员" );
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
        List<YinxingguanliyuanEntity> uList = yinxingguanliyuanService.list(new QueryWrapper<YinxingguanliyuanEntity>());
        R result = null;
        YinxingguanliyuanEntity user = null;
        for(YinxingguanliyuanEntity u : uList) {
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
        // 如果用户是待审核状态，返回请联系管理员审核提示
        if(!"是".equals(user.getSfsh())) return R.error("账号已锁定，请联系管理员审核。");
        // 获取登录token
		String token = tokenService.generateToken(user.getId(), user.getYinxingzhanghao(),"yinxingguanliyuan", "银行管理员");
                //返回token及登录账号
        return R.ok().put("token", token).put("username", user.getYinxingzhanghao());
    }


	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody YinxingguanliyuanEntity yinxingguanliyuan){
    	//ValidatorUtils.validateEntity(yinxingguanliyuan);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	YinxingguanliyuanEntity u = yinxingguanliyuanService.getOne(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", yinxingguanliyuan.getYinxingzhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同银行账号，否则返回错误信息
        if(yinxingguanliyuanService.count(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", yinxingguanliyuan.getYinxingzhanghao()))>0) {
            return R.error("银行账号已存在");
        }
		Long uId = new Date().getTime();
		yinxingguanliyuan.setId(uId);
        //设置登录密码md5方式加密
        yinxingguanliyuan.setMima(EncryptUtil.md5(yinxingguanliyuan.getMima()));
        //保存用户
        yinxingguanliyuanService.save(yinxingguanliyuan);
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
        YinxingguanliyuanEntity u = yinxingguanliyuanService.getById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        YinxingguanliyuanEntity u = yinxingguanliyuanService.getOne(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456，并使用md5方式加密
        u.setMima(EncryptUtil.md5("123456"));
        yinxingguanliyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,YinxingguanliyuanEntity yinxingguanliyuan){
        QueryWrapper<YinxingguanliyuanEntity> ew = new QueryWrapper<YinxingguanliyuanEntity>();
        QueryWrapper<YinxingguanliyuanEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yinxingguanliyuan), params), params);
        List<Map> list = yinxingguanliyuanService.list(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getYinxingzhanghao());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YinxingguanliyuanEntity yinxingguanliyuan,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<YinxingguanliyuanEntity> ew = new QueryWrapper<YinxingguanliyuanEntity>();


        //查询结果
		PageUtils page = yinxingguanliyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yinxingguanliyuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YinxingguanliyuanEntity yinxingguanliyuan,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<YinxingguanliyuanEntity> ew = new QueryWrapper<YinxingguanliyuanEntity>();

        //查询结果
		PageUtils page = yinxingguanliyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yinxingguanliyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YinxingguanliyuanEntity yinxingguanliyuan){
       	QueryWrapper<YinxingguanliyuanEntity> ew = new QueryWrapper<YinxingguanliyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yinxingguanliyuan, "yinxingguanliyuan"));
        return R.ok().put("data", yinxingguanliyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YinxingguanliyuanEntity yinxingguanliyuan){
        QueryWrapper< YinxingguanliyuanEntity> ew = new QueryWrapper< YinxingguanliyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yinxingguanliyuan, "yinxingguanliyuan"));
		YinxingguanliyuanView yinxingguanliyuanView =  yinxingguanliyuanService.selectView(ew);
		return R.ok("查询银行管理员成功").put("data", yinxingguanliyuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YinxingguanliyuanEntity yinxingguanliyuan = yinxingguanliyuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yinxingguanliyuan,deSens);
        return R.ok().put("data", yinxingguanliyuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YinxingguanliyuanEntity yinxingguanliyuan = yinxingguanliyuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yinxingguanliyuan,deSens);
        return R.ok().put("data", yinxingguanliyuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YinxingguanliyuanEntity yinxingguanliyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(yinxingguanliyuanService.count(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", yinxingguanliyuan.getYinxingzhanghao()))>0) {
            return R.error("银行账号已存在");
        }
        //ValidatorUtils.validateEntity(yinxingguanliyuan);
        //验证账号唯一性，否则返回错误信息
        YinxingguanliyuanEntity u = yinxingguanliyuanService.getOne(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", yinxingguanliyuan.getYinxingzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	yinxingguanliyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		yinxingguanliyuan.setId(new Date().getTime());
        //密码使用md5方式加密
        yinxingguanliyuan.setMima(EncryptUtil.md5(yinxingguanliyuan.getMima()));
        yinxingguanliyuanService.save(yinxingguanliyuan);
        return R.ok().put("data",yinxingguanliyuan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YinxingguanliyuanEntity yinxingguanliyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(yinxingguanliyuanService.count(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", yinxingguanliyuan.getYinxingzhanghao()))>0) {
            return R.error("银行账号已存在");
        }
        //ValidatorUtils.validateEntity(yinxingguanliyuan);
        //验证账号唯一性，否则返回错误信息
        YinxingguanliyuanEntity u = yinxingguanliyuanService.getOne(new QueryWrapper<YinxingguanliyuanEntity>().eq("yinxingzhanghao", yinxingguanliyuan.getYinxingzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	yinxingguanliyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		yinxingguanliyuan.setId(new Date().getTime());
        //密码使用md5方式加密
        yinxingguanliyuan.setMima(EncryptUtil.md5(yinxingguanliyuan.getMima()));
        yinxingguanliyuanService.save(yinxingguanliyuan);
        return R.ok().put("data",yinxingguanliyuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YinxingguanliyuanEntity yinxingguanliyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yinxingguanliyuan);
        //验证字段唯一性，否则返回错误信息
        if(yinxingguanliyuanService.count(new QueryWrapper<YinxingguanliyuanEntity>().ne("id", yinxingguanliyuan.getId()).eq("yinxingzhanghao", yinxingguanliyuan.getYinxingzhanghao()))>0) {
            return R.error("银行账号已存在");
        }
	    YinxingguanliyuanEntity yinxingguanliyuanEntity = yinxingguanliyuanService.getById(yinxingguanliyuan.getId());
        //如果密码不为空，则判断是否和输入密码一致，不一致则重新设置
        if(StringUtils.isNotBlank(yinxingguanliyuan.getMima()) && !yinxingguanliyuan.getMima().equals(yinxingguanliyuanEntity.getMima())) {
            //密码使用md5方式加密
            yinxingguanliyuan.setMima(EncryptUtil.md5(yinxingguanliyuan.getMima()));
        }
        //全部更新
        yinxingguanliyuanService.updateById(yinxingguanliyuan);
        if(null!=yinxingguanliyuan.getYinxingzhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(yinxingguanliyuan.getYinxingzhanghao());
            tokenService.update(tokenEntity, new UpdateWrapper<TokenEntity>().eq("userid", yinxingguanliyuan.getId()));
        }
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<YinxingguanliyuanEntity> list = new ArrayList<YinxingguanliyuanEntity>();
        for(Long id : ids) {
            YinxingguanliyuanEntity yinxingguanliyuan = yinxingguanliyuanService.getById(id);
            yinxingguanliyuan.setSfsh(sfsh);
            yinxingguanliyuan.setShhf(shhf);
            list.add(yinxingguanliyuan);
        }
        yinxingguanliyuanService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yinxingguanliyuanService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
