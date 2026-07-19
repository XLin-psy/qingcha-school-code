package com.example.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UserProfile {
    private Integer id;
    private Integer userId;
    private String realName;
    private String gender;
    private LocalDate birthday;
    private String address;

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        if (realName != null) {
            this.realName = realName.trim();
        }
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender != null) {
            this.gender = gender.trim();
        }
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address != null) {
            this.address = address.trim();
        }
    }

    // toString() 方法（可选）
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return "UserProfile{" +
                "id=" + id +
                ", userId=" + userId +
                ", realName='" + realName + '\'' +
                ", gender='" + gender + '\'' +
                ", birthday=" + (birthday != null ? birthday.format(formatter) : null) +
                ", address='" + address + '\'' +
                '}';
    }
}