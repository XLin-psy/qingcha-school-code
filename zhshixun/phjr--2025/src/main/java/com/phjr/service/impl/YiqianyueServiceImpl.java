package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.YiqianyueDao;
import com.phjr.entity.YiqianyueEntity;
import com.phjr.service.YiqianyueService;
import com.phjr.entity.vo.YiqianyueVO;
import com.phjr.entity.view.YiqianyueView;

@Service("yiqianyueService")
public class YiqianyueServiceImpl extends ServiceImpl<YiqianyueDao, YiqianyueEntity> implements YiqianyueService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YiqianyueEntity> page = baseMapper.selectPage(new Query<YiqianyueEntity>(params).getPage(),new QueryWrapper<YiqianyueEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<YiqianyueEntity> wrapper) {
        Page<YiqianyueEntity> page = baseMapper.selectPage(new Query<YiqianyueEntity>(params).getPage(),wrapper);
        Page<YiqianyueView> pageVo = (Page<YiqianyueView>)page.convert(YiqianyueView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<YiqianyueVO> selectListVO(QueryWrapper<YiqianyueEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YiqianyueVO selectVO(QueryWrapper<YiqianyueEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YiqianyueView> selectListView(QueryWrapper<YiqianyueEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YiqianyueView selectView(QueryWrapper<YiqianyueEntity> wrapper) {
        YiqianyueEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new YiqianyueView(entity);
        } else {
            return null;
        }
	}


}
