package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.KabaoDao;
import com.phjr.entity.KabaoEntity;
import com.phjr.service.KabaoService;
import com.phjr.entity.vo.KabaoVO;
import com.phjr.entity.view.KabaoView;

@Service("kabaoService")
public class KabaoServiceImpl extends ServiceImpl<KabaoDao, KabaoEntity> implements KabaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KabaoEntity> page = baseMapper.selectPage(new Query<KabaoEntity>(params).getPage(),new QueryWrapper<KabaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<KabaoEntity> wrapper) {
        Page<KabaoEntity> page = baseMapper.selectPage(new Query<KabaoEntity>(params).getPage(),wrapper);
        Page<KabaoView> pageVo = (Page<KabaoView>)page.convert(KabaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<KabaoVO> selectListVO(QueryWrapper<KabaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KabaoVO selectVO(QueryWrapper<KabaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KabaoView> selectListView(QueryWrapper<KabaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KabaoView selectView(QueryWrapper<KabaoEntity> wrapper) {
        KabaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new KabaoView(entity);
        } else {
            return null;
        }
	}


}
