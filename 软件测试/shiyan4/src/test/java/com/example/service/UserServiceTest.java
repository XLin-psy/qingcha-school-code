package com.example.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    @Test
    void testRegisterSuccess() {
        assertTrue(userService.register("user1", "pass1"));
    }

    @Test
    void testRegisterDuplicate() {
        userService.register("user1", "pass1");
        assertFalse(userService.register("user1", "pass2"));
    }

    @Test
    void testLoginSuccess() {
        userService.register("user1", "pass1");
        assertTrue(userService.login("user1", "pass1"));
    }

    @Test
    void testLoginWrongPassword() {
        userService.register("user1", "pass1");
        assertFalse(userService.login("user1", "wrong"));
    }

    @Test
    void testLoginNonExistentUser() {
        assertFalse(userService.login("nonexistent", "pass1"));
    }
}