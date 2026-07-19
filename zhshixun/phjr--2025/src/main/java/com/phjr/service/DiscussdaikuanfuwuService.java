package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.DiscussdaikuanfuwuEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.DiscussdaikuanfuwuVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.DiscussdaikuanfuwuView;


/**
 * 评论
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface DiscussdaikuanfuwuService extends IService<DiscussdaikuanfuwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussdaikuanfuwuVO> selectListVO(QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);
   	
   	DiscussdaikuanfuwuVO selectVO(@Param("ew") QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);
   	
   	List<DiscussdaikuanfuwuView> selectListView(QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);
   	
   	DiscussdaikuanfuwuView selectView(@Param("ew") QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussdaikuanfuwuEntity> wrapper);

   	

}

