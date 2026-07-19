package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.KabaoEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.KabaoVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.KabaoView;


/**
 * 卡包
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public interface KabaoService extends IService<KabaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KabaoVO> selectListVO(QueryWrapper<KabaoEntity> wrapper);
   	
   	KabaoVO selectVO(@Param("ew") QueryWrapper<KabaoEntity> wrapper);
   	
   	List<KabaoView> selectListView(QueryWrapper<KabaoEntity> wrapper);
   	
   	KabaoView selectView(@Param("ew") QueryWrapper<KabaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<KabaoEntity> wrapper);

   	

}

