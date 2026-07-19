package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.FengkongguanliyuanDao;
import com.phjr.entity.FengkongguanliyuanEntity;
import com.phjr.service.FengkongguanliyuanService;
import com.phjr.entity.vo.FengkongguanliyuanVO;
import com.phjr.entity.view.FengkongguanliyuanView;

@Service("fengkongguanliyuanService")
public class FengkongguanliyuanServiceImpl extends ServiceImpl<FengkongguanliyuanDao, FengkongguanliyuanEntity> implements FengkongguanliyuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FengkongguanliyuanEntity> page = baseMapper.selectPage(new Query<FengkongguanliyuanEntity>(params).getPage(),new QueryWrapper<FengkongguanliyuanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<FengkongguanliyuanEntity> wrapper) {
        Page<FengkongguanliyuanEntity> page = baseMapper.selectPage(new Query<FengkongguanliyuanEntity>(params).getPage(),wrapper);
        Page<FengkongguanliyuanView> pageVo = (Page<FengkongguanliyuanView>)page.convert(FengkongguanliyuanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<FengkongguanliyuanVO> selectListVO(QueryWrapper<FengkongguanliyuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public FengkongguanliyuanVO selectVO(QueryWrapper<FengkongguanliyuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<FengkongguanliyuanView> selectListView(QueryWrapper<FengkongguanliyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FengkongguanliyuanView selectView(QueryWrapper<FengkongguanliyuanEntity> wrapper) {
        FengkongguanliyuanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new FengkongguanliyuanView(entity);
        } else {
            return null;
        }
	}


}
