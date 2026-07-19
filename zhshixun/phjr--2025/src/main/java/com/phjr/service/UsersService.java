package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.UsersEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.UsersVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.UsersView;


/**
 * 平台管理员
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface UsersService extends IService<UsersEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<UsersVO> selectListVO(QueryWrapper<UsersEntity> wrapper);
   	
   	UsersVO selectVO(@Param("ew") QueryWrapper<UsersEntity> wrapper);
   	
   	List<UsersView> selectListView(QueryWrapper<UsersEntity> wrapper);
   	
   	UsersView selectView(@Param("ew") QueryWrapper<UsersEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<UsersEntity> wrapper);

   	

}

