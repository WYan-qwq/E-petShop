package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.petshop.utils.CartStorage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static com.example.petshop.app.MyApplication.getContext;

public class IteminfoActivity extends AppCompatActivity implements View.OnClickListener {
    private Dialog dialog;
    private GoodsBean goodsBean;
    private Bitmap bitmap;
    private ImageView img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iteminfo);
        TextView tv_title = findViewById(R.id.tv_title);
        tv_title.setText("商品详情");
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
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
    private void init() {
        img = (ImageView) findViewById(R.id.image);

        //展示在dialog上面的大图
        dialog = new Dialog(this,R.style.FullActivity);

        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = WindowManager.LayoutParams.MATCH_PARENT;
        attributes.height = WindowManager.LayoutParams.MATCH_PARENT;
        dialog.getWindow().setAttributes(attributes);

        img = getImageView();
        dialog.setContentView(img);

        //大图的点击事件（点击让他消失）
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

    }

    //动态的ImageView
    private ImageView getImageView(){
        ImageView imageView = new ImageView(this);

        //宽高
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        //imageView设置图片
        @SuppressLint("ResourceType") InputStream is = getResources().openRawResource(img.getImageAlpha());
//
        Drawable drawable = BitmapDrawable.createFromStream(is, null);
        imageView.setImageDrawable(drawable);

        return imageView;
    }


}
