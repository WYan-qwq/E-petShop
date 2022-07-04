package com.example.petshop.entity;

public class Videos {
    //private static final long serialVersionUID = 1L;
    private String id;
    private String etc;

    /**
     * 视频路径
     */
    private String vpath;

    /**
     * 发表用户
     */
    private String userId;

    /**
     * 提到的商品
     */
    private String goodsId;

    /**
     * 视频描述
     */
    private String vdescribe;

    /**
     * 视频标题
     */
    private String vtitle;

    public String getvPath() {
        return vpath;
    }

    public String getVdescribe() {
        return vdescribe;
    }

    public String getVtitle() {
        return vtitle;
    }
}
