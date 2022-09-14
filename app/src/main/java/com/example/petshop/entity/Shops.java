package com.example.petshop.entity;

public class Shops {
    private  String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String goodsname;

    private Float price;

    public String getGoodsname() {
        return goodsname;
    }

    public void setGoodsname(String goodsname) {
        this.goodsname = goodsname;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    private String description;

    private Integer amount;
    public byte[] getGoodspicture() {
        return goodspicture;
    }

    public void setGoodspicture(byte[] goodspicture) {
        this.goodspicture = goodspicture;
    }

    private byte[] goodspicture;
}
