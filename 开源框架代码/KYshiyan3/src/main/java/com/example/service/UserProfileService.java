package com.example.service;

import com.example.entity.UserProfile;
import com.example.mapper.UserProfileMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UserProfileService {

    private static final Logger logger = LoggerFactory.getLogger(UserProfileService.class);
    private final UserProfileMapper userProfileMapper;

    public UserProfileService(UserProfileMapper userProfileMapper) {
        this.userProfileMapper = userProfileMapper;
    }

    // 创建用户资料
    public int createUserProfile(UserProfile userProfile) {
        if (userProfile == null) {
            logger.error("传入的用户资料对象为 null");
            throw new IllegalArgumentException("用户资料对象不能为 null");
        }
        try {
            logger.info("开始创建用户资料，用户资料信息: {}", userProfile);
            int result = userProfileMapper.insert(userProfile);
            logger.info("用户资料创建成功，结果: {}", result);
            return result;
        } catch (Exception e) {
            logger.error("创建用户资料时发生错误", e);
            throw e;
        }
    }

    // 查询用户资料
    public UserProfile getUserProfile(Integer userId) {
        if (userId == null) {
            logger.error("传入的用户 ID 为 null");
            throw new IllegalArgumentException("用户 ID 不能为 null");
        }
        try {
            logger.info("开始查询用户资料，用户 ID: {}", userId);
            UserProfile userProfile = userProfileMapper.selectByUserId(userId);
            if (userProfile == null) {
                logger.warn("查询到的用户资料为 null，用户 ID: {}", userId);
            } else {
                logger.info("用户资料查询成功，结果: {}", userProfile);
            }
            return userProfile;
        } catch (Exception e) {
            logger.error("查询用户资料时发生错误", e);
            throw e;
        }
    }

    // 更新用户资料
    public int updateUserProfile(UserProfile userProfile, Integer userId) {
        if (userProfile == null) {
            logger.error("传入的用户资料对象为 null");
            throw new IllegalArgumentException("用户资料对象不能为 null");
        }
        if (userId == null) {
            logger.error("传入的用户 ID 为 null");
            throw new IllegalArgumentException("用户 ID 不能为 null");
        }
        try {
            logger.info("开始更新用户资料，用户 ID: {}, 用户资料信息: {}", userId, userProfile);
            userProfile.setUserId(userId);
            int result = userProfileMapper.update(userProfile);
            logger.info("用户资料更新成功，结果: {}", result);
            return result;
        } catch (Exception e) {
            logger.error("更新用户资料时发生错误", e);
            throw e;
        }
    }

    // 删除用户资料
    public int deleteUserProfile(Integer userId) {
        if (userId == null) {
            logger.error("传入的用户 ID 为 null");
            throw new IllegalArgumentException("用户 ID 不能为 null");
        }
        try {
            logger.info("开始删除用户资料，用户 ID: {}", userId);
            int result = userProfileMapper.deleteByUserId(userId);
            logger.info("用户资料删除成功，结果: {}", result);
            return result;
        } catch (Exception e) {
            logger.error("删除用户资料时发生错误", e);
            throw e;
        }
    }
}