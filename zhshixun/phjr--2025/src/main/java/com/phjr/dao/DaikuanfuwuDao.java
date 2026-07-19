package com.phjr.dao;

import com.phjr.entity.DaikuanfuwuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.DaikuanfuwuVO;
import com.phjr.entity.view.DaikuanfuwuView;


/**
 * 贷款服务
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface DaikuanfuwuDao extends BaseMapper<DaikuanfuwuEntity> {
	
	List<DaikuanfuwuVO> selectListVO(@Param("ew") QueryWrapper<DaikuanfuwuEntity> wrapper);
	
	DaikuanfuwuVO selectVO(@Param("ew") QueryWrapper<DaikuanfuwuEntity> wrapper);
	
	List<DaikuanfuwuView> selectListView(@Param("ew") QueryWrapper<DaikuanfuwuEntity> wrapper);

	List<DaikuanfuwuView> selectListView(Page page,@Param("ew") QueryWrapper<DaikuanfuwuEntity> wrapper);

	
	DaikuanfuwuView selectView(@Param("ew") QueryWrapper<DaikuanfuwuEntity> wrapper);
	

}
