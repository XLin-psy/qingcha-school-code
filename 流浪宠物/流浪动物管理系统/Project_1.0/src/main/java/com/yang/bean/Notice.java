package com.yang.bean;

import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 作者：星河滚烫
 * 时间：2021/1/14-15:37
 *
 * 对应数据库的 发布信息表
 */
public class Notice implements Serializable {
    private Integer noticeId;
    private Integer userId;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date LostDate;
    private Integer varietiesId;
    private byte[] photo;
    private String describe;
    private Integer state;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date retrieveDate;
    private User user;
    private Varieties varieties;
    private String animalName;
    private Integer sex;
    private String lostPlace;

    private Date releaseDate;

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    @Override
    public String toString() {
        return "Notice{" +
                "noticeId=" + noticeId +
                ", userId=" + userId +
                ", LostDate=" + LostDate +
                ", varietiesId=" + varietiesId +
                ", describe='" + describe + '\'' +
                ", state=" + state +
                ", retrieveDate=" + retrieveDate +
                ", user=" + user +
                ", varieties=" + varieties +
                ", animalName='" + animalName + '\'' +
                ", lostPlace='" + lostPlace + '\'' +
                '}';
    }

    public String getLostPlace() {
        return lostPlace;
    }

    public void setLostPlace(String lostPlace) {
        this.lostPlace = lostPlace;
    }



    public String getAnimalName() {
        return animalName;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public Integer getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(Integer noticeId) {
        this.noticeId = noticeId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Date getLostDate() {
        return LostDate;
    }

    public void setLostDate(Date lostDate) {
        LostDate = lostDate;
    }

    public Integer getVarietiesId() {
        return varietiesId;
    }

    public void setVarietiesId(Integer varietiesId) {
        this.varietiesId = varietiesId;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getDescribe() {
        return describe;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public Date getRetrieveDate() {
        return retrieveDate;
    }

    public void setRetrieveDate(Date retrieveDate) {
        this.retrieveDate = retrieveDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Varieties getVarieties() {
        return varieties;
    }

    public void setVarieties(Varieties varieties) {
        this.varieties = varieties;
    }


}
