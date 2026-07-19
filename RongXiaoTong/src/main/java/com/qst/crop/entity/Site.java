package com.qst.crop.entity;

public class Site {
    Integer id;
    String userName;
    String siteName;
    String type;
    String iotDeviceId;
    String address;
    String crops;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIotDeviceId() {
        return iotDeviceId;
    }

    public void setIotDeviceId(String iotDeviceId) {
        this.iotDeviceId = iotDeviceId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCrops() {
        return crops;
    }

    public void setCrops(String crops) {
        this.crops = crops;
    }

    public Site() {
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public Site(Integer id, String userName, String siteName, String type, String iotDeviceId, String address, String crops) {
        this.id = id;
        this.userName = userName;
        this.siteName = siteName;
        this.type = type;
        this.iotDeviceId = iotDeviceId;
        this.address = address;
        this.crops = crops;
    }
}
