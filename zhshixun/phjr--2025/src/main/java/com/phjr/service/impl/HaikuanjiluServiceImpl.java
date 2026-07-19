package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.HaikuanjiluDao;
import com.phjr.entity.HaikuanjiluEntity;
import com.phjr.service.HaikuanjiluService;
import com.phjr.entity.vo.HaikuanjiluVO;
import com.phjr.entity.view.HaikuanjiluView;

@Service("haikuanjiluService")
public class HaikuanjiluServiceImpl extends ServiceImpl<HaikuanjiluDao, HaikuanjiluEntity> implements HaikuanjiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HaikuanjiluEntity> page = baseMapper.selectPage(new Query<HaikuanjiluEntity>(params).getPage(),new QueryWrapper<HaikuanjiluEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<HaikuanjiluEntity> wrapper) {
        Page<HaikuanjiluEntity> page = baseMapper.selectPage(new Query<HaikuanjiluEntity>(params).getPage(),wrapper);
        Page<HaikuanjiluView> pageVo = (Page<HaikuanjiluView>)page.convert(HaikuanjiluView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<HaikuanjiluVO> selectListVO(QueryWrapper<HaikuanjiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HaikuanjiluVO selectVO(QueryWrapper<HaikuanjiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HaikuanjiluView> selectListView(QueryWrapper<HaikuanjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HaikuanjiluView selectView(QueryWrapper<HaikuanjiluEntity> wrapper) {
        HaikuanjiluEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new HaikuanjiluView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<HaikuanjiluEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<HaikuanjiluEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<HaikuanjiluEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
