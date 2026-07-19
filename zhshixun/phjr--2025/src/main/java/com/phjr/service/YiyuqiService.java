package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.YiyuqiEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.YiyuqiVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.YiyuqiView;


/**
 * 已逾期
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public interface YiyuqiService extends IService<YiyuqiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YiyuqiVO> selectListVO(QueryWrapper<YiyuqiEntity> wrapper);
   	
   	YiyuqiVO selectVO(@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);
   	
   	List<YiyuqiView> selectListView(QueryWrapper<YiyuqiEntity> wrapper);
   	
   	YiyuqiView selectView(@Param("ew") QueryWrapper<YiyuqiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<YiyuqiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<YiyuqiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<YiyuqiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<YiyuqiEntity> wrapper);



}

