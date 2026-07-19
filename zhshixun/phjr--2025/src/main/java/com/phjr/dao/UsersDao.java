package com.phjr.dao;

import com.phjr.entity.UsersEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.UsersVO;
import com.phjr.entity.view.UsersView;


/**
 * 平台管理员
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface UsersDao extends BaseMapper<UsersEntity> {
	
	List<UsersVO> selectListVO(@Param("ew") QueryWrapper<UsersEntity> wrapper);
	
	UsersVO selectVO(@Param("ew") QueryWrapper<UsersEntity> wrapper);
	
	List<UsersView> selectListView(@Param("ew") QueryWrapper<UsersEntity> wrapper);

	List<UsersView> selectListView(Page page,@Param("ew") QueryWrapper<UsersEntity> wrapper);

	
	UsersView selectView(@Param("ew") QueryWrapper<UsersEntity> wrapper);
	

}
