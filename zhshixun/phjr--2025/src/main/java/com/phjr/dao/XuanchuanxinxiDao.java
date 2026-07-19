package com.phjr.dao;

import com.phjr.entity.XuanchuanxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.XuanchuanxinxiVO;
import com.phjr.entity.view.XuanchuanxinxiView;


/**
 * 宣传信息
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public interface XuanchuanxinxiDao extends BaseMapper<XuanchuanxinxiEntity> {
	
	List<XuanchuanxinxiVO> selectListVO(@Param("ew") QueryWrapper<XuanchuanxinxiEntity> wrapper);
	
	XuanchuanxinxiVO selectVO(@Param("ew") QueryWrapper<XuanchuanxinxiEntity> wrapper);
	
	List<XuanchuanxinxiView> selectListView(@Param("ew") QueryWrapper<XuanchuanxinxiEntity> wrapper);

	List<XuanchuanxinxiView> selectListView(Page page,@Param("ew") QueryWrapper<XuanchuanxinxiEntity> wrapper);

	
	XuanchuanxinxiView selectView(@Param("ew") QueryWrapper<XuanchuanxinxiEntity> wrapper);
	

}
