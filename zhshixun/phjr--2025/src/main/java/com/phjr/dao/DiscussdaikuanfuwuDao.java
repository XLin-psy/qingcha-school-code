package com.phjr.dao;

import com.phjr.entity.DiscussdaikuanfuwuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.DiscussdaikuanfuwuVO;
import com.phjr.entity.view.DiscussdaikuanfuwuView;


/**
 * 评论
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface DiscussdaikuanfuwuDao extends BaseMapper<DiscussdaikuanfuwuEntity> {
	
	List<DiscussdaikuanfuwuVO> selectListVO(@Param("ew") QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);
	
	DiscussdaikuanfuwuVO selectVO(@Param("ew") QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);
	
	List<DiscussdaikuanfuwuView> selectListView(@Param("ew") QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);

	List<DiscussdaikuanfuwuView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);

	
	DiscussdaikuanfuwuView selectView(@Param("ew") QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);
	

}
