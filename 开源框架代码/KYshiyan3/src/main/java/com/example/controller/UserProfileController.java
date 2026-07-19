package com.example.controller;

import com.example.entity.UserProfile;
import com.example.service.UserProfileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user-profiles")
public class UserProfileController {
    private static final Logger logger = LoggerFactory.getLogger(UserProfileController.class);
    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    // 创建用户资料
    @PostMapping
    public int createUserProfile(@RequestBody UserProfile userProfile) {
        try {
            return userProfileService.createUserProfile(userProfile);
        } catch (Exception e) {
            logger.error("创建用户资料时发生错误", e);
            throw e;
        }
    }

    // 查询用户资料
    @GetMapping("/{userId}")
    public UserProfile getUserProfile(@PathVariable Integer userId) {
        try {
            return userProfileService.getUserProfile(userId);
        } catch (Exception e) {
            logger.error("查询用户资料时发生错误", e);
            throw e;
        }
    }

    // 更新用户资料
    @PutMapping("/{userId}")
    public int updateUserProfile(@PathVariable Integer userId, @RequestBody UserProfile userProfile) {
        try {
            return userProfileService.updateUserProfile(userProfile, userId);
        } catch (Exception e) {
            logger.error("更新用户资料时发生错误", e);
            throw e;
        }
    }

    // 删除用户资料
    @DeleteMapping("/{userId}")
    public int deleteUserProfile(@PathVariable Integer userId) {
        try {
            return userProfileService.deleteUserProfile(userId);
        } catch (Exception e) {
            logger.error("删除用户资料时发生错误", e);
            throw e;
        }
    }
}