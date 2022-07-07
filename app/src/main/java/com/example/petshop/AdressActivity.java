package com.example.petshop;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petshop.adapter.AdressAdapter;
import com.example.petshop.entity.Adress;
import com.example.petshop.entity.Videos;
import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.CacheUtils;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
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

public class AdressActivity extends AppCompatActivity {

    private List<Adress> data=new ArrayList<>();
    private RecyclerView mRecyclerView;
    private BaseUrl baseUrl = new BaseUrl();
    public static final String JSON_ADRESS = "json_adress";
    private Context mContext;
    private AdressAdapter mAdressAdapter;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adress);

        //onResume();
    }

    public void add(View view){
        Intent intent = new Intent();
        intent.setClass(AdressActivity.this, AddAdressAcivity.class);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();

        initList();

        mAdressAdapter = new AdressAdapter(data, this);
        mRecyclerView=(RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager manager=new LinearLayoutManager(this);
        mRecyclerView.setLayoutManager(manager);
        mRecyclerView.setAdapter(mAdressAdapter);
    }

    private void initList(){
        SharedPreferences sharedPreferences1 = getSharedPreferences("myConfig", Context.MODE_PRIVATE);
        String token = sharedPreferences1.getString("token", null);
        FormBody pageForm = new FormBody.Builder()
                .add("token", token)
                .build();
        try{
            OkHttpClient client = new OkHttpClient();
            final Request request = new Request.Builder()
                    .url(baseUrl.getUrl() + "/adress/page")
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

                        SharedPreferences.Editor editor = getSharedPreferences(JSON_ADRESS, 0).edit();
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
            SharedPreferences sharedPreferences = getSharedPreferences(JSON_ADRESS, 0);
            String str_data = sharedPreferences.getString("str", null);
            Gson gson = new Gson();
            List<Adress> listT = new ArrayList<>();
            if (!TextUtils.isEmpty(str_data)){
                data = new Gson().fromJson(str_data, new TypeToken<List<Adress>>(){}.getType());
            }
        }catch (Exception e){
            Log.i("ERRR2", e + "");
        }

    }

}
