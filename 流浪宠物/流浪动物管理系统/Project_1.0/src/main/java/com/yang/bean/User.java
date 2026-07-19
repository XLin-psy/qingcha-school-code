package com.yang.bean;

import org.springframework.format.annotation.DateTimeFormat;


import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;


/**
 * 作者：星河滚烫
 * 时间：2020/12/31-19:50
 *
 * 普通用户类
 */
public class User implements Serializable {
    private Integer userid;
    private String account;
    private String password;
    private String username;
    private String address;
    private int sex;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date birthday;
    private String nickname;
    private Date Edittime;
    private String telephone;
    private int experience;
    private byte[] photo;

    public User() {
    }

    public User(Integer userid, String account,
                String password, String username, String address,
                int sex, Date birthday, String nickname, Date edittime,
                String telephone, int experience, byte[] photo) {
        this.userid = userid;
        this.account = account;
        this.password = password;
        this.username = username;
        this.address = address;
        this.sex = sex;
        this.birthday = birthday;
        this.nickname = nickname;
        Edittime = edittime;
        this.telephone = telephone;
        this.experience = experience;
        this.photo = photo;
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Date getEdittime() {
        return Edittime;
    }

    public void setEdittime(Date edittime) {
        Edittime = edittime;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    @Override
    public String toString() {
        return "User{" +
                "userid=" + userid +
                ", account='" + account + '\'' +
                ", password='" + password + '\'' +
                ", username='" + username + '\'' +
                ", address='" + address + '\'' +
                ", sex=" + sex +
                ", birthday=" + birthday +
                ", nickname='" + nickname + '\'' +
                ", Edittime=" + Edittime +
                ", telephone='" + telephone + '\'' +
                ", experience=" + experience +
                '}';
    }
}
