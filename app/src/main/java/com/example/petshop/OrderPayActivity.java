package com.example.petshop;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petshop.adapter.OrderAdapter;
import com.example.petshop.entity.Order;
import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import static com.example.petshop.app.MyApplication.getContext;

public class OrderPayActivity extends AppCompatActivity {

    private List<Order> dataAll = new ArrayList<>();
    private List<Order> data = new ArrayList<>();
    private RecyclerView mRecyclerView;
    private BaseUrl baseUrl = new BaseUrl();
    private Context mContext;
    private OrderAdapter mOrderAdapter;
    private Button btAll, bt_paying, bt_payed, bt_sending, bt_evaluate;
    public static final String JSON_ORDER = "json_order";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        initData();
        reData(0);
        initRecyclerview();

    }
    public void onResume(){
        super.onResume();
        initData();
        reData(0);
        initRecyclerview();
    }

    //0 待付款
    public void btPaying(View view){
        initData();
        reData(0);
        initRecyclerview();

    }
    //1 代发货
    public void btSending(View view){
        initData();
        reData(1);
        initRecyclerview();

    }
    //2 待收货
    public void btSended(View view){
        initData();
        reData(2);
        initRecyclerview();

    }
    //3 待评价
    public void btEvaluate(View view){
        initData();
        reData(3);
        initRecyclerview();

    }
    //4 已完成
    public void btComplete(View view){
        initData();
        reData(4);
        initRecyclerview();

    }

    private void reData(int state){
        data.clear();
        for (int i = 0; i < dataAll.size(); i ++){
            if (dataAll.get(i).getState() == state){
                data.add(dataAll.get(i));
            }
        }
    }

    private void initRecyclerview(){

        mOrderAdapter = new OrderAdapter(data, this);
        mRecyclerView=(RecyclerView) findViewById(R.id.recyclerView_order);
        LinearLayoutManager manager=new LinearLayoutManager(this);
        mRecyclerView.setLayoutManager(manager);
        mRecyclerView.setAdapter(mOrderAdapter);

    }

    private void initData(){
        SharedPreferences sharedPreferences1 = getSharedPreferences("myConfig", Context.MODE_PRIVATE);
        String token = sharedPreferences1.getString("token", null);
        FormBody pageForm = new FormBody.Builder()
                .add("token", token)
                .build();
        try{
            OkHttpClient client = new OkHttpClient();
            final Request request = new Request.Builder()
                    .url(baseUrl.getUrl() + "/qaq/page")
                    .post(pageForm)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {

                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    try{
                        StringToResult stringToResult = new StringToResult();
                        Result result = new Result();
                        String str_json = response.body().string();
                        result = stringToResult.toResult(str_json);
                        String str_data = result.getData().toString();

                        SharedPreferences.Editor editor = getSharedPreferences(JSON_ORDER, 0).edit();
                        editor.remove("str");
                        editor.putString("str", str_data);
                        editor.commit();


                    }catch (Exception e){
                        Log.i("ERRR1", e + "");
                    }

                }
            });
        }catch (Exception e){
            //Toast.makeText(VideosActivity.this, e+"", Toast.LENGTH_SHORT).show();
        }
        try{
            SharedPreferences sharedPreferences = getSharedPreferences(JSON_ORDER, 0);
            String str_data = sharedPreferences.getString("str", null);
            Gson gson = new Gson();
            List<Order> listT = new ArrayList<>();
            if (!TextUtils.isEmpty(str_data)){
                dataAll = new Gson().fromJson(str_data, new TypeToken<List<Order>>(){}.getType());
            }

        }catch (Exception e){
            Log.i("ERRR2", e + "");
        }
    }

}
