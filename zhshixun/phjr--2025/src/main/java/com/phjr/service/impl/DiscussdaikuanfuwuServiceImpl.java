package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.DiscussdaikuanfuwuDao;
import com.phjr.entity.DiscussdaikuanfuwuEntity;
import com.phjr.service.DiscussdaikuanfuwuService;
import com.phjr.entity.vo.DiscussdaikuanfuwuVO;
import com.phjr.entity.view.DiscussdaikuanfuwuView;

@Service("discussdaikuanfuwuService")
public class DiscussdaikuanfuwuServiceImpl extends ServiceImpl<DiscussdaikuanfuwuDao, DiscussdaikuanfuwuEntity> implements DiscussdaikuanfuwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussdaikuanfuwuEntity> page = baseMapper.selectPage(new Query<DiscussdaikuanfuwuEntity>(params).getPage(),new QueryWrapper<DiscussdaikuanfuwuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussdaikuanfuwuEntity> wrapper) {
        Page<DiscussdaikuanfuwuEntity> page = baseMapper.selectPage(new Query<DiscussdaikuanfuwuEntity>(params).getPage(),wrapper);
        Page<DiscussdaikuanfuwuView> pageVo = (Page<DiscussdaikuanfuwuView>)page.convert(DiscussdaikuanfuwuView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussdaikuanfuwuVO> selectListVO(QueryWrapper<DiscussdaikuanfuwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussdaikuanfuwuVO selectVO(QueryWrapper<DiscussdaikuanfuwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussdaikuanfuwuView> selectListView(QueryWrapper<DiscussdaikuanfuwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussdaikuanfuwuView selectView(QueryWrapper<DiscussdaikuanfuwuEntity> wrapper) {
        DiscussdaikuanfuwuEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussdaikuanfuwuView(entity);
        } else {
            return null;
        }
	}


}
