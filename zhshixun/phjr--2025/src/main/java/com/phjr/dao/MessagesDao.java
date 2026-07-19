package com.phjr.dao;

import com.phjr.entity.MessagesEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.MessagesVO;
import com.phjr.entity.view.MessagesView;


/**
 * 用户留言
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface MessagesDao extends BaseMapper<MessagesEntity> {
	
	List<MessagesVO> selectListVO(@Param("ew") QueryWrapper<MessagesEntity> wrapper);
	
	MessagesVO selectVO(@Param("ew") QueryWrapper<MessagesEntity> wrapper);
	
	List<MessagesView> selectListView(@Param("ew") QueryWrapper<MessagesEntity> wrapper);

	List<MessagesView> selectListView(Page page,@Param("ew") QueryWrapper<MessagesEntity> wrapper);

	
	MessagesView selectView(@Param("ew") QueryWrapper<MessagesEntity> wrapper);
	

}
