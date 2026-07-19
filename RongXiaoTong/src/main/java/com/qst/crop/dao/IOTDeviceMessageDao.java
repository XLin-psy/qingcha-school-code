package com.qst.crop.dao;

import com.qst.crop.entity.IOTDeviceMessage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface IOTDeviceMessageDao {
    public IOTDeviceMessage getByCode(String code);
    public void setUser(@Param("code")String code,@Param("fromUser")String fromUser);

}
