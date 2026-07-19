package com.phjr.dao;

import com.phjr.entity.FengkongguanliyuanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.FengkongguanliyuanVO;
import com.phjr.entity.view.FengkongguanliyuanView;


/**
 * 风控管理员
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface FengkongguanliyuanDao extends BaseMapper<FengkongguanliyuanEntity> {
	
	List<FengkongguanliyuanVO> selectListVO(@Param("ew") QueryWrapper<FengkongguanliyuanEntity> wrapper);
	
	FengkongguanliyuanVO selectVO(@Param("ew") QueryWrapper<FengkongguanliyuanEntity> wrapper);
	
	List<FengkongguanliyuanView> selectListView(@Param("ew") QueryWrapper<FengkongguanliyuanEntity> wrapper);

	List<FengkongguanliyuanView> selectListView(Page page,@Param("ew") QueryWrapper<FengkongguanliyuanEntity> wrapper);

	
	FengkongguanliyuanView selectView(@Param("ew") QueryWrapper<FengkongguanliyuanEntity> wrapper);
	

}
