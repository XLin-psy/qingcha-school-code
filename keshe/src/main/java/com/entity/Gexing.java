package com.entity;


/**
 * @ClassName Gexing
 * @Description 成长计划模块实体层
 */
public class Gexing {
    //id列
    private Integer id;


    //标题
    private String biaoti;
    //介绍
    private String neirong;
    //附件
    private String fujian;
    //发表时间
    private String shijian;
    //用户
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
    * 获取 标题
    *
    * @return biaoti 标题
    */
    public String getBiaoti() {
        return this.biaoti;
    }

    /**
    * 设置 标题
    *
    * @param biaoti 标题
    */
    public void setBiaoti(String biaoti) {
        this.biaoti = biaoti;
    }
    /**
    * 获取 介绍
    *
    * @return neirong 介绍
    */
    public String getNeirong() {
        return this.neirong;
    }

    /**
    * 设置 介绍
    *
    * @param neirong 介绍
    */
    public void setNeirong(String neirong) {
        this.neirong = neirong;
    }
    /**
    * 获取 附件
    *
    * @return fujian 附件
    */
    public String getFujian() {
        return this.fujian;
    }

    /**
    * 设置 附件
    *
    * @param fujian 附件
    */
    public void setFujian(String fujian) {
        this.fujian = fujian;
    }
    /**
    * 获取 发表时间
    *
    * @return shijian 发表时间
    */
    public String getShijian() {
        return this.shijian;
    }

    /**
    * 设置 发表时间
    *
    * @param shijian 发表时间
    */
    public void setShijian(String shijian) {
        this.shijian = shijian;
    }
    /**
    * 获取 用户
    *
    * @return usersid 用户
    */
    public Integer getUsersid() {
        return this.usersid;
    }

    /**
    * 设置 用户
    *
    * @param usersid 用户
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
