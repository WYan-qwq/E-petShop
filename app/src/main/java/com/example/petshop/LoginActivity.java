package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;
import com.example.petshop.utils.save;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        TextView tv_title = findViewById(R.id.tv_title);
        tv_title.setText("登陆");
        final EditText userName = (EditText)findViewById(R.id.userName);
        final EditText pwd = findViewById(R.id.pwd);
        Button login = (Button)findViewById(R.id.btn_log);
        TextView register = findViewById(R.id.register);

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, Register.class);
                startActivity(intent);
            }
        });
        TextView register1 = findViewById(R.id.QQlogin);

        register1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, QQloginActivity.class);
                startActivity(intent);
            }
        });

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final String username = userName.getText().toString();
                String password = pwd.getText().toString();
                FormBody userForm = new FormBody.Builder()
                        .add("username", username+"")
                        .add("password", password)
                        .build();
                try{
                    OkHttpClient client = new OkHttpClient();
                    BaseUrl baseUrl = new BaseUrl();
                    final Request request = new Request.Builder()
                            .url(baseUrl.getUrl() +"/user/login")
                            .post(userForm)
                            .build();
                    //Log.i("xxx", userForm + "");
                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            Log.i("xxx", e+"");
                            handler.sendEmptyMessage(4);
                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {

                            StringToResult stringToResult = new StringToResult();
                            Result result = new Result();
                            String str = response.body().string();
                            result = stringToResult.toResult(str);

                            if (result.isSuccess()){
                                String token = result.getData().toString();
                                if (token.length() > 12){
                                    token = token.substring(10, token.length() - 2);
                                    SharedPreferences sharedPreferences = getSharedPreferences("myConfig", Context.MODE_PRIVATE);
                                    SharedPreferences.Editor editor = sharedPreferences.edit();//获取编辑器
                                    editor.putString("token", token);
                                    editor.commit();//提交修改
                                }
                                else {
                                    handler.sendEmptyMessage(4);
                                    return;
                                }
                                handler.sendEmptyMessage(0);
                                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                //intent.putExtra("uid", username);
                                save.saveUserInfo(LoginActivity.this,username);
                                startActivity(intent);

                            }
                            else if (result.getMessage().equals("密码不正确")){
                                handler.sendEmptyMessage(1);
                            }
                            else if (result.getMessage().equals("用户名不存在")){
                                handler.sendEmptyMessage(2);
                            }
                            else {
                                handler.sendEmptyMessage(4);
                            }

                        }
                    });
                }catch (Exception e){
                    Toast.makeText(LoginActivity.this, "error", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(LoginActivity.this,"登陆成功", Toast.LENGTH_SHORT).show();

            else if (msg.what == 1)
                Toast.makeText(LoginActivity.this,"密码不正确", Toast.LENGTH_SHORT).show();

            else if (msg.what == 2)
                Toast.makeText(LoginActivity.this,"用户名不存在", Toast.LENGTH_SHORT).show();

            else if (msg.what == 4)
                Toast.makeText(LoginActivity.this,"error", Toast.LENGTH_SHORT).show();
        }

    };

}
