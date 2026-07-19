package com.yang.bean;

import java.io.Serializable;

/**
 * 作者：星河滚烫
 * 时间：2021/1/4-21:26
 *
 * 动物种类 类
 */

public class Varieties implements Serializable {
    private Integer varietiesID;
    private String name;

    public Varieties() {
    }

    public Varieties(Integer varietiesID, String name) {
        this.varietiesID = varietiesID;
        this.name = name;
    }

    public Integer getVarietiesID() {
        return varietiesID;
    }

    public void setVarietiesID(Integer varietiesID) {
        this.varietiesID = varietiesID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Varieties{" +
                "varietiesID=" + varietiesID +
                ", name='" + name + '\'' +
                '}';
    }
}
