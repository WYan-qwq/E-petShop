package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.example.petshop.utils.CartStorage;

import java.util.ArrayList;
import java.util.List;

public class IteminfoActivity extends AppCompatActivity implements View.OnClickListener {
    private GoodsBean goodsBean;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iteminfo);
        TextView tv_title = findViewById(R.id.tv_title);
        tv_title.setText("商品详情");
        findViewById(R.id.btn_addcart).setOnClickListener(this);
        findViewById(R.id.details).setOnClickListener(this);
    }

    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_addcart:
                CartStorage.getInstance().addData(goodsBean);
                Toast.makeText(this,"添加成功",Toast.LENGTH_SHORT);
                break;
            case R.id.details:
                Intent intent=new Intent(this, MerchantsActivity.class);
                startActivity(intent);
        }
    }
}
