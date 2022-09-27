package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.CartStorage;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class IteminfoActivity extends AppCompatActivity implements View.OnClickListener {
    private Dialog dialog;
    private GoodsBean goodsBean;
    private Bitmap bitmap;
    private ImageView img;
    private String name;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iteminfo);
        TextView tv_title = findViewById(R.id.tv_title);
        tv_title.setText("商品详情");
        Intent intent = getIntent();
        name = intent.getStringExtra("name");
        TextView Tvn = (TextView) findViewById(R.id.goodsname);
        Tvn.setText(name);
        String price = intent.getStringExtra("price");
        TextView Tvp = (TextView) findViewById(R.id.price);
        Tvp.setText(price);
        String des = intent.getStringExtra("description");
        TextView Tvd = (TextView) findViewById(R.id.description1);
        Tvd.setText(des);
        byte [] bis=intent.getByteArrayExtra("pic");
        img = (ImageView)findViewById(R.id.imageView1);
        petListActivity.ImageDispose imgedispose = new petListActivity.ImageDispose();
        BitmapFactory.Options opts = new BitmapFactory.Options();
        img.setImageBitmap(imgedispose.getPicFromBytes(bis,opts));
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
                break;
        }
    }
    public void add_discuss(View view){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("请填写评价评价");
        final EditText edit = new EditText(this);
        builder.setView(edit);
        builder.setPositiveButton("确定", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                String a = edit.getText().toString();//写入的评价
                if (a.equals("") || a.equals(null)){
                    Toast.makeText(IteminfoActivity.this, "评价不可以为空", Toast.LENGTH_SHORT).show();
                }
                SharedPreferences sPreferences = getSharedPreferences("config", MODE_PRIVATE);
                String uid = sPreferences.getString("login_email", "");//用户名
                String gid = name;
                System.out.println("=========="+uid+"=========");
                System.out.println("=========="+gid+"=========");
                try{

                    FormBody discussionForm = new FormBody.Builder()
                            .add("userid", uid)
                            .add("goodsid", gid)
                            .add("dis",a)
                            .build();

                    OkHttpClient client = new OkHttpClient();
                    BaseUrl baseUrl = new BaseUrl();

                    Request request = new Request.Builder()
                            .url(baseUrl.getUrl() + "/discussion/save")
                            .post(discussionForm)
                            .build();

                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            Toast.makeText(IteminfoActivity.this, "error", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {

                            StringToResult stringToResult = new StringToResult();
                            Result result = new Result();
                            String str = response.body().string();
                            result = stringToResult.toResult(str);
                            if (result.isSuccess()){

                            }
                            else if (result.getMessage().equals("用户名已存在")){

                            }
                            else {

                            }

                        }
                    });

                }catch (Exception e){
                    Toast.makeText(IteminfoActivity.this, "error", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("取消",null);
        builder.show();
    }





}
