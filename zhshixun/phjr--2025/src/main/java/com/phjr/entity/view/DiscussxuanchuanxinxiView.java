package com.phjr.entity.view;

import com.phjr.entity.DiscussxuanchuanxinxiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;

import java.io.Serializable;


/**
 * 评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
@TableName("discussxuanchuanxinxi")
public class DiscussxuanchuanxinxiView  extends DiscussxuanchuanxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussxuanchuanxinxiView(){
	}
 
 	public DiscussxuanchuanxinxiView(DiscussxuanchuanxinxiEntity discussxuanchuanxinxiEntity){
 	try {
			BeanUtils.copyProperties(discussxuanchuanxinxiEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
