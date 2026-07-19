package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.YiqianyueEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.YiqianyueVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.YiqianyueView;


/**
 * 已签约
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface YiqianyueService extends IService<YiqianyueEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YiqianyueVO> selectListVO(QueryWrapper<YiqianyueEntity> wrapper);
   	
   	YiqianyueVO selectVO(@Param("ew") QueryWrapper<YiqianyueEntity> wrapper);
   	
   	List<YiqianyueView> selectListView(QueryWrapper<YiqianyueEntity> wrapper);
   	
   	YiqianyueView selectView(@Param("ew") QueryWrapper<YiqianyueEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<YiqianyueEntity> wrapper);

   	

}

