package com.entity;


/**
 * @ClassName Pinglun
 * @Description 评论模块实体层
 */
public class Pinglun {
    //id列
    private Integer id;


    //标题
    private String biaoti;
    //视频名称
    private Integer shipinid;
    //内容
    private String neirong;
    //时间
    private String shijian;
    //用户
    private Integer usersid;
    //父表：早教课程表shipin
    private Shipin shipin;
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
    * 获取 视频名称
    *
    * @return shipinid 视频名称
    */
    public Integer getShipinid() {
        return this.shipinid;
    }

    /**
    * 设置 视频名称
    *
    * @param shipinid 视频名称
    */
    public void setShipinid(Integer shipinid) {
        this.shipinid = shipinid;
    }
    /**
    * 获取 内容
    *
    * @return neirong 内容
    */
    public String getNeirong() {
        return this.neirong;
    }

    /**
    * 设置 内容
    *
    * @param neirong 内容
    */
    public void setNeirong(String neirong) {
        this.neirong = neirong;
    }
    /**
    * 获取 时间
    *
    * @return shijian 时间
    */
    public String getShijian() {
        return this.shijian;
    }

    /**
    * 设置 时间
    *
    * @param shijian 时间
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
    * 获取 父表：早教课程表shipin
    *
    * @return shipin 父表：早教课程表shipin
    */
    public Shipin getShipin() {
        return this.shipin;
    }

    /**
    * 设置 父表：早教课程表shipin
    *
    * @param shipin 父表：早教课程表shipin
    */
    public void setShipin(Shipin shipin) {
        this.shipin = shipin;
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
