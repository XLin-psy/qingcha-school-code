package com.qst.crop.service.impl;

import com.qst.crop.dao.SiteDao;
import com.qst.crop.entity.Site;
import com.qst.crop.service.SiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SiteServiceImpl implements SiteService {
    @Autowired
    SiteDao siteDao;
    @Override
    public List<Site> getSiteList(String userName) {
        return siteDao.selectByPrimaryKey(userName);
    }

    @Override
    public Integer insertSite(Site site) {
        return siteDao.insertSite(site);
    }

    @Override
    public Integer updateSite(Site site) {
        return siteDao.updateByPrimaryKeySite(site);
    }

    @Override
    public Integer deleteSite(Integer id) {
        return siteDao.deleteByPrimaryKey(id);
    }
}
