package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.DaihaikuanDao;
import com.phjr.entity.DaihaikuanEntity;
import com.phjr.service.DaihaikuanService;
import com.phjr.entity.vo.DaihaikuanVO;
import com.phjr.entity.view.DaihaikuanView;

@Service("daihaikuanService")
public class DaihaikuanServiceImpl extends ServiceImpl<DaihaikuanDao, DaihaikuanEntity> implements DaihaikuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DaihaikuanEntity> page = baseMapper.selectPage(new Query<DaihaikuanEntity>(params).getPage(),new QueryWrapper<DaihaikuanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DaihaikuanEntity> wrapper) {
        Page<DaihaikuanEntity> page = baseMapper.selectPage(new Query<DaihaikuanEntity>(params).getPage(),wrapper);
        Page<DaihaikuanView> pageVo = (Page<DaihaikuanView>)page.convert(DaihaikuanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DaihaikuanVO> selectListVO(QueryWrapper<DaihaikuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DaihaikuanVO selectVO(QueryWrapper<DaihaikuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DaihaikuanView> selectListView(QueryWrapper<DaihaikuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DaihaikuanView selectView(QueryWrapper<DaihaikuanEntity> wrapper) {
        DaihaikuanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DaihaikuanView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<DaihaikuanEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<DaihaikuanEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<DaihaikuanEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
