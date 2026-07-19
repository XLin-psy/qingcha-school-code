package com.phjr.dao;

import com.phjr.entity.FengkongshujuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.FengkongshujuVO;
import com.phjr.entity.view.FengkongshujuView;


/**
 * 风控数据
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface FengkongshujuDao extends BaseMapper<FengkongshujuEntity> {
	
	List<FengkongshujuVO> selectListVO(@Param("ew") QueryWrapper<FengkongshujuEntity> wrapper);
	
	FengkongshujuVO selectVO(@Param("ew") QueryWrapper<FengkongshujuEntity> wrapper);
	
	List<FengkongshujuView> selectListView(@Param("ew") QueryWrapper<FengkongshujuEntity> wrapper);

	List<FengkongshujuView> selectListView(Page page,@Param("ew") QueryWrapper<FengkongshujuEntity> wrapper);

	
	FengkongshujuView selectView(@Param("ew") QueryWrapper<FengkongshujuEntity> wrapper);
	

}
