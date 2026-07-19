package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.DaikuanfuwuEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.DaikuanfuwuVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.DaikuanfuwuView;


/**
 * 贷款服务
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface DaikuanfuwuService extends IService<DaikuanfuwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DaikuanfuwuVO> selectListVO(QueryWrapper<DaikuanfuwuEntity> wrapper);
   	
   	DaikuanfuwuVO selectVO(@Param("ew") QueryWrapper<DaikuanfuwuEntity> wrapper);
   	
   	List<DaikuanfuwuView> selectListView(QueryWrapper<DaikuanfuwuEntity> wrapper);
   	
   	DaikuanfuwuView selectView(@Param("ew") QueryWrapper<DaikuanfuwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DaikuanfuwuEntity> wrapper);

   	

}

