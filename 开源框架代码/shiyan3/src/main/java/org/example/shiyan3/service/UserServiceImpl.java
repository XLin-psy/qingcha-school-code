package org.example.shiyan3.service;

import org.example.shiyan3.entity.User;
import org.example.shiyan3.entity.UserProfile;
import org.example.shiyan3.mapper.UserMapper;
import org.example.shiyan3.mapper.UserProfileMapper;
import org.example.shiyan3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Override
    public User getUserById(Integer id) {
        return userMapper.getUserById(id);
    }

    @Override
    public User getUserByUsername(String username) {
        return userMapper.getUserByUsername(username);
    }

    @Override
    public User getUserWithAssociations(Integer id) {
        return userMapper.getUserWithAssociations(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.getAllUsers();
    }

    @Override
    @Transactional
    public boolean registerUser(User user, UserProfile userProfile) {
        int userResult = userMapper.insertUser(user);
        if (userResult > 0 && user.getId() != null) {
            userProfile.setUserId(user.getId());
            int profileResult = userProfileMapper.insertUserProfile(userProfile);
            return profileResult > 0;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean updateUser(User user, UserProfile userProfile) {
        int userResult = userMapper.updateUser(user);
        if (userResult > 0) {
            UserProfile existingProfile = userProfileMapper.getUserProfileByUserId(user.getId());
            if (existingProfile != null) {
                userProfile.setId(existingProfile.getId());
                userProfile.setUserId(user.getId());
                int profileResult = userProfileMapper.updateUserProfile(userProfile);
                return profileResult > 0;
            } else {
                userProfile.setUserId(user.getId());
                int profileResult = userProfileMapper.insertUserProfile(userProfile);
                return profileResult > 0;
            }
        }
        return false;
    }

    @Override
    @Transactional
    public boolean deleteUser(Integer id) {
        userProfileMapper.deleteUserProfileByUserId(id);
        int result = userMapper.deleteUser(id);
        return result > 0;
    }
}