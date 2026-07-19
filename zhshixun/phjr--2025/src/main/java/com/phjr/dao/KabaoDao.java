package com.phjr.dao;

import com.phjr.entity.KabaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.KabaoVO;
import com.phjr.entity.view.KabaoView;


/**
 * 卡包
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public interface KabaoDao extends BaseMapper<KabaoEntity> {
	
	List<KabaoVO> selectListVO(@Param("ew") QueryWrapper<KabaoEntity> wrapper);
	
	KabaoVO selectVO(@Param("ew") QueryWrapper<KabaoEntity> wrapper);
	
	List<KabaoView> selectListView(@Param("ew") QueryWrapper<KabaoEntity> wrapper);

	List<KabaoView> selectListView(Page page,@Param("ew") QueryWrapper<KabaoEntity> wrapper);

	
	KabaoView selectView(@Param("ew") QueryWrapper<KabaoEntity> wrapper);
	

}
