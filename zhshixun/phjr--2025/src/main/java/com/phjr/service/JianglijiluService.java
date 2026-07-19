package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.JianglijiluEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.JianglijiluVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.JianglijiluView;


/**
 * 奖励记录
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public interface JianglijiluService extends IService<JianglijiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JianglijiluVO> selectListVO(QueryWrapper<JianglijiluEntity> wrapper);
   	
   	JianglijiluVO selectVO(@Param("ew") QueryWrapper<JianglijiluEntity> wrapper);
   	
   	List<JianglijiluView> selectListView(QueryWrapper<JianglijiluEntity> wrapper);
   	
   	JianglijiluView selectView(@Param("ew") QueryWrapper<JianglijiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<JianglijiluEntity> wrapper);

   	

}

