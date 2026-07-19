package com.entity;


/**
 * @ClassName Jiajiao
 * @Description 招聘家教模块实体层
 */
public class Jiajiao {
    //id列
    private Integer id;


    //标题
    private String biaoti;
    //图片
    private String tupian;
    //内容
    private String neirong;
    //电话
    private String dianhua;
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
     * 获取 图片
     *
     * @return tupian 图片
     */
    public String getTupian() {
        return this.tupian;
    }

    /**
     * 设置 图片
     *
     * @param tupian 图片
     */
    public void setTupian(String tupian) {
        this.tupian = tupian;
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
     * 获取 电话
     *
     * @return dianhua 电话
     */
    public String getDianhua() {
        return this.dianhua;
    }

    /**
     * 设置 电话
     *
     * @param dianhua 电话
     */
    public void setDianhua(String dianhua) {
        this.dianhua = dianhua;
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
