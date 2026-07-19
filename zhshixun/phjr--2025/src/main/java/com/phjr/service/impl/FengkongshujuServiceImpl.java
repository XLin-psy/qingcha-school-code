package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.FengkongshujuDao;
import com.phjr.entity.FengkongshujuEntity;
import com.phjr.service.FengkongshujuService;
import com.phjr.entity.vo.FengkongshujuVO;
import com.phjr.entity.view.FengkongshujuView;

@Service("fengkongshujuService")
public class FengkongshujuServiceImpl extends ServiceImpl<FengkongshujuDao, FengkongshujuEntity> implements FengkongshujuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FengkongshujuEntity> page = baseMapper.selectPage(new Query<FengkongshujuEntity>(params).getPage(),new QueryWrapper<FengkongshujuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<FengkongshujuEntity> wrapper) {
        Page<FengkongshujuEntity> page = baseMapper.selectPage(new Query<FengkongshujuEntity>(params).getPage(),wrapper);
        Page<FengkongshujuView> pageVo = (Page<FengkongshujuView>)page.convert(FengkongshujuView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<FengkongshujuVO> selectListVO(QueryWrapper<FengkongshujuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public FengkongshujuVO selectVO(QueryWrapper<FengkongshujuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<FengkongshujuView> selectListView(QueryWrapper<FengkongshujuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FengkongshujuView selectView(QueryWrapper<FengkongshujuEntity> wrapper) {
        FengkongshujuEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new FengkongshujuView(entity);
        } else {
            return null;
        }
	}


}
