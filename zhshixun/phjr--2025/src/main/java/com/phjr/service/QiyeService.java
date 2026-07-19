package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.QiyeEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.QiyeVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.QiyeView;


/**
 * 企业
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface QiyeService extends IService<QiyeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QiyeVO> selectListVO(QueryWrapper<QiyeEntity> wrapper);
   	
   	QiyeVO selectVO(@Param("ew") QueryWrapper<QiyeEntity> wrapper);
   	
   	List<QiyeView> selectListView(QueryWrapper<QiyeEntity> wrapper);
   	
   	QiyeView selectView(@Param("ew") QueryWrapper<QiyeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<QiyeEntity> wrapper);

   	

}

