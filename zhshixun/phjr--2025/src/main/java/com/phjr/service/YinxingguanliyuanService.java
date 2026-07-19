package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.YinxingguanliyuanEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.YinxingguanliyuanVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.YinxingguanliyuanView;


/**
 * 银行管理员
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:31
 */
public interface YinxingguanliyuanService extends IService<YinxingguanliyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YinxingguanliyuanVO> selectListVO(QueryWrapper<YinxingguanliyuanEntity> wrapper);
   	
   	YinxingguanliyuanVO selectVO(@Param("ew") QueryWrapper<YinxingguanliyuanEntity> wrapper);
   	
   	List<YinxingguanliyuanView> selectListView(QueryWrapper<YinxingguanliyuanEntity> wrapper);
   	
   	YinxingguanliyuanView selectView(@Param("ew") QueryWrapper<YinxingguanliyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<YinxingguanliyuanEntity> wrapper);

   	

}

