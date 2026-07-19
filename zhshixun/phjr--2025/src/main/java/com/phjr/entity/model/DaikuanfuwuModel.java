package com.phjr.entity.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 贷款服务
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public class DaikuanfuwuModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
