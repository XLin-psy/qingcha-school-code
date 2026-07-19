package com.phjr.dao;

import com.phjr.entity.DaiqianyueEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.DaiqianyueVO;
import com.phjr.entity.view.DaiqianyueView;


/**
 * 待签约
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface DaiqianyueDao extends BaseMapper<DaiqianyueEntity> {
	
	List<DaiqianyueVO> selectListVO(@Param("ew") QueryWrapper<DaiqianyueEntity> wrapper);
	
	DaiqianyueVO selectVO(@Param("ew") QueryWrapper<DaiqianyueEntity> wrapper);
	
	List<DaiqianyueView> selectListView(@Param("ew") QueryWrapper<DaiqianyueEntity> wrapper);

	List<DaiqianyueView> selectListView(Page page,@Param("ew") QueryWrapper<DaiqianyueEntity> wrapper);

	
	DaiqianyueView selectView(@Param("ew") QueryWrapper<DaiqianyueEntity> wrapper);
	

}
