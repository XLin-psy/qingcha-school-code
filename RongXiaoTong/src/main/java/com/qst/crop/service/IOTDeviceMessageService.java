package com.qst.crop.service;

import com.qst.crop.entity.IOTDeviceMessage;

public interface IOTDeviceMessageService {
    public IOTDeviceMessage getByCode(String code);
    public void setUser(String formUser,String code);
}
