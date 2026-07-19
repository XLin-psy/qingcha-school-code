// MenuDao.java
package com.example.dao;

import com.example.entity.Menu;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MenuDao {
    List<Menu> getAllMenus();
}

