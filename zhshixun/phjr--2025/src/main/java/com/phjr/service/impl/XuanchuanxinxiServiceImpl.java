package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.XuanchuanxinxiDao;
import com.phjr.entity.XuanchuanxinxiEntity;
import com.phjr.service.XuanchuanxinxiService;
import com.phjr.entity.vo.XuanchuanxinxiVO;
import com.phjr.entity.view.XuanchuanxinxiView;

@Service("xuanchuanxinxiService")
public class XuanchuanxinxiServiceImpl extends ServiceImpl<XuanchuanxinxiDao, XuanchuanxinxiEntity> implements XuanchuanxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XuanchuanxinxiEntity> page = baseMapper.selectPage(new Query<XuanchuanxinxiEntity>(params).getPage(),new QueryWrapper<XuanchuanxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<XuanchuanxinxiEntity> wrapper) {
        Page<XuanchuanxinxiEntity> page = baseMapper.selectPage(new Query<XuanchuanxinxiEntity>(params).getPage(),wrapper);
        Page<XuanchuanxinxiView> pageVo = (Page<XuanchuanxinxiView>)page.convert(XuanchuanxinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<XuanchuanxinxiVO> selectListVO(QueryWrapper<XuanchuanxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XuanchuanxinxiVO selectVO(QueryWrapper<XuanchuanxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XuanchuanxinxiView> selectListView(QueryWrapper<XuanchuanxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XuanchuanxinxiView selectView(QueryWrapper<XuanchuanxinxiEntity> wrapper) {
        XuanchuanxinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new XuanchuanxinxiView(entity);
        } else {
            return null;
        }
	}


}
