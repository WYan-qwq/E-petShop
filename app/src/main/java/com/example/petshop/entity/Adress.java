package com.example.petshop.entity;

public class Adress {
    //private static final long serialVersionUID = 1L;
    private String id;
    private String etc;

    private String userId;

    private String userName;

    private String userPhone;

    private String area;

    private String detailArea;

    public String getUserName() {
        return userName;
    }

    public String getUserPhone() {
        return userPhone;
    }

    public String getArea() {
        return area;
    }

    public String getDetailArea() {
        return detailArea;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getId() {
        return id;
    }
}
