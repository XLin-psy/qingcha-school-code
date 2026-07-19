package com.yang.bean;

import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 作者：星河滚烫
 * 时间：2021/1/6-10:24
 *
 *  对应数据库的Admin表
 */
public class Admin implements Serializable {
    private Integer adminId;
    private String userName;
    private String account;
    private String password;
    private String Email;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date LastDate;
    private String telephone;

    public Admin() {
    }

    public Admin(Integer adminId, String userName, String account,
                 String password, String email, Date lastDate, String telephone) {
        this.adminId = adminId;
        this.userName = userName;
        this.account = account;
        this.password = password;
        Email = email;
        LastDate = lastDate;
        this.telephone = telephone;
    }

    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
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

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public Date getLastDate() {
        return LastDate;
    }

    public void setLastDate(Date lastDate) {
        LastDate = lastDate;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "adminId=" + adminId +
                ", userName='" + userName + '\'' +
                ", account='" + account + '\'' +
                ", password='" + password + '\'' +
                ", Email='" + Email + '\'' +
                ", LastDate=" + LastDate +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}
