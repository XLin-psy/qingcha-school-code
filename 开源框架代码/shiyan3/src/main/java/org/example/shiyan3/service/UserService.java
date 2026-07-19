package org.example.shiyan3.service;

import org.example.shiyan3.entity.User;
import org.example.shiyan3.entity.UserProfile;

import java.util.List;

public interface UserService {
    User getUserById(Integer id);

    User getUserByUsername(String username);

    User getUserWithAssociations(Integer id);

    List<User> getAllUsers();

    boolean registerUser(User user, UserProfile userProfile);

    boolean updateUser(User user, UserProfile userProfile);

    boolean deleteUser(Integer id);
}