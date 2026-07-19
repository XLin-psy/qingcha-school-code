package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.DiscussnewsEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.DiscussnewsVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.DiscussnewsView;


/**
 * 活动资讯评论
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:36
 */
public interface DiscussnewsService extends IService<DiscussnewsEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussnewsVO> selectListVO(QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	DiscussnewsVO selectVO(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	List<DiscussnewsView> selectListView(QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	DiscussnewsView selectView(@Param("ew") QueryWrapper<DiscussnewsEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussnewsEntity> wrapper);

   	

}

