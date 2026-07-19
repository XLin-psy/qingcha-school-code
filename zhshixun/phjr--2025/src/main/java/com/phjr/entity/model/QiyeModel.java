package com.phjr.entity.model;

import java.io.Serializable;
 

/**
 * 企业
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public class QiyeModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 密码
	 */
	
	private String mima;
		
	/**
	 * 企业名称
	 */
	
	private String qiyemingcheng;
		
	/**
	 * 企业地址
	 */
	
	private String qiyedizhi;
		
	/**
	 * 法人姓名
	 */
	
	private String farenxingming;
		
	/**
	 * 联系方式
	 */
	
	private String lianxifangshi;
		
	/**
	 * 身份证号
	 */
	
	private String shenfenzhenghao;
		
	/**
	 * 身份证照
	 */
	
	private String shenfenzhengzhao;
		
	/**
	 * 营业执照
	 */
	
	private String yingyezhizhao;
		
	/**
	 * 贷款积分
	 */
	
	private Integer daikuanjifen;
		
	/**
	 * 账户等级
	 */
	
	private String zhanghudengji;
		
	/**
	 * 平台信用
	 */
	
	private String pingtaixinyong;
		
	/**
	 * 头像
	 */
	
	private String touxiang;
				
	
	/**
	 * 设置：密码
	 */
	 
	public void setMima(String mima) {
		this.mima = mima;
	}
	
	/**
	 * 获取：密码
	 */
	public String getMima() {
		return mima;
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
	 * 设置：企业地址
	 */
	 
	public void setQiyedizhi(String qiyedizhi) {
		this.qiyedizhi = qiyedizhi;
	}
	
	/**
	 * 获取：企业地址
	 */
	public String getQiyedizhi() {
		return qiyedizhi;
	}
				
	
	/**
	 * 设置：法人姓名
	 */
	 
	public void setFarenxingming(String farenxingming) {
		this.farenxingming = farenxingming;
	}
	
	/**
	 * 获取：法人姓名
	 */
	public String getFarenxingming() {
		return farenxingming;
	}
				
	
	/**
	 * 设置：联系方式
	 */
	 
	public void setLianxifangshi(String lianxifangshi) {
		this.lianxifangshi = lianxifangshi;
	}
	
	/**
	 * 获取：联系方式
	 */
	public String getLianxifangshi() {
		return lianxifangshi;
	}
				
	
	/**
	 * 设置：身份证号
	 */
	 
	public void setShenfenzhenghao(String shenfenzhenghao) {
		this.shenfenzhenghao = shenfenzhenghao;
	}
	
	/**
	 * 获取：身份证号
	 */
	public String getShenfenzhenghao() {
		return shenfenzhenghao;
	}
				
	
	/**
	 * 设置：身份证照
	 */
	 
	public void setShenfenzhengzhao(String shenfenzhengzhao) {
		this.shenfenzhengzhao = shenfenzhengzhao;
	}
	
	/**
	 * 获取：身份证照
	 */
	public String getShenfenzhengzhao() {
		return shenfenzhengzhao;
	}
				
	
	/**
	 * 设置：营业执照
	 */
	 
	public void setYingyezhizhao(String yingyezhizhao) {
		this.yingyezhizhao = yingyezhizhao;
	}
	
	/**
	 * 获取：营业执照
	 */
	public String getYingyezhizhao() {
		return yingyezhizhao;
	}
				
	
	/**
	 * 设置：贷款积分
	 */
	 
	public void setDaikuanjifen(Integer daikuanjifen) {
		this.daikuanjifen = daikuanjifen;
	}
	
	/**
	 * 获取：贷款积分
	 */
	public Integer getDaikuanjifen() {
		return daikuanjifen;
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
	 * 设置：平台信用
	 */
	 
	public void setPingtaixinyong(String pingtaixinyong) {
		this.pingtaixinyong = pingtaixinyong;
	}
	
	/**
	 * 获取：平台信用
	 */
	public String getPingtaixinyong() {
		return pingtaixinyong;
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
			
}
