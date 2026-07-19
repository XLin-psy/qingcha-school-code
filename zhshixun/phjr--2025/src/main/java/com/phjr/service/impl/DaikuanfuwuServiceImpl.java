package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.DaikuanfuwuDao;
import com.phjr.entity.DaikuanfuwuEntity;
import com.phjr.service.DaikuanfuwuService;
import com.phjr.entity.vo.DaikuanfuwuVO;
import com.phjr.entity.view.DaikuanfuwuView;

@Service("daikuanfuwuService")
public class DaikuanfuwuServiceImpl extends ServiceImpl<DaikuanfuwuDao, DaikuanfuwuEntity> implements DaikuanfuwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DaikuanfuwuEntity> page = baseMapper.selectPage(new Query<DaikuanfuwuEntity>(params).getPage(),new QueryWrapper<DaikuanfuwuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DaikuanfuwuEntity> wrapper) {
        Page<DaikuanfuwuEntity> page = baseMapper.selectPage(new Query<DaikuanfuwuEntity>(params).getPage(),wrapper);
        Page<DaikuanfuwuView> pageVo = (Page<DaikuanfuwuView>)page.convert(DaikuanfuwuView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DaikuanfuwuVO> selectListVO(QueryWrapper<DaikuanfuwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DaikuanfuwuVO selectVO(QueryWrapper<DaikuanfuwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DaikuanfuwuView> selectListView(QueryWrapper<DaikuanfuwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DaikuanfuwuView selectView(QueryWrapper<DaikuanfuwuEntity> wrapper) {
        DaikuanfuwuEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DaikuanfuwuView(entity);
        } else {
            return null;
        }
	}


}
