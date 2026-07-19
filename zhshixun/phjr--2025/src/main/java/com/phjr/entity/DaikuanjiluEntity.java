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
 * 贷款记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
@TableName("daikuanjilu")
public class DaikuanjiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public DaikuanjiluEntity() {
		
	}
	
	public DaikuanjiluEntity(T t) {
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
	 * 贷款编号
	 */
					
	private String daikuanbianhao;
	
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
	 * 贷款用途
	 */
					
	private String daikuanyongtu;
	
	/**
	 * 申请材料
	 */
					
	private String shenqingcailiao;
	
	/**
	 * 贷款时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date daikuanshijian;
	
	/**
	 * 银行账号
	 */
					
	private String yinxingzhanghao;
	
	/**
	 * 银行名称
	 */
					
	private String yinxingmingcheng;
	
	/**
	 * 企业编号
	 */
					
	private String qiyebianhao;
	
	/**
	 * 企业名称
	 */
					
	private String qiyemingcheng;
	
	/**
	 * 人脸识别
	 */
					
	private String renlianshibie;
	
	/**
	 * 贷款积分
	 */
					
	private Integer daikuanjifen;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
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
	 * 设置：贷款编号
	 */
	public void setDaikuanbianhao(String daikuanbianhao) {
		this.daikuanbianhao = daikuanbianhao;
	}
	/**
	 * 获取：贷款编号
	 */
	public String getDaikuanbianhao() {
		return daikuanbianhao;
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
	 * 设置：贷款用途
	 */
	public void setDaikuanyongtu(String daikuanyongtu) {
		this.daikuanyongtu = daikuanyongtu;
	}
	/**
	 * 获取：贷款用途
	 */
	public String getDaikuanyongtu() {
		return daikuanyongtu;
	}
	/**
	 * 设置：申请材料
	 */
	public void setShenqingcailiao(String shenqingcailiao) {
		this.shenqingcailiao = shenqingcailiao;
	}
	/**
	 * 获取：申请材料
	 */
	public String getShenqingcailiao() {
		return shenqingcailiao;
	}
	/**
	 * 设置：贷款时间
	 */
	public void setDaikuanshijian(Date daikuanshijian) {
		this.daikuanshijian = daikuanshijian;
	}
	/**
	 * 获取：贷款时间
	 */
	public Date getDaikuanshijian() {
		return daikuanshijian;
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
	 * 设置：人脸识别
	 */
	public void setRenlianshibie(String renlianshibie) {
		this.renlianshibie = renlianshibie;
	}
	/**
	 * 获取：人脸识别
	 */
	public String getRenlianshibie() {
		return renlianshibie;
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
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：审核回复
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
}
