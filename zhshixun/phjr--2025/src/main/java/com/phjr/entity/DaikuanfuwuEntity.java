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
 * 贷款服务
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
@TableName("daikuanfuwu")
public class DaikuanfuwuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public DaikuanfuwuEntity() {
		
	}
	
	public DaikuanfuwuEntity(T t) {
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
	 * 贷款项目
	 */
					
	private String daikuanxiangmu;
	
	/**
	 * 贷款图片
	 */
					
	private String daikuantupian;
	
	/**
	 * 贷款期限(月)
	 */
					
	private Integer daikuanqixian;
	
	/**
	 * 贷款利率
	 */
					
	private String daikuanlilv;
	
	/**
	 * 申请条件
	 */
					
	private String shenqingtiaojian;
	
	/**
	 * 贷款流程
	 */
					
	private String daikuanliucheng;
	
	/**
	 * 银行账号
	 */
					
	private String yinxingzhanghao;
	
	/**
	 * 银行名称
	 */
					
	private String yinxingmingcheng;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
					
	private Integer clicknum;
	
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
	 * 设置：贷款项目
	 */
	public void setDaikuanxiangmu(String daikuanxiangmu) {
		this.daikuanxiangmu = daikuanxiangmu;
	}
	/**
	 * 获取：贷款项目
	 */
	public String getDaikuanxiangmu() {
		return daikuanxiangmu;
	}
	/**
	 * 设置：贷款图片
	 */
	public void setDaikuantupian(String daikuantupian) {
		this.daikuantupian = daikuantupian;
	}
	/**
	 * 获取：贷款图片
	 */
	public String getDaikuantupian() {
		return daikuantupian;
	}
	/**
	 * 设置：贷款期限(月)
	 */
	public void setDaikuanqixian(Integer daikuanqixian) {
		this.daikuanqixian = daikuanqixian;
	}
	/**
	 * 获取：贷款期限(月)
	 */
	public Integer getDaikuanqixian() {
		return daikuanqixian;
	}
	/**
	 * 设置：贷款利率
	 */
	public void setDaikuanlilv(String daikuanlilv) {
		this.daikuanlilv = daikuanlilv;
	}
	/**
	 * 获取：贷款利率
	 */
	public String getDaikuanlilv() {
		return daikuanlilv;
	}
	/**
	 * 设置：申请条件
	 */
	public void setShenqingtiaojian(String shenqingtiaojian) {
		this.shenqingtiaojian = shenqingtiaojian;
	}
	/**
	 * 获取：申请条件
	 */
	public String getShenqingtiaojian() {
		return shenqingtiaojian;
	}
	/**
	 * 设置：贷款流程
	 */
	public void setDaikuanliucheng(String daikuanliucheng) {
		this.daikuanliucheng = daikuanliucheng;
	}
	/**
	 * 获取：贷款流程
	 */
	public String getDaikuanliucheng() {
		return daikuanliucheng;
	}
	/**
	 * 设置：银行账号
	 */
	public void setYinxingzhanghao(String yinxingzhanghao) {
		this.yinxingzhanghao = yinxingzhanghao;
	}
	/**
	 * 获取：银行账号
	 */
	public String getYinxingzhanghao() {
		return yinxingzhanghao;
	}
	/**
	 * 设置：银行名称
	 */
	public void setYinxingmingcheng(String yinxingmingcheng) {
		this.yinxingmingcheng = yinxingmingcheng;
	}
	/**
	 * 获取：银行名称
	 */
	public String getYinxingmingcheng() {
		return yinxingmingcheng;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：点击次数
	 */
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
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
