package com.phjr.dao;

import com.phjr.entity.DaikuanjiluEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.DaikuanjiluVO;
import com.phjr.entity.view.DaikuanjiluView;


/**
 * 贷款记录
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface DaikuanjiluDao extends BaseMapper<DaikuanjiluEntity> {
	
	List<DaikuanjiluVO> selectListVO(@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);
	
	DaikuanjiluVO selectVO(@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);
	
	List<DaikuanjiluView> selectListView(@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);

	List<DaikuanjiluView> selectListView(Page page,@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);

	
	DaikuanjiluView selectView(@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);



}
