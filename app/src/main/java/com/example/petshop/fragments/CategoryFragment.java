package com.example.petshop.fragments;

import androidx.lifecycle.ViewModelProviders;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.petshop.MapActivity;
import com.example.petshop.R;
import com.example.petshop.adapter.MyFragmentStVpTitleAdapter;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public  class CategoryFragment extends Fragment implements View.OnClickListener {
    private View root;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        if (root == null) {
            root = inflater.inflate(R.layout.category_fragment, container, false);
        }
        root.findViewById(R.id.btn_map).setOnClickListener(this);

        return root;

    }

    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_map:
                Intent intent = new Intent(getActivity(), MapActivity.class);
                startActivity(intent);
                break;
        }
    }
}
