package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.QiyeDao;
import com.phjr.entity.QiyeEntity;
import com.phjr.service.QiyeService;
import com.phjr.entity.vo.QiyeVO;
import com.phjr.entity.view.QiyeView;

@Service("qiyeService")
public class QiyeServiceImpl extends ServiceImpl<QiyeDao, QiyeEntity> implements QiyeService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QiyeEntity> page = baseMapper.selectPage(new Query<QiyeEntity>(params).getPage(),new QueryWrapper<QiyeEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<QiyeEntity> wrapper) {
        Page<QiyeEntity> page = baseMapper.selectPage(new Query<QiyeEntity>(params).getPage(),wrapper);
        Page<QiyeView> pageVo = (Page<QiyeView>)page.convert(QiyeView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<QiyeVO> selectListVO(QueryWrapper<QiyeEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public QiyeVO selectVO(QueryWrapper<QiyeEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<QiyeView> selectListView(QueryWrapper<QiyeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QiyeView selectView(QueryWrapper<QiyeEntity> wrapper) {
        QiyeEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new QiyeView(entity);
        } else {
            return null;
        }
	}


}
