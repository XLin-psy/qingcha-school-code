package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.DaiqianyueDao;
import com.phjr.entity.DaiqianyueEntity;
import com.phjr.service.DaiqianyueService;
import com.phjr.entity.vo.DaiqianyueVO;
import com.phjr.entity.view.DaiqianyueView;

@Service("daiqianyueService")
public class DaiqianyueServiceImpl extends ServiceImpl<DaiqianyueDao, DaiqianyueEntity> implements DaiqianyueService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DaiqianyueEntity> page = baseMapper.selectPage(new Query<DaiqianyueEntity>(params).getPage(),new QueryWrapper<DaiqianyueEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DaiqianyueEntity> wrapper) {
        Page<DaiqianyueEntity> page = baseMapper.selectPage(new Query<DaiqianyueEntity>(params).getPage(),wrapper);
        Page<DaiqianyueView> pageVo = (Page<DaiqianyueView>)page.convert(DaiqianyueView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DaiqianyueVO> selectListVO(QueryWrapper<DaiqianyueEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DaiqianyueVO selectVO(QueryWrapper<DaiqianyueEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DaiqianyueView> selectListView(QueryWrapper<DaiqianyueEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DaiqianyueView selectView(QueryWrapper<DaiqianyueEntity> wrapper) {
        DaiqianyueEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DaiqianyueView(entity);
        } else {
            return null;
        }
	}


}
