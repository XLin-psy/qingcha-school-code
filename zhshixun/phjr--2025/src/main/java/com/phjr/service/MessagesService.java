package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.MessagesEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.MessagesVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.MessagesView;


/**
 * 用户留言
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface MessagesService extends IService<MessagesEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MessagesVO> selectListVO(QueryWrapper<MessagesEntity> wrapper);
   	
   	MessagesVO selectVO(@Param("ew") QueryWrapper<MessagesEntity> wrapper);
   	
   	List<MessagesView> selectListView(QueryWrapper<MessagesEntity> wrapper);
   	
   	MessagesView selectView(@Param("ew") QueryWrapper<MessagesEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<MessagesEntity> wrapper);

   	

}

