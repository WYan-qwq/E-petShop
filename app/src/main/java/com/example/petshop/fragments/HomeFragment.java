package com.example.petshop.fragments;

import androidx.lifecycle.ViewModelProviders;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import com.example.petshop.QQloginActivity;
import com.example.petshop.entity.Goods;
import com.example.petshop.MainActivity;
import com.example.petshop.R;
import com.example.petshop.petListActivity;
import com.example.petshop.showshopActivity;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class HomeFragment extends Fragment {
    private HomeViewModel mViewModel;
    private ListView mLv;
    private Context mContext;
    private View root;
    private String urlStr = "http://10.22.178.166:8090/goods/page";
    private List<Goods> goodsList = null;
    String responseStr;
    private ArrayAdapter<String> GoodsListAdapter;
    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        root=inflater.inflate(R.layout.home_fragment, container, false);

        return inflater.inflate(R.layout.home_fragment, container, false);

    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = ViewModelProviders.of(this).get(HomeViewModel.class);
        // TODO: Use the ViewModel
        //final Bundle bundle = getActivity().getIntent().getExtras();
        //final String str = bundle.getString("uid");
        //System.out.println("22222222"+str+"4444444");
        Button button = (Button) getActivity().findViewById(R.id.button_pet);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getActivity(), petListActivity.class);
               // bundle.putString("uid",str);
                startActivity(intent);

            }
        });
        Button button1 = (Button) getActivity().findViewById(R.id.button2);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getActivity(), showshopActivity.class);
                startActivity(intent);
            }
        });
        //GoodsListAdapter = new ArrayAdapter<String>(root,goodsEntities);
        //mLv.setAdapter(GoodsListAdapter);
//
        //ListView listView = (ListView) root.findViewById(R.id.list);
        //listView.setAdapter(adapter);
    }

}
