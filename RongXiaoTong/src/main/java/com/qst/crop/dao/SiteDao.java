package com.qst.crop.dao;

import com.qst.crop.entity.Site;
import com.qst.crop.entity.User;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface SiteDao {


    int insertSite(Site site);

    int updateByPrimaryKeySite(Site site);

    int deleteByPrimaryKey(Integer id);

    List<Site> selectByPrimaryKey(String userName);

}
