package com.phjr.dao;

import com.phjr.entity.DiscussxuanchuanxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.DiscussxuanchuanxinxiVO;
import com.phjr.entity.view.DiscussxuanchuanxinxiView;


/**
 * 评论
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface DiscussxuanchuanxinxiDao extends BaseMapper<DiscussxuanchuanxinxiEntity> {
	
	List<DiscussxuanchuanxinxiVO> selectListVO(@Param("ew") QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);
	
	DiscussxuanchuanxinxiVO selectVO(@Param("ew") QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);
	
	List<DiscussxuanchuanxinxiView> selectListView(@Param("ew") QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);

	List<DiscussxuanchuanxinxiView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);

	
	DiscussxuanchuanxinxiView selectView(@Param("ew") QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);
	

}
