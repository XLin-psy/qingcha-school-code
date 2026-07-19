package com.j.pojo;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelTarget;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@TableName("city")
@ExcelTarget("city")
public class City implements Serializable {
    @JsonProperty("cityId")
    // 修改：添加主键自增策略
    @TableId(value = "city_id", type = IdType.AUTO)
    @Excel(name = "城市ID")
    private Integer cityId;

    @JsonProperty("cityName")
    @Excel(name = "城市名称")
    private String cityName;

    @JsonProperty("province")
    @Excel(name = "省份")
    private String province;

    @JsonProperty("longitude")
    @Excel(name = "经度")
    private Double longitude;

    @JsonProperty("latitude")
    @Excel(name = "纬度")
    private Double latitude;

    @JsonProperty("address")
    @Excel(name = "详细地址")
    private String address;

    public City() {
    }

    public City(Integer cityId, String cityName, String province, Double longitude, Double latitude, String address) {
        this.cityId = cityId;
        this.cityName = cityName;
        this.province = province;
        this.longitude = longitude;
        this.latitude = latitude;
        this.address = address;
    }

    // Getter和Setter方法
    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "City{" +
                "cityId=" + cityId +
                ", cityName='" + cityName + '\'' +
                ", province='" + province + '\'' +
                ", longitude=" + longitude +
                ", latitude=" + latitude +
                ", address='" + address + '\'' +
                '}';
    }
}
