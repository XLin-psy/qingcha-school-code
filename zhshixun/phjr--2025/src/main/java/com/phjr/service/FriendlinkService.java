package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.FriendlinkEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.FriendlinkVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.FriendlinkView;


/**
 * 友情链接
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public interface FriendlinkService extends IService<FriendlinkEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FriendlinkVO> selectListVO(QueryWrapper<FriendlinkEntity> wrapper);
   	
   	FriendlinkVO selectVO(@Param("ew") QueryWrapper<FriendlinkEntity> wrapper);
   	
   	List<FriendlinkView> selectListView(QueryWrapper<FriendlinkEntity> wrapper);
   	
   	FriendlinkView selectView(@Param("ew") QueryWrapper<FriendlinkEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<FriendlinkEntity> wrapper);

   	

}

