package com.pizza.pojo;

/**
 * 登录的用户，可根据情况增减字段
 */
public class User {
    private Integer id;
    private String username;
    private String password;
    private Integer type;

    public User() {}

    public User(Integer id, String username, String password, Integer type) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.type = type;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
