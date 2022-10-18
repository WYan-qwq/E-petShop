package com.example.petshop;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petshop.adapter.PayAdapter;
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

public class PayActivity extends AppCompatActivity {

    private List<Order> data = new ArrayList<>();
    private RecyclerView mRecyclerView;
    private BaseUrl baseUrl = new BaseUrl();
    private Context mContext;
    private PayAdapter mPayAdapter;
    public static final String JSON_ORDER = "json_order";
    private int count;
    private float totalPrice;
    private TextView tvCount, tvTotal;
    private Button btPay;


    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_paying);
        tvCount = findViewById(R.id.pay_count);
        tvTotal = findViewById(R.id.pay_total);
        btPay = findViewById(R.id.to_pay);

        onResume();

        btPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Intent intent = getIntent();
                final String ids = (String) intent.getSerializableExtra("ids");
                FormBody pageForm = new FormBody.Builder()
                        .add("ids", ids)
                        .build();

                try{
                    OkHttpClient client = new OkHttpClient();
                    final Request request = new Request.Builder()
                            .url(baseUrl.getUrl() + "/qaq/update1")
                            .post(pageForm)
                            .build();

                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {

                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {
                            Intent intent1 = new Intent(PayActivity.this, PaySuccessfulAcitivity.class);
                            startActivity(intent1);

                        }
                    });
                }catch (Exception e){
                    //Toast.makeText(VideosActivity.this, e+"", Toast.LENGTH_SHORT).show();
                }

            }
        });

    }
    public void onResume(){
        super.onResume();
        count = data.size();
        totalPrice = 0;
        initData();
        initRecyclerview();
        tvCount.setText(count + "");
        String total = String.format("%.2f", totalPrice);
        tvTotal.setText(total);

    }

    private void initRecyclerview(){

        mPayAdapter = new PayAdapter(data, this);
        mRecyclerView=(RecyclerView) findViewById(R.id.recyclerView_paying);
        LinearLayoutManager manager=new LinearLayoutManager(this);
        mRecyclerView.setLayoutManager(manager);
        mRecyclerView.setAdapter(mPayAdapter);

    }

    private void initData(){
        Intent intent = getIntent();
        final String ids = (String) intent.getSerializableExtra("ids");
        FormBody pageForm = new FormBody.Builder()
                .add("ids", ids)
                .build();

        try{
            OkHttpClient client = new OkHttpClient();
            final Request request = new Request.Builder()
                    .url(baseUrl.getUrl() + "/qaq/page1")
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
                data = new Gson().fromJson(str_data, new TypeToken<List<Order>>(){}.getType());
            }

        }catch (Exception e){
            Log.i("ERRR2", e + "");
        }
        for (int i = 0; i < data.size(); i ++ ){
            totalPrice += data.get(i).getPrice() * data.get(i).getCount();
        }
    }




}
