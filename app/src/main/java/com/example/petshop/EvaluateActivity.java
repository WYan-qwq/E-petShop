package com.example.petshop;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petshop.entity.Order;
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

public class EvaluateActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final TextView tvId, tvName, tvCount, tvPrice, tvTime, tvDetail;
        Button button;

        setContentView(R.layout.order_back);
        tvId = findViewById(R.id.tv_back_id);
        tvName = findViewById(R.id.tv_back_good_name);
        tvCount = findViewById(R.id.tv_back_count);
        tvPrice = findViewById(R.id.tv_back_price);
        tvTime = findViewById(R.id.tv_back_time);
        tvDetail = findViewById(R.id.tv_back_detail);
        button = findViewById(R.id.bt_back);
        final EditText etDetail = findViewById(R.id.et_back);

        Intent intent = getIntent();
        Order order = new Order();
        order = (Order)intent.getSerializableExtra("order");

            tvId.setText(order.getId());
            tvName.setText(order.getGoodName());
            tvCount.setText(order.getCount() + "");
            tvPrice.setText(order.getPrice() * order.getCount() + "");
            tvTime.setText(order.getCreateTime());
            tvDetail.setText("请输入您的评价：");

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BaseUrl baseUrl = new BaseUrl();
                String details = etDetail.getText().toString();
                String orderId = tvId.getText().toString();
                FormBody formBody = new FormBody.Builder()
                        .add("orderId", orderId)
                        .add("details", details)
                        .build();
                try{

                    OkHttpClient client = new OkHttpClient();
                    final Request request = new Request.Builder()
                            .url(baseUrl.getUrl() + "/evaluate/save")
                            .post(formBody)
                            .build();
                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            handler.sendEmptyMessage(2);

                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {
                            Result result = new Result();
                            StringToResult stringToResult = new StringToResult();
                            String str = response.body().string();
                            result = stringToResult.toResult(str);
                            if (result.isSuccess()){
                                Intent intent1 = new Intent(EvaluateActivity.this, EvaluateSuccessfulAcitivity.class);
                                startActivity(intent1);

                            }
                            else {
                                handler.sendEmptyMessage(1);
                                finish();

                            }

                        }
                    });

                }catch (Exception e){
                    Log.i("error", e + "");
                }

            }
        });
    }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(EvaluateActivity.this,"评价成功", Toast.LENGTH_SHORT).show();

            else if (msg.what == 1)
                Toast.makeText(EvaluateActivity.this,"该订单已评价", Toast.LENGTH_SHORT).show();

            else if (msg.what == 2)
                Toast.makeText(EvaluateActivity.this,"error", Toast.LENGTH_SHORT).show();
        }

    };

}
