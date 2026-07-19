package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.FengkongshujuEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.FengkongshujuVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.FengkongshujuView;


/**
 * 风控数据
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface FengkongshujuService extends IService<FengkongshujuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FengkongshujuVO> selectListVO(QueryWrapper<FengkongshujuEntity> wrapper);
   	
   	FengkongshujuVO selectVO(@Param("ew") QueryWrapper<FengkongshujuEntity> wrapper);
   	
   	List<FengkongshujuView> selectListView(QueryWrapper<FengkongshujuEntity> wrapper);
   	
   	FengkongshujuView selectView(@Param("ew") QueryWrapper<FengkongshujuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<FengkongshujuEntity> wrapper);

   	

}

