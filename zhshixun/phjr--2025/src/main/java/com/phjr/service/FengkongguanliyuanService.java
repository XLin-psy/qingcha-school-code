package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.FengkongguanliyuanEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.FengkongguanliyuanVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.FengkongguanliyuanView;


/**
 * 风控管理员
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface FengkongguanliyuanService extends IService<FengkongguanliyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FengkongguanliyuanVO> selectListVO(QueryWrapper<FengkongguanliyuanEntity> wrapper);
   	
   	FengkongguanliyuanVO selectVO(@Param("ew") QueryWrapper<FengkongguanliyuanEntity> wrapper);
   	
   	List<FengkongguanliyuanView> selectListView(QueryWrapper<FengkongguanliyuanEntity> wrapper);
   	
   	FengkongguanliyuanView selectView(@Param("ew") QueryWrapper<FengkongguanliyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<FengkongguanliyuanEntity> wrapper);

   	

}

