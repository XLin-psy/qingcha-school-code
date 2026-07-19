package com.phjr.entity;

import java.io.Serializable;
import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;


/**
 * 宣传信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
@TableName("xuanchuanxinxi")
public class XuanchuanxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XuanchuanxinxiEntity() {
		
	}
	
	public XuanchuanxinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 宣传标题
	 */
					
	private String xuanchuanbiaoti;
	
	/**
	 * 宣传时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：宣传标题
	 */
	public void setXuanchuanbiaoti(String xuanchuanbiaoti) {
		this.xuanchuanbiaoti = xuanchuanbiaoti;
	}
	/**
	 * 获取：宣传标题
	 */
	public String getXuanchuanbiaoti() {
		return xuanchuanbiaoti;
	}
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
