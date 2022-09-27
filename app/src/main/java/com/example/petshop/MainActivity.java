package com.example.petshop;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.example.petshop.entity.Goods;
import com.example.petshop.utils.BaseUrl;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {
    private ListView mLv;
    private Context mContext;
    private String urlStr = "http://218.104.128.106:8090/goods/page";
    private List<Goods> goodsList = null;
    private Button getInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        NavController navController = Navigation.findNavController(this,R.id.fragment);
        AppBarConfiguration configuration =new AppBarConfiguration.Builder(bottomNavigationView.getMenu()).build();
        NavigationUI.setupActionBarWithNavController(this,navController,configuration);
        NavigationUI.setupWithNavController(bottomNavigationView,navController);
        getJsonData();
        //final Bundle bundle = this.getIntent().getExtras();
        //final String str = bundle.getString("uid");
        //System.out.println("22222222"+str+"4444444");
        mContext = this;
    }
    private void getJsonData(){
        OkHttpClient mOkHttpClient = new OkHttpClient();
        final Request request = new Request.Builder().url(urlStr).build();
        Call call = mOkHttpClient.newCall(request);
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.v("Fail",e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String responseStr = response.body().string();
                List<Goods> goodsEntities = new ArrayList<>();
                goodsEntities = com.alibaba.fastjson.JSONArray.parseArray(responseStr,Goods.class);
                Message msg = mHandler.obtainMessage();
                msg.obj = goodsEntities;
                mHandler.sendMessage(msg);
            }
        });
    }private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            goodsList = (List<Goods>) msg.obj;
            if (null != goodsList) {
                mLv.setVisibility(View.VISIBLE);
                MyAdapter adapter = new MyAdapter(mContext, goodsList);
                mLv.setAdapter(adapter);
            }
        }
    };
        private class MyAdapter extends BaseAdapter {

            private List<Goods> goodsEntities = new ArrayList<>();
            private Context context;

            public MyAdapter(Context context,List<Goods> goodsEntities){
                this.context = context;
                this.goodsEntities = goodsEntities;
            }

            @Override
            public int getCount() {
                if(goodsEntities.size() != 0){
                    return goodsEntities.size();
                }else{
                    return 0;
                }
            }

            @Override
            public Object getItem(int i) {
                if(goodsEntities.size() != 0){
                    return goodsEntities.get(i);
                }else{
                    return null;
                }
            }

            @Override
            public long getItemId(int i) {
                return i;
            }

            @Override
            public View getView(int i, View view, ViewGroup viewGroup) {
                ViewHolder mViewHolder = null;
                if(null == view){
                    mViewHolder = new ViewHolder();
                    view = LayoutInflater.from(mContext).inflate(R.layout.text,null);
                    mViewHolder.mTvName = (TextView) view.findViewById(R.id.goodsname);
                    mViewHolder.mTvdescrption = (TextView) view.findViewById(R.id.description);
                    view.setTag(mViewHolder);
                }else{
                    mViewHolder = (ViewHolder) view.getTag();
                }

                Goods goods = goodsEntities.get(i);
                mViewHolder.mTvName.setText(goods.getGoodsname());
                mViewHolder.mTvdescrption.setText(goods.getDescription());

                return view;
            }
        }

        private class ViewHolder{
            private TextView mTvName,mTvdescrption;
        }
    }
