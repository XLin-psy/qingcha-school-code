package com.phjr.dao;

import com.phjr.entity.DiscussnewsEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.DiscussnewsVO;
import com.phjr.entity.view.DiscussnewsView;


/**
 * 活动资讯评论
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:36
 */
public interface DiscussnewsDao extends BaseMapper<DiscussnewsEntity> {
	
	List<DiscussnewsVO> selectListVO(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
	
	DiscussnewsVO selectVO(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
	
	List<DiscussnewsView> selectListView(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);

	List<DiscussnewsView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);

	
	DiscussnewsView selectView(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
	

}
