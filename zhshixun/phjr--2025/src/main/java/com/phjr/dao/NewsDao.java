package com.phjr.dao;

import com.phjr.entity.NewsEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.NewsVO;
import com.phjr.entity.view.NewsView;


/**
 * 活动资讯
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public interface NewsDao extends BaseMapper<NewsEntity> {
	
	List<NewsVO> selectListVO(@Param("ew") QueryWrapper<NewsEntity> wrapper);
	
	NewsVO selectVO(@Param("ew") QueryWrapper<NewsEntity> wrapper);
	
	List<NewsView> selectListView(@Param("ew") QueryWrapper<NewsEntity> wrapper);

	List<NewsView> selectListView(Page page,@Param("ew") QueryWrapper<NewsEntity> wrapper);

	
	NewsView selectView(@Param("ew") QueryWrapper<NewsEntity> wrapper);
	

}
