package com.phjr.entity.view;

import com.phjr.entity.DaiqianyueEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;

import java.io.Serializable;


/**
 * 待签约
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
@TableName("daiqianyue")
public class DaiqianyueView  extends DaiqianyueEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DaiqianyueView(){
	}
 
 	public DaiqianyueView(DaiqianyueEntity daiqianyueEntity){
 	try {
			BeanUtils.copyProperties(daiqianyueEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
