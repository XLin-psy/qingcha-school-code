package com.example.mapper;

import com.example.entity.UserProfile;
import org.apache.ibatis.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;

@Mapper
public interface UserProfileMapper {
    static final Logger logger = LoggerFactory.getLogger(UserProfileMapper.class);

    @Insert("INSERT INTO user_profile(user_id, real_name, gender, birthday, address) " +
            "VALUES(#{userId}, #{realName}, #{gender}, #{birthday}, #{address})")
    default int insert(UserProfile userProfile) {
        try {
            return insert(userProfile);
        } catch (Exception e) {
            logger.error("插入用户资料时发生错误", e);
            throw e;
        }
    }

    @Select("SELECT * FROM user_profile WHERE user_id = #{userId}")
    @Results({
            @Result(property = "birthday", column = "birthday", javaType = LocalDate.class)
    })
    default UserProfile selectByUserId(Integer userId) {
        try {
            return selectByUserId(userId);
        } catch (Exception e) {
            logger.error("根据用户 ID 查询用户资料时发生错误", e);
            throw e;
        }
    }

    @Select("SELECT * FROM user_profile WHERE id = #{id}")
    @Results({
            @Result(property = "birthday", column = "birthday", javaType = LocalDate.class)
    })
    default UserProfile selectById(Integer id) {
        try {
            return selectById(id);
        } catch (Exception e) {
            logger.error("根据 ID 查询用户资料时发生错误", e);
            throw e;
        }
    }

    @Update("UPDATE user_profile SET real_name=#{realName}, gender=#{gender}, " +
            "birthday=#{birthday}, address=#{address} WHERE user_id=#{userId}")
    default int update(UserProfile userProfile) {
        try {
            return update(userProfile);
        } catch (Exception e) {
            logger.error("更新用户资料时发生错误", e);
            throw e;
        }
    }

    @Delete("DELETE FROM user_profile WHERE user_id=#{userId}")
    default int deleteByUserId(Integer userId) {
        try {
            return deleteByUserId(userId);
        } catch (Exception e) {
            logger.error("删除用户资料时发生错误", e);
            throw e;
        }
    }
}