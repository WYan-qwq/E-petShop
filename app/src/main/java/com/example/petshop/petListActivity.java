package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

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
import android.widget.ListView;
import android.widget.TextView;

import com.example.petshop.entity.Goods;
import com.example.petshop.utils.BaseUrl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class petListActivity extends AppCompatActivity {
    private ListView mLv;
    private Context mContext;
    private String urlStr = "http://192.168.10.27:8090/goods/page";
    private List<Goods> goodsList = null;
    private Bundle bundle;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_list);
        mLv = findViewById(R.id.petlist);
        getJsonData();
        mContext = this;
        mLv.setOnItemClickListener(new AdapterView.OnItemClickListener(){

            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent=new Intent(petListActivity.this, IteminfoActivity.class);
                startActivity(intent);
            }
        });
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
    }
    private Handler mHandler = new Handler(){
        @Override
        public void handleMessage(Message msg) {
            goodsList = (List<Goods>)msg.obj;
            if(null != goodsList){
                mLv.setVisibility(View.VISIBLE);
                MyAdapter adapter = new MyAdapter(mContext,goodsList);
                mLv.setAdapter(adapter);
            }
        }
    };
    private class MyAdapter extends BaseAdapter {

        private List<Goods> goodsEntities = new ArrayList<>();
        private Context context;

        public MyAdapter(Context context,List<Goods> goodEntities){
            this.context = context;
            this.goodsEntities = goodEntities;
        }@Override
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
                view = LayoutInflater.from(mContext).inflate(R.layout.item,null);
                mViewHolder.mTvName = (TextView) view.findViewById(R.id.goodsname);
                mViewHolder.mTvDe = (TextView) view.findViewById(R.id.description);
                mViewHolder.mTvAm = (TextView)view.findViewById(R.id.amount);
                view.setTag(mViewHolder);
            }else{
                mViewHolder = (ViewHolder) view.getTag();
            }

            Goods goods= goodsEntities.get(i);
            mViewHolder.mTvName.setText(goods.getGoodsname());
            System.out.println("**********"+mViewHolder.mTvName.getText()+"************");
            mViewHolder.mTvDe.setText(String.valueOf(goods.getDescription()));
            System.out.println("**********"+mViewHolder.mTvDe.getText()+"************");
            mViewHolder.mTvAm.setText("月销："+String.valueOf(goods.getAmount())+"件");
            return view;
        }
    }

    private class ViewHolder{
        private TextView mTvName,mTvDe,mTvAm;
    }


}
