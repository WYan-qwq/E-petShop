package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class Register extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        TextView tv_title = findViewById(R.id.tv_title);
        tv_title.setText("注册");
        findViewById(R.id.iv_back).setOnClickListener(this);
        findViewById(R.id.login).setOnClickListener(this);
        findViewById(R.id.register).setOnClickListener(this);

    }
    public void onClick(View v) {
        switch (v.getId())
        {
            case R.id.iv_back:
                finish();
                break;
            case R.id.login:
                final Intent intent = new Intent(this, LoginActivity.class);
                startActivity(intent);
                break;
            case R.id.register:
                EditText username_register= findViewById(R.id.username_register);
                EditText pwd_register = findViewById(R.id.pwd_register);
                EditText pwd_again = findViewById(R.id.pwd_again);
                RadioButton agree = findViewById(R.id.agree);

                String username = username_register.getText().toString();
                String password = pwd_register.getText().toString();
                String password1 = pwd_again.getText().toString();

                if (! agree.isActivated()){
                    Toast.makeText(Register.this, "请先勾选协议", Toast.LENGTH_SHORT).show();
                    break;
                }

                if (username.equals("") || username.equals(null)){
                    Toast.makeText(Register.this, "用户名不能为空", Toast.LENGTH_SHORT).show();
                    break;
                }

                if (password.equals("") || password.equals(null)){
                    Toast.makeText(Register.this, "密码不能为空", Toast.LENGTH_SHORT).show();
                    break;
                }

                if (! password.equals(password1)){
                    Toast.makeText(Register.this, "密码不一致", Toast.LENGTH_SHORT).show();
                    break;
                }
                try{

                    FormBody registerForm = new FormBody.Builder()
                            .add("username", username)
                            .add("password", password)
                            .build();

                    OkHttpClient client = new OkHttpClient();
                    BaseUrl baseUrl = new BaseUrl();

                    Request request = new Request.Builder()
                            .url(baseUrl.getUrl() + "/user/save")
                            .post(registerForm)
                            .build();

                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            Toast.makeText(Register.this, "error", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {

                            StringToResult stringToResult = new StringToResult();
                            Result result = new Result();
                            String str = response.body().string();
                            result = stringToResult.toResult(str);
                            if (result.isSuccess()){
                                handler.sendEmptyMessage(0);
                                Intent intent1 = new Intent(Register.this, LoginActivity.class);
                                startActivity(intent1);
                            }
                            else if (result.getMessage().equals("用户名已存在")){
                                handler.sendEmptyMessage(1);
                            }
                            else {
                                handler.sendEmptyMessage(2);
                            }

                        }
                    });

                }catch (Exception e){
                    Toast.makeText(Register.this, "error", Toast.LENGTH_SHORT).show();
                }

        }
    }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(Register.this,"注册成功", Toast.LENGTH_SHORT).show();

            else if (msg.what == 1)
                Toast.makeText(Register.this,"用户名已存在", Toast.LENGTH_SHORT).show();

            else if (msg.what == 2)
                Toast.makeText(Register.this,"error", Toast.LENGTH_SHORT).show();
        }

    };

}
