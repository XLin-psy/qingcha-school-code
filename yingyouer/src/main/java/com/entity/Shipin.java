package com.entity;


/**
 * @ClassName Shipin
 * @Description 早教课程模块实体层
 */
public class Shipin {
    //id列
    private Integer id;


    //名称
    private String biaoti;
    //封面
    private String image;
    //视频
    private String video;
    //类别
    private Integer leibieid;
    //介绍
    private String neirong;
    //点击量
    private Integer dianjicishu;
    //时间
    private String shijian;
    //父表：类别表leibie
    private Leibie leibie;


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
    * 获取 名称
    *
    * @return biaoti 名称
    */
    public String getBiaoti() {
        return this.biaoti;
    }

    /**
    * 设置 名称
    *
    * @param biaoti 名称
    */
    public void setBiaoti(String biaoti) {
        this.biaoti = biaoti;
    }
    /**
    * 获取 封面
    *
    * @return image 封面
    */
    public String getImage() {
        return this.image;
    }

    /**
    * 设置 封面
    *
    * @param image 封面
    */
    public void setImage(String image) {
        this.image = image;
    }
    /**
    * 获取 视频
    *
    * @return video 视频
    */
    public String getVideo() {
        return this.video;
    }

    /**
    * 设置 视频
    *
    * @param video 视频
    */
    public void setVideo(String video) {
        this.video = video;
    }
    /**
    * 获取 类别
    *
    * @return leibieid 类别
    */
    public Integer getLeibieid() {
        return this.leibieid;
    }

    /**
    * 设置 类别
    *
    * @param leibieid 类别
    */
    public void setLeibieid(Integer leibieid) {
        this.leibieid = leibieid;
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
    * 获取 点击量
    *
    * @return dianjicishu 点击量
    */
    public Integer getDianjicishu() {
        return this.dianjicishu;
    }

    /**
    * 设置 点击量
    *
    * @param dianjicishu 点击量
    */
    public void setDianjicishu(Integer dianjicishu) {
        this.dianjicishu = dianjicishu;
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
    * 获取 父表：类别表leibie
    *
    * @return leibie 父表：类别表leibie
    */
    public Leibie getLeibie() {
        return this.leibie;
    }

    /**
    * 设置 父表：类别表leibie
    *
    * @param leibie 父表：类别表leibie
    */
    public void setLeibie(Leibie leibie) {
        this.leibie = leibie;
    }

}
