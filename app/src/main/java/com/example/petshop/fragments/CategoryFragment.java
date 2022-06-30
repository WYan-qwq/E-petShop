package com.example.petshop.fragments;

import androidx.lifecycle.ViewModelProviders;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.petshop.R;
import com.example.petshop.adapter.MyFragmentStVpTitleAdapter;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class CategoryFragment extends Fragment {

    private CategoryViewModel mViewModel;
    private ViewPager mViewPager;
    private TabLayout mTabLayout;

    private MyFragmentStVpTitleAdapter mStVpTitleAdapter;
    private List<Fragment> mFragmentList;
    private List<String> mTitleList;

    public static CategoryFragment newInstance() {
        return new CategoryFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.category_fragment, container, false);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = ViewModelProviders.of(this).get(CategoryViewModel.class);
        // TODO: Use the ViewModel
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mViewPager = view.findViewById(R.id.vp_category);
        mTabLayout = view.findViewById(R.id.tab_layout);

        initData();
        mStVpTitleAdapter = new MyFragmentStVpTitleAdapter(getChildFragmentManager(),mFragmentList,
                mTitleList);
        mViewPager.setAdapter(mStVpTitleAdapter);
        mTabLayout.setupWithViewPager(mViewPager);
    }

    private void initData() {

        mFragmentList = new ArrayList<>();
        BlankFragment blankFragment = BlankFragment.newInstance("猫", "");
        BlankFragment blankFragment1 = BlankFragment.newInstance("狗", "");
        BlankFragment blankFragment2 = BlankFragment.newInstance("周边", "");
        mFragmentList.add(blankFragment);
        mFragmentList.add(blankFragment1);
        mFragmentList.add(blankFragment2);

        mTitleList = new ArrayList<>();
        mTitleList.add("猫");
        mTitleList.add("狗");
        mTitleList.add("周边");
    }

}
