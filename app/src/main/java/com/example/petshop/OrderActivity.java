package com.example.petshop;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.example.petshop.adapter.PageAdapter;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity implements TabLayout.OnTabSelectedListener, View.OnClickListener {
    private TabLayout tab_title;
    private ViewPager vp_pager;
    private ArrayList<String> list = new ArrayList<>();
    private ImageView image_view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        image_view = findViewById(R.id.image_view);
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        //替换系统自带的toolbar
        setSupportActionBar(toolbar);
        list.add("全部");
        list.add("待支付");
        list.add("待发货");
        list.add("待收货");
        list.add("已完成");
        initTabLayout();
        //初始化标签翻页
        initTabViewpager();
        image_view.setOnClickListener(this);
    }

    private void initTabViewpager() {
        vp_pager = findViewById(R.id.vp_pager);
        //构建商品翻页的适配器
        PageAdapter pagerAdapter = new PageAdapter(getSupportFragmentManager(), list);
        //设置商品翻页适配器
        vp_pager.setAdapter(pagerAdapter);
        //添加页面变更监听器
        vp_pager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() {
            @Override
            public void onPageSelected(int position) {
                //选中tab_title指定的标签
                tab_title.getTabAt(position).select();
            }
        });
    }

    private void initTabLayout() {
        tab_title = findViewById(R.id.tab_title);
        //添加指定的文字标签
        tab_title.addTab(tab_title.newTab().setText(list.get(0)));
        tab_title.addTab(tab_title.newTab().setText(list.get(1)));
        tab_title.addTab(tab_title.newTab().setText(list.get(2)));
        tab_title.addTab(tab_title.newTab().setText(list.get(3)));
        tab_title.addTab(tab_title.newTab().setText(list.get(4)));
        //标签选中监听器
        tab_title.addOnTabSelectedListener(this);
    }

    //在标签选中时触发
    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        //让viewpager显示指定位置的页面
        vp_pager.setCurrentItem(tab.getPosition());
    }

    //在标签取消选中时触发
    @Override
    public void onTabUnselected(TabLayout.Tab tab) {

    }

    //在标签被重复选中时触发
    @Override
    public void onTabReselected(TabLayout.Tab tab) {

    }

    //退出本页面
    @Override
    public void onClick(View v) {
        finish();
    }
}