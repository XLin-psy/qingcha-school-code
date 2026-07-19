
// UserService.java
package com.example.service;

import com.example.entity.User;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface UserService {
    PageInfo<User> getUsersByKeyword(String keyword, int pageNum, int pageSize);
}
