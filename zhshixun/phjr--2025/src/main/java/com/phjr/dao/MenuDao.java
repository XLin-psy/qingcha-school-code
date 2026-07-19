package com.phjr.dao;

import com.phjr.entity.MenuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.MenuVO;
import com.phjr.entity.view.MenuView;


/**
 * 菜单
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface MenuDao extends BaseMapper<MenuEntity> {
	
	List<MenuVO> selectListVO(@Param("ew") QueryWrapper<MenuEntity> wrapper);
	
	MenuVO selectVO(@Param("ew") QueryWrapper<MenuEntity> wrapper);
	
	List<MenuView> selectListView(@Param("ew") QueryWrapper<MenuEntity> wrapper);

	List<MenuView> selectListView(Page page,@Param("ew") QueryWrapper<MenuEntity> wrapper);

	
	MenuView selectView(@Param("ew") QueryWrapper<MenuEntity> wrapper);
	

}
