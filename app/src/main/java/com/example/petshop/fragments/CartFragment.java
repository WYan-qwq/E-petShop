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

public class CartFragment extends Fragment implements View.OnClickListener {

    private CartViewModel mViewModel;
    private TextView tv_num;
    private int value = 1;
    private int maxvalue = 1;
    private int minvalue = 5;
    private View root;

    public static CartFragment newInstance() {
        return new CartFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        if (root == null) {
            root = inflater.inflate(R.layout.cart_fragment, container, false);
        }

        tv_num = root.findViewById(R.id.tv_num);
//        root.findViewById(R.id.iv_add).setOnClickListener(this);
//        root.findViewById(R.id.iv_sub).setOnClickListener(this);

       //initData();
        return root;
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        int value = getValue();
        setValue(value);
        getActivity().findViewById(R.id.iv_add).setOnClickListener(this);
        getActivity().findViewById(R.id.btn_empty).setOnClickListener(this);
    }

    public void initData() {
        List<GoodsBean> goodsBeanList = CartStorage.getInstance().getAllData();
        for (int i = 0; i < goodsBeanList.size(); i++) {
            Log.e(TAG, goodsBeanList.get(i).toString());
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_sub:
                subNumber();
                Log.e(TAG,"111");
                break;
            case R.id.iv_add:
                addNumber();
                Log.e(TAG,"111");
                break;
        }
    }

    private void addNumber() {
        if (value < maxvalue) {
            value++;
        }
        setValue(value);
        if (onNumberChangeListener != null) {
            onNumberChangeListener.onNumberChangeListener(value);
        }
    }

    private void subNumber() {
        if (value > minvalue) {
            value--;
        }
        setValue(value);
        if (onNumberChangeListener != null) {
            onNumberChangeListener.onNumberChangeListener(value);
        }
    }

    public int getMaxvalue() {
        return maxvalue;
    }

    public void setMaxvalue(int maxvalue) {
        this.maxvalue = maxvalue;
    }

    public int getValue() {
        String valueStr = tv_num.getText().toString().trim();
        if (!TextUtils.isEmpty(valueStr)) {
            value = Integer.parseInt(valueStr);
        }
        return value;
    }

    public void setValue(int value) {
        this.value = value;
        tv_num.setText(value + "");
    }

    public int getMinvalue() {
        return minvalue;
    }

    public void setMinvalue(int minvalue) {
        this.minvalue = minvalue;
    }

    public interface onNumberChangeListener {
        public void onNumberChangeListener(int value);
    }

    private onNumberChangeListener onNumberChangeListener;

    public void setOnNumberChangeListener(onNumberChangeListener onNumberChangeListener) {
        this.onNumberChangeListener = onNumberChangeListener;
    }
}
