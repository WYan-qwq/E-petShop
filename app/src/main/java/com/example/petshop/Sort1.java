package com.example.petshop;

import com.example.petshop.entity.Shops;

import java.util.Comparator;

public class Sort1 implements Comparator<Shops> {
    @Override
    public int compare(Shops o1, Shops o2) {
        return o2.getAmount().compareTo(o1.getAmount());
    }
}
