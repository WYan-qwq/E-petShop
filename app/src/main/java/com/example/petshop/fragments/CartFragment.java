package com.example.petshop.fragments;


import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.petshop.GoodsBean;
import com.example.petshop.MainActivity;
import com.example.petshop.R;
import com.example.petshop.utils.CartStorage;

import java.util.List;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class CartFragment extends Fragment  {
    private View view;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.cart_fragment, container, false);
        }
        return view;
    }

}
