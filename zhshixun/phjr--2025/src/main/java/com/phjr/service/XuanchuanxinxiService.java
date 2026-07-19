package com.phjr.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.phjr.utils.PageUtils;
import com.phjr.entity.XuanchuanxinxiEntity;
import java.util.List;
import java.util.Map;
import com.phjr.entity.vo.XuanchuanxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.phjr.entity.view.XuanchuanxinxiView;


/**
 * 宣传信息
 *
 * @author 
 * @email 
 * @date 2025-11-27 22:08:34
 */
public interface XuanchuanxinxiService extends IService<XuanchuanxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XuanchuanxinxiVO> selectListVO(QueryWrapper<XuanchuanxinxiEntity> wrapper);
   	
   	XuanchuanxinxiVO selectVO(@Param("ew") QueryWrapper<XuanchuanxinxiEntity> wrapper);
   	
   	List<XuanchuanxinxiView> selectListView(QueryWrapper<XuanchuanxinxiEntity> wrapper);
   	
   	XuanchuanxinxiView selectView(@Param("ew") QueryWrapper<XuanchuanxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<XuanchuanxinxiEntity> wrapper);

   	

}

