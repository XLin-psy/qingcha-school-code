package com.phjr.entity.model;

import java.io.Serializable;
 

/**
 * 风控数据
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public class FengkongshujuModel  implements Serializable {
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
	
	private Integer daikuanqixian;
		
	/**
	 * 贷款利率
	 */
	
	private String daikuanlilv;
		
	/**
	 * 贷款金额
	 */
	
	private Double daikuanjine;
		
	/**
	 * 抵押价值
	 */
	
	private Double diyajiazhi;
		
	/**
	 * 月最小值
	 */
	
	private Double yuezuixiaozhi;
		
	/**
	 * 总负债值
	 */
	
	private Double zongfuzhaizhi;
		
	/**
	 * 额度值
	 */
	
	private Double eduzhi;
		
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
	 * 设置：抵押价值
	 */
	 
	public void setDiyajiazhi(Double diyajiazhi) {
		this.diyajiazhi = diyajiazhi;
	}
	
	/**
	 * 获取：抵押价值
	 */
	public Double getDiyajiazhi() {
		return diyajiazhi;
	}
				
	
	/**
	 * 设置：月最小值
	 */
	 
	public void setYuezuixiaozhi(Double yuezuixiaozhi) {
		this.yuezuixiaozhi = yuezuixiaozhi;
	}
	
	/**
	 * 获取：月最小值
	 */
	public Double getYuezuixiaozhi() {
		return yuezuixiaozhi;
	}
				
	
	/**
	 * 设置：总负债值
	 */
	 
	public void setZongfuzhaizhi(Double zongfuzhaizhi) {
		this.zongfuzhaizhi = zongfuzhaizhi;
	}
	
	/**
	 * 获取：总负债值
	 */
	public Double getZongfuzhaizhi() {
		return zongfuzhaizhi;
	}
				
	
	/**
	 * 设置：额度值
	 */
	 
	public void setEduzhi(Double eduzhi) {
		this.eduzhi = eduzhi;
	}
	
	/**
	 * 获取：额度值
	 */
	public Double getEduzhi() {
		return eduzhi;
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
			
}
