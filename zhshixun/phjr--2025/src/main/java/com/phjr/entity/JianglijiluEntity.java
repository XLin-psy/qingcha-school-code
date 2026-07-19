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
 * 奖励记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
@TableName("jianglijilu")
public class JianglijiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JianglijiluEntity() {
		
	}
	
	public JianglijiluEntity(T t) {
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
	 * 企业编号
	 */
					
	private String qiyebianhao;
	
	/**
	 * 企业名称
	 */
					
	private String qiyemingcheng;
	
	/**
	 * 头像
	 */
					
	private String touxiang;
	
	/**
	 * 账户等级
	 */
					
	private String zhanghudengji;
	
	/**
	 * 奖励时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date jianglishijian;
	
	/**
	 * 奖励内容
	 */
					
	private String jianglineirong;
	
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
	 * 设置：奖励时间
	 */
	public void setJianglishijian(Date jianglishijian) {
		this.jianglishijian = jianglishijian;
	}
	/**
	 * 获取：奖励时间
	 */
	public Date getJianglishijian() {
		return jianglishijian;
	}
	/**
	 * 设置：奖励内容
	 */
	public void setJianglineirong(String jianglineirong) {
		this.jianglineirong = jianglineirong;
	}
	/**
	 * 获取：奖励内容
	 */
	public String getJianglineirong() {
		return jianglineirong;
	}
}
