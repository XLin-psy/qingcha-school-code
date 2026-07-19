package com.phjr.entity.view;

import com.phjr.entity.DaikuanfuwuEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;

import java.io.Serializable;


/**
 * 贷款服务
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
@TableName("daikuanfuwu")
public class DaikuanfuwuView  extends DaikuanfuwuEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DaikuanfuwuView(){
	}
 
 	public DaikuanfuwuView(DaikuanfuwuEntity daikuanfuwuEntity){
 	try {
			BeanUtils.copyProperties(daikuanfuwuEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
