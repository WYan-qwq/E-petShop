package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import org.jetbrains.annotations.NotNull;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportActionBar().setTitle("登录");
        final EditText userName = (EditText)findViewById(R.id.userName);
        final EditText pwd = findViewById(R.id.pwd);
        Button login = (Button)findViewById(R.id.login);

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = userName.getText().toString();
                String password = pwd.getText().toString();
                //String ahh = "userName=" + id + "&password=" + password;
                FormBody userForm = new FormBody.Builder()
                        .add("userName", id + "")
                        .add("password", password + "")
                        .build();
                try {
                    OkHttpClient client = new OkHttpClient();
                    Request request = new Request.Builder()
                            .url("http://172.24.102.43:8080/login")
                            .post(userForm)
                            .build();
                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(@NotNull Call call, @NotNull IOException e) {

                        }

                        @Override
                        public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {

                            Log.i("xxx","一、链接的消息"+response.message());
                            if(response.isSuccessful()){
                                Log.i("xxx","二、链接成功获取的内容"+response.body().string());
                            }
                        }
                    });
                }catch (Exception e){
                    Toast.makeText(MainActivity.this,"error", Toast.LENGTH_SHORT).show();

            }

            }
        });
    }
}
