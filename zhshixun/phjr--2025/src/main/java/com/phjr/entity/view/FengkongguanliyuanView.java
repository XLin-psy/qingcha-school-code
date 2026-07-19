package com.phjr.entity.view;

import com.phjr.entity.FengkongguanliyuanEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;

import java.io.Serializable;


/**
 * 风控管理员
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
@TableName("fengkongguanliyuan")
public class FengkongguanliyuanView  extends FengkongguanliyuanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public FengkongguanliyuanView(){
	}
 
 	public FengkongguanliyuanView(FengkongguanliyuanEntity fengkongguanliyuanEntity){
 	try {
			BeanUtils.copyProperties(fengkongguanliyuanEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
