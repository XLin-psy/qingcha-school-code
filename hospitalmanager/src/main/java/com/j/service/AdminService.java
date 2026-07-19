package com.j.service;

import com.j.pojo.Admin;

/**
 * @ClassName:AdminService
 * @Author:J
 * @Description:
 * @DateTime:2023/10/23 10:01
 **/
public interface AdminService {
    Admin login(int aId, String aPassword);

}
