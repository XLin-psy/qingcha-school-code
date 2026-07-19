package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.YinxingguanliyuanDao;
import com.phjr.entity.YinxingguanliyuanEntity;
import com.phjr.service.YinxingguanliyuanService;
import com.phjr.entity.vo.YinxingguanliyuanVO;
import com.phjr.entity.view.YinxingguanliyuanView;

@Service("yinxingguanliyuanService")
public class YinxingguanliyuanServiceImpl extends ServiceImpl<YinxingguanliyuanDao, YinxingguanliyuanEntity> implements YinxingguanliyuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YinxingguanliyuanEntity> page = baseMapper.selectPage(new Query<YinxingguanliyuanEntity>(params).getPage(),new QueryWrapper<YinxingguanliyuanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<YinxingguanliyuanEntity> wrapper) {
        Page<YinxingguanliyuanEntity> page = baseMapper.selectPage(new Query<YinxingguanliyuanEntity>(params).getPage(),wrapper);
        Page<YinxingguanliyuanView> pageVo = (Page<YinxingguanliyuanView>)page.convert(YinxingguanliyuanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<YinxingguanliyuanVO> selectListVO(QueryWrapper<YinxingguanliyuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YinxingguanliyuanVO selectVO(QueryWrapper<YinxingguanliyuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YinxingguanliyuanView> selectListView(QueryWrapper<YinxingguanliyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YinxingguanliyuanView selectView(QueryWrapper<YinxingguanliyuanEntity> wrapper) {
        YinxingguanliyuanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new YinxingguanliyuanView(entity);
        } else {
            return null;
        }
	}


}
