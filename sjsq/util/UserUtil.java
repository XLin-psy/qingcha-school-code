package com.sjsq.util;

import javax.servlet.http.HttpSession;

import com.sjsq.model.User;

public class UserUtil {
    public static User getUser(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user;
    }

    public static void setUser(HttpSession session, User user) {
        session.setAttribute("user", user);
    }

}
