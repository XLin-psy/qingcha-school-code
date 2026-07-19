package com.phjr.dao;

import com.phjr.entity.HaikuanjiluEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.HaikuanjiluVO;
import com.phjr.entity.view.HaikuanjiluView;


/**
 * 还款记录
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public interface HaikuanjiluDao extends BaseMapper<HaikuanjiluEntity> {
	
	List<HaikuanjiluVO> selectListVO(@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);
	
	HaikuanjiluVO selectVO(@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);
	
	List<HaikuanjiluView> selectListView(@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);

	List<HaikuanjiluView> selectListView(Page page,@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);

	
	HaikuanjiluView selectView(@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);



}
