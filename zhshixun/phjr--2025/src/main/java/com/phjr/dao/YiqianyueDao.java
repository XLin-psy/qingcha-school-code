package com.phjr.dao;

import com.phjr.entity.YiqianyueEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.YiqianyueVO;
import com.phjr.entity.view.YiqianyueView;


/**
 * 已签约
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface YiqianyueDao extends BaseMapper<YiqianyueEntity> {
	
	List<YiqianyueVO> selectListVO(@Param("ew") QueryWrapper<YiqianyueEntity> wrapper);
	
	YiqianyueVO selectVO(@Param("ew") QueryWrapper<YiqianyueEntity> wrapper);
	
	List<YiqianyueView> selectListView(@Param("ew") QueryWrapper<YiqianyueEntity> wrapper);

	List<YiqianyueView> selectListView(Page page,@Param("ew") QueryWrapper<YiqianyueEntity> wrapper);

	
	YiqianyueView selectView(@Param("ew") QueryWrapper<YiqianyueEntity> wrapper);
	

}
