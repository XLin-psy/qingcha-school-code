package com.phjr.entity.model;

import java.io.Serializable;
 

/**
 * 卡包
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public class KabaoModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 银行卡号
	 */
	
	private String yinxingkahao;
		
	/**
	 * 银行卡照
	 */
	
	private String yinxingkazhao;
		
	/**
	 * 企业编号
	 */
	
	private String qiyebianhao;
		
	/**
	 * 企业名称
	 */
	
	private String qiyemingcheng;
				
	
	/**
	 * 设置：银行卡号
	 */
	 
	public void setYinxingkahao(String yinxingkahao) {
		this.yinxingkahao = yinxingkahao;
	}
	
	/**
	 * 获取：银行卡号
	 */
	public String getYinxingkahao() {
		return yinxingkahao;
	}
				
	
	/**
	 * 设置：银行卡照
	 */
	 
	public void setYinxingkazhao(String yinxingkazhao) {
		this.yinxingkazhao = yinxingkazhao;
	}
	
	/**
	 * 获取：银行卡照
	 */
	public String getYinxingkazhao() {
		return yinxingkazhao;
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
			
}
