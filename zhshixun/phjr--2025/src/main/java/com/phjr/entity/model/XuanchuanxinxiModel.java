package com.phjr.entity.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 宣传信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public class XuanchuanxinxiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 宣传时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date xuanchuanshijian;
		
	/**
	 * 宣传内容
	 */
	
	private String xuanchuanneirong;
		
	/**
	 * 宣传图片
	 */
	
	private String xuanchuantupian;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：宣传时间
	 */
	 
	public void setXuanchuanshijian(Date xuanchuanshijian) {
		this.xuanchuanshijian = xuanchuanshijian;
	}
	
	/**
	 * 获取：宣传时间
	 */
	public Date getXuanchuanshijian() {
		return xuanchuanshijian;
	}
				
	
	/**
	 * 设置：宣传内容
	 */
	 
	public void setXuanchuanneirong(String xuanchuanneirong) {
		this.xuanchuanneirong = xuanchuanneirong;
	}
	
	/**
	 * 获取：宣传内容
	 */
	public String getXuanchuanneirong() {
		return xuanchuanneirong;
	}
				
	
	/**
	 * 设置：宣传图片
	 */
	 
	public void setXuanchuantupian(String xuanchuantupian) {
		this.xuanchuantupian = xuanchuantupian;
	}
	
	/**
	 * 获取：宣传图片
	 */
	public String getXuanchuantupian() {
		return xuanchuantupian;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
