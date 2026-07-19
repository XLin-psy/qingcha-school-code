package com.qst.crop.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IOTDeviceMessage {
    Integer id;
    String code;
    String fromUser;
    @JsonProperty("IAMEndpoint")
    String IAMEndpoint;
    @JsonProperty("IOTDAEndpoint")

    String IOTDAEndpoint;
    @JsonProperty("IAMUserName")
    String IAMUserName;
    @JsonProperty("IAMPassword")
    String IAMPassword;
    @JsonProperty("IAMDoaminId")
    String IAMDoaminId;
    String region;
    String commandName;
    String productId;
    String deviceId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getFromUser() {
        return fromUser;
    }

    public void setFromUser(String fromUser) {
        this.fromUser = fromUser;
    }

    public String getIAMEndpoint() {
        return IAMEndpoint;
    }

    public void setIAMEndpoint(String IAMEndpoint) {
        this.IAMEndpoint = IAMEndpoint;
    }

    public String getIOTDAEndpoint() {
        return IOTDAEndpoint;
    }

    public void setIOTDAEndpoint(String IOTDAEndpoint) {
        this.IOTDAEndpoint = IOTDAEndpoint;
    }

    public String getIAMUserName() {
        return IAMUserName;
    }

    public void setIAMUserName(String IAMUserName) {
        this.IAMUserName = IAMUserName;
    }

    public String getIAMPassword() {
        return IAMPassword;
    }

    public void setIAMPassword(String IAMPassword) {
        this.IAMPassword = IAMPassword;
    }

    public String getIAMDomainId() {
        return IAMDoaminId;
    }

    public void setIAMDomainId(String IAMDomainId) {
        this.IAMDoaminId = IAMDomainId;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCommandName() {
        return commandName;
    }

    public void setCommandName(String commandName) {
        this.commandName = commandName;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public IOTDeviceMessage(Integer id, String code, String fromUser, String IAMEndpoint, String IOTDAEndpoint, String IAMUserName, String IAMPassword, String IAMDoaminId, String region, String commandName, String productId, String deviceId) {
        this.id = id;
        this.code = code;
        this.fromUser = fromUser;
        this.IAMEndpoint = IAMEndpoint;
        this.IOTDAEndpoint = IOTDAEndpoint;
        this.IAMUserName = IAMUserName;
        this.IAMPassword = IAMPassword;
        this.IAMDoaminId = IAMDoaminId;
        this.region = region;
        this.commandName = commandName;
        this.productId = productId;
        this.deviceId = deviceId;
    }

    public IOTDeviceMessage() {
    }
}
