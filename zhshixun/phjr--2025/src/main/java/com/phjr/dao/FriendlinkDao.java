package com.phjr.dao;

import com.phjr.entity.FriendlinkEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.phjr.entity.vo.FriendlinkVO;
import com.phjr.entity.view.FriendlinkView;


/**
 * 友情链接
 * 
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public interface FriendlinkDao extends BaseMapper<FriendlinkEntity> {
	
	List<FriendlinkVO> selectListVO(@Param("ew") QueryWrapper<FriendlinkEntity> wrapper);
	
	FriendlinkVO selectVO(@Param("ew") QueryWrapper<FriendlinkEntity> wrapper);
	
	List<FriendlinkView> selectListView(@Param("ew") QueryWrapper<FriendlinkEntity> wrapper);

	List<FriendlinkView> selectListView(Page page,@Param("ew") QueryWrapper<FriendlinkEntity> wrapper);

	
	FriendlinkView selectView(@Param("ew") QueryWrapper<FriendlinkEntity> wrapper);
	

}
