package com.phjr.entity;

import java.io.Serializable;
import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;


/**
 * 企业
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
@TableName("qiye")
public class QiyeEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public QiyeEntity() {
		
	}
	
	public QiyeEntity(T t) {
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
    @TableId
	private Long id;
	/**
	 * 企业编号
	 */
					
	private String qiyebianhao;
	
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
