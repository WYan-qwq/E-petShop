package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class Register extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        TextView tv_title = findViewById(R.id.tv_title);
        tv_title.setText("注册");
        findViewById(R.id.iv_back).setOnClickListener(this);
        findViewById(R.id.login).setOnClickListener(this);

    }
    public void onClick(View v) {
        switch (v.getId())
        {
            case R.id.iv_back:
                finish();
                break;
            case R.id.login:
                Intent intent = new Intent(this, LoginActivity.class);
                startActivity(intent);
        }
    }
}
