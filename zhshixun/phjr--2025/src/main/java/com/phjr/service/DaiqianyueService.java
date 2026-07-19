package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.DaiqianyueEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.DaiqianyueVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.DaiqianyueView;


/**
 * 待签约
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface DaiqianyueService extends IService<DaiqianyueEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DaiqianyueVO> selectListVO(QueryWrapper<DaiqianyueEntity> wrapper);
   	
   	DaiqianyueVO selectVO(@Param("ew") QueryWrapper<DaiqianyueEntity> wrapper);
   	
   	List<DaiqianyueView> selectListView(QueryWrapper<DaiqianyueEntity> wrapper);
   	
   	DaiqianyueView selectView(@Param("ew") QueryWrapper<DaiqianyueEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DaiqianyueEntity> wrapper);

   	

}

