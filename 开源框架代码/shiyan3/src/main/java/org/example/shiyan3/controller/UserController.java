package org.example.shiyan3.controller;

import org.example.shiyan3.entity.User;
import org.example.shiyan3.entity.UserProfile;
import org.example.shiyan3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}/with-associations")
    public ResponseEntity<User> getUserWithAssociations(@PathVariable Integer id) {
        User user = userService.getUserWithAssociations(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterUserRequest request) {
        User user = request.getUser();
        UserProfile userProfile = request.getUserProfile();
        boolean success = userService.registerUser(user, userProfile);
        if (success) {
            return ResponseEntity.ok("User registered successfully");
        }
        return ResponseEntity.badRequest().body("Registration failed");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Integer id,
                                             @RequestBody UpdateUserRequest request) {
        User user = request.getUser();
        UserProfile userProfile = request.getUserProfile();
        user.setId(id);
        boolean success = userService.updateUser(user, userProfile);
        if (success) {
            return ResponseEntity.ok("User updated successfully");
        }
        return ResponseEntity.badRequest().body("Update failed");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        boolean success = userService.deleteUser(id);
        if (success) {
            return ResponseEntity.ok("User deleted successfully");
        }
        return ResponseEntity.badRequest().body("Deletion failed");
    }

    // 新增的请求对象类
    static class RegisterUserRequest {
        private User user;
        private UserProfile userProfile;

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }

        public UserProfile getUserProfile() {
            return userProfile;
        }

        public void setUserProfile(UserProfile userProfile) {
            this.userProfile = userProfile;
        }
    }

    // 新增的请求对象类
    static class UpdateUserRequest {
        private User user;
        private UserProfile userProfile;

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }

        public UserProfile getUserProfile() {
            return userProfile;
        }

        public void setUserProfile(UserProfile userProfile) {
            this.userProfile = userProfile;
        }
    }
}