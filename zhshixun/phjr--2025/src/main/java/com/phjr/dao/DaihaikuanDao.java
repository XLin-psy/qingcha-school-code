package com.phjr.dao;

import com.phjr.entity.DaihaikuanEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.DaihaikuanVO;
import com.phjr.entity.view.DaihaikuanView;


/**
 * 待还款
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public interface DaihaikuanDao extends BaseMapper<DaihaikuanEntity> {
	
	List<DaihaikuanVO> selectListVO(@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);
	
	DaihaikuanVO selectVO(@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);
	
	List<DaihaikuanView> selectListView(@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);

	List<DaihaikuanView> selectListView(Page page,@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);

	
	DaihaikuanView selectView(@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<DaihaikuanEntity> wrapper);



}
