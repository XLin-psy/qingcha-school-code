package com.qst.crop.service.impl;

import com.qst.crop.dao.IOTDeviceMessageDao;
import com.qst.crop.entity.IOTDeviceMessage;
import com.qst.crop.service.IOTDeviceMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IOTDeviceMessageImpl implements IOTDeviceMessageService {
    @Autowired
    IOTDeviceMessageDao mapper;
    @Override
    public IOTDeviceMessage getByCode(String code) {
        return mapper.getByCode(code);
    }

    @Override
    public void setUser(String formUser, String code) {
        mapper.setUser(code,formUser);
    }
}
