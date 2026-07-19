package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.HaikuanjiluEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.HaikuanjiluVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.HaikuanjiluView;


/**
 * 还款记录
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:33
 */
public interface HaikuanjiluService extends IService<HaikuanjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HaikuanjiluVO> selectListVO(QueryWrapper<HaikuanjiluEntity> wrapper);
   	
   	HaikuanjiluVO selectVO(@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);
   	
   	List<HaikuanjiluView> selectListView(QueryWrapper<HaikuanjiluEntity> wrapper);
   	
   	HaikuanjiluView selectView(@Param("ew") QueryWrapper<HaikuanjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<HaikuanjiluEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<HaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<HaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<HaikuanjiluEntity> wrapper);



}

