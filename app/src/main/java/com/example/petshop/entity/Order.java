package com.example.petshop.entity;

import java.io.Serializable;

public class Order implements Serializable {
    private String id;
    private String etc;
    private String userId;
    private String goodId;
    private int state;
    private String goodName;
    private String createTime;
    private Float price;
    private int count;
    private String cartId;


    public Integer getState() {
        return state;
    }

    public String getGoodName() {
        return goodName;
    }

    public String getUserId() {
        return userId;
    }

    public String getGoodId() {
        return goodId;
    }

    public String getId() {
        return id;
    }

    public Float getPrice() {
        return price;
    }

    public int getCount() {
        return count;
    }

    public String getCreateTime() {
        return createTime;
    }

    public String getCartId() {
        return cartId;
    }

    public void setGoodName(String goodName) {
        this.goodName = goodName;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setGoodId(String goodId) {
        this.goodId = goodId;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setEtc(String etc) {
        this.etc = etc;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
