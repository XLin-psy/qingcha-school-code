package com.phjr.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.phjr.utils.PageUtils;
import com.phjr.utils.Query;


import com.phjr.dao.FriendlinkDao;
import com.phjr.entity.FriendlinkEntity;
import com.phjr.service.FriendlinkService;
import com.phjr.entity.vo.FriendlinkVO;
import com.phjr.entity.view.FriendlinkView;

@Service("friendlinkService")
public class FriendlinkServiceImpl extends ServiceImpl<FriendlinkDao, FriendlinkEntity> implements FriendlinkService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FriendlinkEntity> page = baseMapper.selectPage(new Query<FriendlinkEntity>(params).getPage(),new QueryWrapper<FriendlinkEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<FriendlinkEntity> wrapper) {
        Page<FriendlinkEntity> page = baseMapper.selectPage(new Query<FriendlinkEntity>(params).getPage(),wrapper);
        Page<FriendlinkView> pageVo = (Page<FriendlinkView>)page.convert(FriendlinkView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<FriendlinkVO> selectListVO(QueryWrapper<FriendlinkEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public FriendlinkVO selectVO(QueryWrapper<FriendlinkEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<FriendlinkView> selectListView(QueryWrapper<FriendlinkEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FriendlinkView selectView(QueryWrapper<FriendlinkEntity> wrapper) {
        FriendlinkEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new FriendlinkView(entity);
        } else {
            return null;
        }
	}


}
