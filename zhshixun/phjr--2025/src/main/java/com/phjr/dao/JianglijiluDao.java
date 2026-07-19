package com.phjr.dao;

import com.phjr.entity.JianglijiluEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.JianglijiluVO;
import com.phjr.entity.view.JianglijiluView;


/**
 * 奖励记录
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public interface JianglijiluDao extends BaseMapper<JianglijiluEntity> {
	
	List<JianglijiluVO> selectListVO(@Param("ew") QueryWrapper<JianglijiluEntity> wrapper);
	
	JianglijiluVO selectVO(@Param("ew") QueryWrapper<JianglijiluEntity> wrapper);
	
	List<JianglijiluView> selectListView(@Param("ew") QueryWrapper<JianglijiluEntity> wrapper);

	List<JianglijiluView> selectListView(Page page,@Param("ew") QueryWrapper<JianglijiluEntity> wrapper);

	
	JianglijiluView selectView(@Param("ew") QueryWrapper<JianglijiluEntity> wrapper);
	

}
