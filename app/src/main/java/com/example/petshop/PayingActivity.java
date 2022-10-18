package com.example.petshop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petshop.entity.Order;

public class PayingActivity  extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tvId, tvName, tvCount, tvPrice, tvTime, tvDetail;
        Button button;

        setContentView(R.layout.order_back);
        tvId = findViewById(R.id.tv_back_id);
        tvName = findViewById(R.id.tv_back_good_name);
        tvCount = findViewById(R.id.tv_back_count);
        tvPrice = findViewById(R.id.tv_back_price);
        tvTime = findViewById(R.id.tv_back_time);
        tvDetail = findViewById(R.id.tv_back_detail);
        EditText editText = findViewById(R.id.et_back);
        button = findViewById(R.id.bt_back);

        tvDetail.setVisibility(View.INVISIBLE);
        editText.setVisibility(View.INVISIBLE);
        button.setText("确认支付");

        Intent intent = getIntent();
        Order order = new Order();
        order = (Order)intent.getSerializableExtra("order");
        if (order != null){
            tvId.setText(order.getId());
            tvName.setText(order.getGoodName());
            tvCount.setText(order.getCount() + "");
            tvPrice.setText(order.getPrice() * order.getCount() + "");
            tvTime.setText(order.getCreateTime());

        }
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
    }
}
