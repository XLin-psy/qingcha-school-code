package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.DaikuanjiluDao;
import com.phjr.entity.DaikuanjiluEntity;
import com.phjr.service.DaikuanjiluService;
import com.phjr.entity.vo.DaikuanjiluVO;
import com.phjr.entity.view.DaikuanjiluView;

@Service("daikuanjiluService")
public class DaikuanjiluServiceImpl extends ServiceImpl<DaikuanjiluDao, DaikuanjiluEntity> implements DaikuanjiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DaikuanjiluEntity> page = baseMapper.selectPage(new Query<DaikuanjiluEntity>(params).getPage(),new QueryWrapper<DaikuanjiluEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DaikuanjiluEntity> wrapper) {
        Page<DaikuanjiluEntity> page = baseMapper.selectPage(new Query<DaikuanjiluEntity>(params).getPage(),wrapper);
        Page<DaikuanjiluView> pageVo = (Page<DaikuanjiluView>)page.convert(DaikuanjiluView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DaikuanjiluVO> selectListVO(QueryWrapper<DaikuanjiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DaikuanjiluVO selectVO(QueryWrapper<DaikuanjiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DaikuanjiluView> selectListView(QueryWrapper<DaikuanjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DaikuanjiluView selectView(QueryWrapper<DaikuanjiluEntity> wrapper) {
        DaikuanjiluEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DaikuanjiluView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<DaikuanjiluEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<DaikuanjiluEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<DaikuanjiluEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
