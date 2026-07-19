package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.YiyuqiDao;
import com.phjr.entity.YiyuqiEntity;
import com.phjr.service.YiyuqiService;
import com.phjr.entity.vo.YiyuqiVO;
import com.phjr.entity.view.YiyuqiView;

@Service("yiyuqiService")
public class YiyuqiServiceImpl extends ServiceImpl<YiyuqiDao, YiyuqiEntity> implements YiyuqiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YiyuqiEntity> page = baseMapper.selectPage(new Query<YiyuqiEntity>(params).getPage(),new QueryWrapper<YiyuqiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<YiyuqiEntity> wrapper) {
        Page<YiyuqiEntity> page = baseMapper.selectPage(new Query<YiyuqiEntity>(params).getPage(),wrapper);
        Page<YiyuqiView> pageVo = (Page<YiyuqiView>)page.convert(YiyuqiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<YiyuqiVO> selectListVO(QueryWrapper<YiyuqiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YiyuqiVO selectVO(QueryWrapper<YiyuqiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YiyuqiView> selectListView(QueryWrapper<YiyuqiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YiyuqiView selectView(QueryWrapper<YiyuqiEntity> wrapper) {
        YiyuqiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new YiyuqiView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<YiyuqiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<YiyuqiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<YiyuqiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
