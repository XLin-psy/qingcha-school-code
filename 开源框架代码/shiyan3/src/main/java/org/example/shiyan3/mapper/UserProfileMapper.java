package org.example.shiyan3.mapper;

import org.apache.ibatis.annotations.*;
import org.example.shiyan3.entity.UserProfile;

public interface UserProfileMapper {
    UserProfile getUserProfileByUserId(Integer userId);

    UserProfile getUserProfileById(Integer id);

    int insertUserProfile(UserProfile userProfile);

    int updateUserProfile(UserProfile userProfile);

    int deleteUserProfile(Integer id);

    int deleteUserProfileByUserId(Integer userId);
}