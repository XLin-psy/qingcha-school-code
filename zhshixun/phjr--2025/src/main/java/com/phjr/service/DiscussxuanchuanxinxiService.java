package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.DiscussxuanchuanxinxiEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.DiscussxuanchuanxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.DiscussxuanchuanxinxiView;


/**
 * 评论
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface DiscussxuanchuanxinxiService extends IService<DiscussxuanchuanxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussxuanchuanxinxiVO> selectListVO(QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);
   	
   	DiscussxuanchuanxinxiVO selectVO(@Param("ew") QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);
   	
   	List<DiscussxuanchuanxinxiView> selectListView(QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);
   	
   	DiscussxuanchuanxinxiView selectView(@Param("ew") QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper);

   	

}

