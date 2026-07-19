package com.phjr.entity.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 待还款
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public class DaihaikuanModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
	
	private String daikuanqixian;
		
	/**
	 * 贷款利率
	 */
	
	private String daikuanlilv;
		
	/**
	 * 贷款金额
	 */
	
	private Double daikuanjine;
		
	/**
	 * 放款时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date fangkuanshijian;
		
	/**
	 * 企业编号
	 */
	
	private String qiyebianhao;
		
	/**
	 * 企业名称
	 */
	
	private String qiyemingcheng;
		
	/**
	 * 银行账号
	 */
	
	private String yinxingzhanghao;
		
	/**
	 * 银行名称
	 */
	
	private String yinxingmingcheng;
		
	/**
	 * 还款状态
	 */
	
	private String haikuanzhuangtai;
		
	/**
	 * 跨表用户id
	 */
	
	private Long crossuserid;
		
	/**
	 * 跨表主键id
	 */
	
	private Long crossrefid;
				
	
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
	 
	public void setDaikuanqixian(String daikuanqixian) {
		this.daikuanqixian = daikuanqixian;
	}
	
	/**
	 * 获取：贷款期限(月)
	 */
	public String getDaikuanqixian() {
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
	 * 设置：贷款金额
	 */
	 
	public void setDaikuanjine(Double daikuanjine) {
		this.daikuanjine = daikuanjine;
	}
	
	/**
	 * 获取：贷款金额
	 */
	public Double getDaikuanjine() {
		return daikuanjine;
	}
				
	
	/**
	 * 设置：放款时间
	 */
	 
	public void setFangkuanshijian(Date fangkuanshijian) {
		this.fangkuanshijian = fangkuanshijian;
	}
	
	/**
	 * 获取：放款时间
	 */
	public Date getFangkuanshijian() {
		return fangkuanshijian;
	}
				
	
	/**
	 * 设置：企业编号
	 */
	 
	public void setQiyebianhao(String qiyebianhao) {
		this.qiyebianhao = qiyebianhao;
	}
	
	/**
	 * 获取：企业编号
	 */
	public String getQiyebianhao() {
		return qiyebianhao;
	}
				
	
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
	 * 设置：还款状态
	 */
	 
	public void setHaikuanzhuangtai(String haikuanzhuangtai) {
		this.haikuanzhuangtai = haikuanzhuangtai;
	}
	
	/**
	 * 获取：还款状态
	 */
	public String getHaikuanzhuangtai() {
		return haikuanzhuangtai;
	}
				
	
	/**
	 * 设置：跨表用户id
	 */
	 
	public void setCrossuserid(Long crossuserid) {
		this.crossuserid = crossuserid;
	}
	
	/**
	 * 获取：跨表用户id
	 */
	public Long getCrossuserid() {
		return crossuserid;
	}
				
	
	/**
	 * 设置：跨表主键id
	 */
	 
	public void setCrossrefid(Long crossrefid) {
		this.crossrefid = crossrefid;
	}
	
	/**
	 * 获取：跨表主键id
	 */
	public Long getCrossrefid() {
		return crossrefid;
	}
			
}
