package com.phjr.dao;

import com.phjr.entity.YiyuqiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.YiyuqiVO;
import com.phjr.entity.view.YiyuqiView;


/**
 * 已逾期
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public interface YiyuqiDao extends BaseMapper<YiyuqiEntity> {
	
	List<YiyuqiVO> selectListVO(@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);
	
	YiyuqiVO selectVO(@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);
	
	List<YiyuqiView> selectListView(@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);

	List<YiyuqiView> selectListView(Page page,@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);

	
	YiyuqiView selectView(@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);



}
