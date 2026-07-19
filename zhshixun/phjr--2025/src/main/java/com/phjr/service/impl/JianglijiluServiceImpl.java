package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.JianglijiluDao;
import com.phjr.entity.JianglijiluEntity;
import com.phjr.service.JianglijiluService;
import com.phjr.entity.vo.JianglijiluVO;
import com.phjr.entity.view.JianglijiluView;

@Service("jianglijiluService")
public class JianglijiluServiceImpl extends ServiceImpl<JianglijiluDao, JianglijiluEntity> implements JianglijiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JianglijiluEntity> page = baseMapper.selectPage(new Query<JianglijiluEntity>(params).getPage(),new QueryWrapper<JianglijiluEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<JianglijiluEntity> wrapper) {
        Page<JianglijiluEntity> page = baseMapper.selectPage(new Query<JianglijiluEntity>(params).getPage(),wrapper);
        Page<JianglijiluView> pageVo = (Page<JianglijiluView>)page.convert(JianglijiluView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<JianglijiluVO> selectListVO(QueryWrapper<JianglijiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JianglijiluVO selectVO(QueryWrapper<JianglijiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JianglijiluView> selectListView(QueryWrapper<JianglijiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JianglijiluView selectView(QueryWrapper<JianglijiluEntity> wrapper) {
        JianglijiluEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new JianglijiluView(entity);
        } else {
            return null;
        }
	}


}
