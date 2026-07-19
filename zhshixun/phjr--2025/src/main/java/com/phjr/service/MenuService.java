package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.MenuEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.MenuVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.MenuView;


/**
 * 菜单
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:35
 */
public interface MenuService extends IService<MenuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MenuVO> selectListVO(QueryWrapper<MenuEntity> wrapper);
   	
   	MenuVO selectVO(@Param("ew") QueryWrapper<MenuEntity> wrapper);
   	
   	List<MenuView> selectListView(QueryWrapper<MenuEntity> wrapper);
   	
   	MenuView selectView(@Param("ew") QueryWrapper<MenuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<MenuEntity> wrapper);

   	

}

