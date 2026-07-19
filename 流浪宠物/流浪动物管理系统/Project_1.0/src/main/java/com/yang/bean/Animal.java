package com.yang.bean;

import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

/**
 * 作者：星河滚烫
 * 时间：2021/1/4-20:51
 *
 * 流浪动物类
 */
public class Animal implements Serializable {
    private Integer animalID;
    private Integer userID;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date findDate;
    private Integer varietiesID;
    private byte[] photo;
    private Integer sex;
    private String activity;
    private String conditions;
    private Integer state;
    private String describe;
    private Varieties varieties;
    private String animalName;

    private User user;

    public Animal() {
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Animal(Integer animalID, Integer userID, Date findDate,
                  Integer varietiesID, byte[] photo, Integer sex,
                  String activity, String conditions, Integer state,
                  String describe, Varieties varieties, String animalName, User user) {
        this.animalID = animalID;
        this.userID = userID;
        this.findDate = findDate;
        this.varietiesID = varietiesID;
        this.photo = photo;
        this.sex = sex;
        this.activity = activity;
        conditions = conditions;
        this.state = state;
        this.describe = describe;
        this.varieties = varieties;
        this.animalName = animalName;
        this.user = user;
    }

    public Varieties getVarieties() {
        return varieties;
    }

    public String getAnimalName() {
        return animalName;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public void setVarieties(Varieties varieties) {
        this.varieties = varieties;
    }

    public Integer getAnimalID() {
        return animalID;
    }

    public void setAnimalID(Integer animalID) {
        this.animalID = animalID;
    }

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public Date getFindDate() {
        return findDate;
    }

    public void setFindDate(Date findDate) {
        this.findDate = findDate;
    }

    public Integer getVarietiesID() {
        return varietiesID;
    }

    public void setVarietiesID(Integer varietiesID) {
        this.varietiesID = varietiesID;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public String getconditions() {
        return conditions;
    }

    public void setConditions(String conditions) {
        this.conditions = conditions;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public String getDescribe() {
        return describe;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "animalID=" + animalID +
                ", userID=" + userID +
                ", findDate=" + findDate +
                ", varietiesID=" + varietiesID +
                ", sex=" + sex +
                ", activity='" + activity + '\'' +
                ", conditions='" + conditions + '\'' +
                ", state=" + state +
                ", describe='" + describe + '\'' +
                ", varieties=" + varieties +
                ", animalName='" + animalName + '\'' +
                ", user=" + user +
                '}';
    }
}
