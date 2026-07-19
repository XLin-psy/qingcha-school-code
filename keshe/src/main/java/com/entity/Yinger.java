package com.entity;


/**
 * @ClassName Yinger
 * @Description 婴儿信息模块实体层
 */
public class Yinger {
    //id列
    private Integer id;


    //姓名
    private String xingming;
    //性别
    private String xingbie;
    //年龄
    private String nianling;
    //身高
    private String shengao;
    //体重
    private String tizhong;
    //性格
    private String xingge;
    //出生日期
    private String riqi;
    //家长
    private Integer usersid;
    //父表：用户表users
    private Users users;


    /**
    * 获取 id列
    *
    * @return id id列
    */
    public Integer getId() {
        return this.id;
    }

    /**
    * 设置 id列
    *
    * @param id id列
    */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
    * 获取 姓名
    *
    * @return xingming 姓名
    */
    public String getXingming() {
        return this.xingming;
    }

    /**
    * 设置 姓名
    *
    * @param xingming 姓名
    */
    public void setXingming(String xingming) {
        this.xingming = xingming;
    }
    /**
    * 获取 性别
    *
    * @return xingbie 性别
    */
    public String getXingbie() {
        return this.xingbie;
    }

    /**
    * 设置 性别
    *
    * @param xingbie 性别
    */
    public void setXingbie(String xingbie) {
        this.xingbie = xingbie;
    }
    /**
    * 获取 年龄
    *
    * @return nianling 年龄
    */
    public String getNianling() {
        return this.nianling;
    }

    /**
    * 设置 年龄
    *
    * @param nianling 年龄
    */
    public void setNianling(String nianling) {
        this.nianling = nianling;
    }
    /**
    * 获取 身高
    *
    * @return shengao 身高
    */
    public String getShengao() {
        return this.shengao;
    }

    /**
    * 设置 身高
    *
    * @param shengao 身高
    */
    public void setShengao(String shengao) {
        this.shengao = shengao;
    }
    /**
    * 获取 体重
    *
    * @return tizhong 体重
    */
    public String getTizhong() {
        return this.tizhong;
    }

    /**
    * 设置 体重
    *
    * @param tizhong 体重
    */
    public void setTizhong(String tizhong) {
        this.tizhong = tizhong;
    }
    /**
    * 获取 性格
    *
    * @return xingge 性格
    */
    public String getXingge() {
        return this.xingge;
    }

    /**
    * 设置 性格
    *
    * @param xingge 性格
    */
    public void setXingge(String xingge) {
        this.xingge = xingge;
    }
    /**
    * 获取 出生日期
    *
    * @return riqi 出生日期
    */
    public String getRiqi() {
        return this.riqi;
    }

    /**
    * 设置 出生日期
    *
    * @param riqi 出生日期
    */
    public void setRiqi(String riqi) {
        this.riqi = riqi;
    }
    /**
    * 获取 家长
    *
    * @return usersid 家长
    */
    public Integer getUsersid() {
        return this.usersid;
    }

    /**
    * 设置 家长
    *
    * @param usersid 家长
    */
    public void setUsersid(Integer usersid) {
        this.usersid = usersid;
    }
    /**
    * 获取 父表：用户表users
    *
    * @return users 父表：用户表users
    */
    public Users getUsers() {
        return this.users;
    }

    /**
    * 设置 父表：用户表users
    *
    * @param users 父表：用户表users
    */
    public void setUsers(Users users) {
        this.users = users;
    }

}
