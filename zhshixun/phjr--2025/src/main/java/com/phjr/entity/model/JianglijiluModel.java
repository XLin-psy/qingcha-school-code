package com.phjr.entity.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 奖励记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public class JianglijiluModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 企业名称
	 */
	
	private String qiyemingcheng;
		
	/**
	 * 头像
	 */
	
	private String touxiang;
		
	/**
	 * 账户等级
	 */
	
	private String zhanghudengji;
		
	/**
	 * 奖励时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jianglishijian;
		
	/**
	 * 奖励内容
	 */
	
	private String jianglineirong;
				
	
	/**
	 * 设置：企业名称
	 */
	 
	public void setQiyemingcheng(String qiyemingcheng) {
		this.qiyemingcheng = qiyemingcheng;
	}
	
	/**
	 * 获取：企业名称
	 */
	public String getQiyemingcheng() {
		return qiyemingcheng;
	}
				
	
	/**
	 * 设置：头像
	 */
	 
	public void setTouxiang(String touxiang) {
		this.touxiang = touxiang;
	}
	
	/**
	 * 获取：头像
	 */
	public String getTouxiang() {
		return touxiang;
	}
				
	
	/**
	 * 设置：账户等级
	 */
	 
	public void setZhanghudengji(String zhanghudengji) {
		this.zhanghudengji = zhanghudengji;
	}
	
	/**
	 * 获取：账户等级
	 */
	public String getZhanghudengji() {
		return zhanghudengji;
	}
				
	
	/**
	 * 设置：奖励时间
	 */
	 
	public void setJianglishijian(Date jianglishijian) {
		this.jianglishijian = jianglishijian;
	}
	
	/**
	 * 获取：奖励时间
	 */
	public Date getJianglishijian() {
		return jianglishijian;
	}
				
	
	/**
	 * 设置：奖励内容
	 */
	 
	public void setJianglineirong(String jianglineirong) {
		this.jianglineirong = jianglineirong;
	}
	
	/**
	 * 获取：奖励内容
	 */
	public String getJianglineirong() {
		return jianglineirong;
	}
			
}
