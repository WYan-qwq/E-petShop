package com.example.petshop.entity;

public class Cart {
    private String id;
    private String etc;
    private String goodId;
    private int count;
    private String goodName;
    private float price;
    private String userId;

    public String getId() {
        return id;
    }

    public float getPrice() {
        return price;
    }

    public String getUserId() {
        return userId;
    }

    public int getCount() {
        return count;
    }

    public String getGoodName() {
        return goodName;
    }

    public String getGoodId() {
        return goodId;
    }

    public String getEtc() {
        return etc;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setGoodName(String goodName) {
        this.goodName = goodName;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setEtc(String etc) {
        this.etc = etc;
    }
}
