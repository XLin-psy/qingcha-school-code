package com.phjr.dao;

import com.phjr.entity.QiyeEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.QiyeVO;
import com.phjr.entity.view.QiyeView;


/**
 * 企业
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface QiyeDao extends BaseMapper<QiyeEntity> {
	
	List<QiyeVO> selectListVO(@Param("ew") QueryWrapper<QiyeEntity> wrapper);
	
	QiyeVO selectVO(@Param("ew") QueryWrapper<QiyeEntity> wrapper);
	
	List<QiyeView> selectListView(@Param("ew") QueryWrapper<QiyeEntity> wrapper);

	List<QiyeView> selectListView(Page page,@Param("ew") QueryWrapper<QiyeEntity> wrapper);

	
	QiyeView selectView(@Param("ew") QueryWrapper<QiyeEntity> wrapper);
	

}
