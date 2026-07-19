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
 * 待还款
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
@TableName("daihaikuan")
public class DaihaikuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public DaihaikuanEntity() {
		
	}
	
	public DaihaikuanEntity(T t) {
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
