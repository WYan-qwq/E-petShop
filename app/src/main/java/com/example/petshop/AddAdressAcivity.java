package com.example.petshop;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petshop.utils.BaseUrl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


public class AddAdressAcivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {

        Resources res = getResources();
        String[] province = res.getStringArray(R.array.ary_provinces);

        String[] fujian=res.getStringArray(R.array.ary_fujian);
        String[] anhui = res.getStringArray(R.array.ary_anhui);
        String[] beijing = res.getStringArray(R.array.ary_beijing);


        final String[] fuzhou = res.getStringArray(R.array.ary_fuzhou);
        String[] xiamen = res.getStringArray(R.array.ary_xiamen);
        String[] anqing = res.getStringArray(R.array.ary_anqing);
        final String[] haozhou= res.getStringArray(R.array.ary_haozhou);
        String[] beijingshi = res.getStringArray(R.array.ary_beijingshi);

        List list = new ArrayList();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_adress);

        final Spinner sp_provinces = findViewById(R.id.sp_provinces);
        final Spinner sp_city = findViewById(R.id.sp_city);
        final Spinner sp_area = findViewById(R.id.sp_area);
        final Button confirm = findViewById(R.id.confirm_add);

        final EditText et_name = findViewById(R.id.confirm_name);
        final EditText et_phone = findViewById(R.id.confirm_phone);
        final EditText et_adress = findViewById(R.id.confirm_adress);


        final ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, province);
        sp_provinces.setAdapter(adapter);

        final ArrayAdapter<String> cFujian = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, fujian);
        final ArrayAdapter<String> cAnhui = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, anhui);
        final ArrayAdapter<String> cBeijing = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, beijing);

        final ArrayAdapter<String> cFuzhou = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, fuzhou);
        final ArrayAdapter<String> cXiamen = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, xiamen);
        final ArrayAdapter<String> cAnqing = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, anqing);
        final ArrayAdapter<String> cHaozhou = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, haozhou);
        final ArrayAdapter<String> cBeijingshi = new ArrayAdapter<String>(this, android.R.layout.simple_expandable_list_item_1, beijingshi);

        sp_provinces.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    //String text= sp_provinces.getItemAtPosition(i).toString();
                    //Toast.makeText(AddAdressAcivity.this, list.get(i), Toast.LENGTH_SHORT).show();
                    if (i == 0){
                        sp_city.setAdapter(cFujian);
                        sp_city.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                            @Override
                            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                                if (i == 0){
                                    sp_area.setAdapter(cFuzhou);
                                }
                                else if(i == 1){
                                    sp_area.setAdapter(cXiamen);
                                }
                            }

                            @Override
                            public void onNothingSelected(AdapterView<?> adapterView) {

                            }
                        });
                    }
                    else if (i == 1){
                        sp_city.setAdapter(cAnhui);
                        sp_city.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                            @Override
                            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                                if (i == 0){
                                    sp_area.setAdapter(cAnqing);
                                }
                                else if(i == 1){
                                    sp_area.setAdapter(cHaozhou);
                                }
                            }

                            @Override
                            public void onNothingSelected(AdapterView<?> adapterView) {

                            }
                        });
                    }

                    else if (i == 2){
                        sp_city.setAdapter(cBeijing);
                        sp_city.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                            @Override
                            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                                    sp_area.setAdapter(cBeijingshi);
                            }

                            @Override
                            public void onNothingSelected(AdapterView<?> adapterView) {

                            }
                        });
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userName = et_name.getText().toString();
                String phone = et_phone.getText().toString();
                String adress = et_adress.getText().toString();

                String ad1 = sp_provinces.getSelectedItem().toString();
                String ad2 = sp_city.getSelectedItem().toString();
                String ad3 = sp_area.getSelectedItem().toString();

                String ad = ad1 + "-" + ad2 + "-" + ad3;

                if (userName == null || userName.length() == 0){
                    handler.sendEmptyMessage(1);
                    return;
                }

                if (phone == null || phone.length() == 0){
                    handler.sendEmptyMessage(2);
                    return;
                }

                if (adress == null || adress.length() == 0){
                    handler.sendEmptyMessage(3);
                    return;
                }

                FormBody addForm = new FormBody.Builder()
                        .add("userName", userName+"")
                        .add("userPhone", phone)
                        .add("area", ad)
                        .add("detailArea", adress)
                        .build();
                Log.i("ERRR", "1");
                try{
                    OkHttpClient client = new OkHttpClient();
                    BaseUrl baseUrl = new BaseUrl();
                    final Request request = new Request.Builder()
                            .url(baseUrl.getUrl() +"/adress/save")
                            .post(addForm)
                            .build();

                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            Log.i("ERRR1", e + "");

                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {
                            handler.sendEmptyMessage(0);
//                            Intent intent = new Intent();
//                            intent.setClass(AddAdressAcivity.this, AdressActivity.class);
//                            startActivity(intent);
                            finish();

                        }
                    });

                }catch (Exception e){
                    Log.i("ERRR", e + "");
                }
            }
        });

        }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(AddAdressAcivity.this,"添加成功", Toast.LENGTH_SHORT).show();
            else if (msg.what == 1)
                Toast.makeText(AddAdressAcivity.this,"请输入收货人姓名", Toast.LENGTH_SHORT).show();
            else if (msg.what == 2)
                Toast.makeText(AddAdressAcivity.this,"请输入收货人电话号码", Toast.LENGTH_SHORT).show();
            else if (msg.what == 3)
                Toast.makeText(AddAdressAcivity.this,"请输入详细地址", Toast.LENGTH_SHORT).show();
        }

    };


    }
