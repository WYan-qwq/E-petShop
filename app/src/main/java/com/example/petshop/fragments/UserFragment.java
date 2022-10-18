package com.example.petshop.fragments;

import androidx.lifecycle.ViewModelProviders;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.petshop.AddAdressAcivity;
import com.example.petshop.AdressActivity;
import com.example.petshop.MainActivity;
import com.example.petshop.OrderPayActivity;
import com.example.petshop.R;

public class UserFragment extends Fragment {

    private UserViewModel mViewModel;
    private View root;
    private TextView address;
    private TextView orderPay;

    public static UserFragment newInstance() {
        return new UserFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        if (root == null) {
            root = inflater.inflate(R.layout.user_fragment, container, false);
        }

        address = root.findViewById(R.id.add_adress);
        orderPay = root.findViewById(R.id.paying);
        return root;

    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = ViewModelProviders.of(this).get(UserViewModel.class);
        // TODO: Use the ViewModel
        address.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(getActivity(), AdressActivity.class);
                    startActivity(intent);
                }catch (Exception e){
                    Log.i("ERRR", e + "");
                }

            }
        });
        orderPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent();
                intent.setClass(getActivity(), OrderPayActivity.class);
                startActivity(intent);
            }
        });

}

}
