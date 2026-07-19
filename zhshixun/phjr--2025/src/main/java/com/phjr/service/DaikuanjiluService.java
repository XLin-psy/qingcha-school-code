package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.DaikuanjiluEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.DaikuanjiluVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.DaikuanjiluView;


/**
 * 贷款记录
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:32
 */
public interface DaikuanjiluService extends IService<DaikuanjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DaikuanjiluVO> selectListVO(QueryWrapper<DaikuanjiluEntity> wrapper);
   	
   	DaikuanjiluVO selectVO(@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);
   	
   	List<DaikuanjiluView> selectListView(QueryWrapper<DaikuanjiluEntity> wrapper);
   	
   	DaikuanjiluView selectView(@Param("ew") QueryWrapper<DaikuanjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DaikuanjiluEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<DaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<DaikuanjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<DaikuanjiluEntity> wrapper);



}

