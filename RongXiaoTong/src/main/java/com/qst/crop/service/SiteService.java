package com.qst.crop.service;

import com.qst.crop.entity.Site;

import java.util.List;

public interface SiteService {
    List<Site> getSiteList(String userName);
    Integer insertSite(Site site);
    Integer updateSite(Site site);

    Integer deleteSite(Integer id);
}
