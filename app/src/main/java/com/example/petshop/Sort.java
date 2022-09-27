package com.example.petshop;

import com.example.petshop.entity.Goods;

import java.util.Comparator;

public class Sort implements Comparator<Goods> {
        @Override
        public int compare(Goods o1, Goods o2) {
            return o2.getAmount().compareTo(o1.getAmount());
        }
    }
