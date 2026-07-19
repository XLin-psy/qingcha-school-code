package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.DiscussxuanchuanxinxiDao;
import com.phjr.entity.DiscussxuanchuanxinxiEntity;
import com.phjr.service.DiscussxuanchuanxinxiService;
import com.phjr.entity.vo.DiscussxuanchuanxinxiVO;
import com.phjr.entity.view.DiscussxuanchuanxinxiView;

@Service("discussxuanchuanxinxiService")
public class DiscussxuanchuanxinxiServiceImpl extends ServiceImpl<DiscussxuanchuanxinxiDao, DiscussxuanchuanxinxiEntity> implements DiscussxuanchuanxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussxuanchuanxinxiEntity> page = baseMapper.selectPage(new Query<DiscussxuanchuanxinxiEntity>(params).getPage(),new QueryWrapper<DiscussxuanchuanxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper) {
        Page<DiscussxuanchuanxinxiEntity> page = baseMapper.selectPage(new Query<DiscussxuanchuanxinxiEntity>(params).getPage(),wrapper);
        Page<DiscussxuanchuanxinxiView> pageVo = (Page<DiscussxuanchuanxinxiView>)page.convert(DiscussxuanchuanxinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussxuanchuanxinxiVO> selectListVO(QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussxuanchuanxinxiVO selectVO(QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussxuanchuanxinxiView> selectListView(QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussxuanchuanxinxiView selectView(QueryWrapper<DiscussxuanchuanxinxiEntity> wrapper) {
        DiscussxuanchuanxinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussxuanchuanxinxiView(entity);
        } else {
            return null;
        }
	}


}
