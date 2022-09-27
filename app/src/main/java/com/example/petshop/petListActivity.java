package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import com.example.petshop.entity.Goods;
import com.example.petshop.utils.BaseUrl;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class petListActivity extends AppCompatActivity {
    private ListView mLv;
    private Context mContext;
    BaseUrl baseUrl = new BaseUrl();
    private String urlStr = baseUrl.getUrl()+"/goods/page";
    private List<Goods> goodsList = null;
    private Bundle bundle;
    private String receive_msg;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getJsonData();
        setContentView(R.layout.activity_pet_list);
        mLv = findViewById(R.id.petlist);
        mContext = this;
        //Intent intent1=getIntent();
        //Bundle bundle=intent1.getExtras();
        //String name=bundle.getString("uid");
        //System.out.println("用户是："+name);
        mLv.setOnItemClickListener(new AdapterView.OnItemClickListener(){

            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent=new Intent(petListActivity.this, IteminfoActivity.class);
                intent.putExtra("name",goodsList.get(position).getGoodsname());
                intent.putExtra("price",goodsList.get(position).getPrice());
                intent.putExtra("description",goodsList.get(position).getDescription());
                intent.putExtra("pic",goodsList.get(position).getPic());
                startActivity(intent);
            }
        });
    }
    private void getJsonData(){
        OkHttpClient mOkHttpClient = new OkHttpClient();
        final Request request = new Request.Builder().url(urlStr).build();
        Call call = mOkHttpClient.newCall(request);
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.v("Fail",e.getMessage());
            }
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String responseStr = response.body().string();
                List<Goods> goodsEntities = new ArrayList<>();
                goodsEntities = com.alibaba.fastjson.JSONArray.parseArray(responseStr,Goods.class);
                Message msg = mHandler.obtainMessage();
                msg.obj = goodsEntities;
                mHandler.sendMessage(msg);
            }
        });
    }
    private Handler mHandler = new Handler(){
        @Override
        public void handleMessage(Message msg) {
            goodsList = (List<Goods>)msg.obj;
            if(null != goodsList){
                mLv.setVisibility(View.VISIBLE);
                MyAdapter adapter = new MyAdapter(mContext,goodsList);
                Collections.sort(goodsList,new Sort());
                mLv.setAdapter(adapter);
            }
        }
    };
    private class MyAdapter extends BaseAdapter {

        private List<Goods> goodsEntities = new ArrayList<>();
        private Context context;

        public MyAdapter(Context context,List<Goods> goodEntities){
            this.context = context;
            this.goodsEntities = goodEntities;
        }@Override
        public int getCount() {
            if(goodsEntities.size() != 0){
                return goodsEntities.size();
            }else{
                return 0;
            }
        }

        @Override
        public Object getItem(int i) {
            if(goodsEntities.size() != 0){
                return goodsEntities.get(i);
            }else{
                return null;
            }
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder mViewHolder = null;
            if(null == view){
                mViewHolder = new ViewHolder();
                view = LayoutInflater.from(mContext).inflate(R.layout.item,null);
                mViewHolder.mTvName = (TextView) view.findViewById(R.id.goodsname);
                mViewHolder.mTvDe = (TextView) view.findViewById(R.id.description);
                mViewHolder.mTvAm = (TextView)view.findViewById(R.id.amount);
                mViewHolder.mTvPc = (ImageView)view.findViewById(R.id.iv_item);
                view.setTag(mViewHolder);
            }else{
                mViewHolder = (ViewHolder) view.getTag();
            }

            Goods goods= goodsEntities.get(i);
            mViewHolder.mTvName.setText(goods.getGoodsname());
            mViewHolder.mTvDe.setText(String.valueOf(goods.getDescription()));
            mViewHolder.mTvAm.setText("月销："+String.valueOf(goods.getAmount())+"件");
            ImageDispose imgedispose = new ImageDispose();
            BitmapFactory.Options opts = new BitmapFactory.Options();
            mViewHolder.mTvPc.setImageBitmap(imgedispose.getPicFromBytes(goods.getPic(),opts));

            return view;
        }
    }


    private class ViewHolder{
        private TextView mTvName,mTvDe,mTvAm;
        private ImageView mTvPc;
    }

    //图片相关

    public static class ImageDispose {

        public byte[] readStream(InputStream inStream) throws Exception {
            byte[] buffer = new byte[1024];
            int len = -1;
            ByteArrayOutputStream outStream = new ByteArrayOutputStream();
            while ((len = inStream.read(buffer)) != -1) {
                outStream.write(buffer, 0, len);
            }
            byte[] data = outStream.toByteArray();
            outStream.close();
            inStream.close();
            return data;

        }
        public Bitmap getPicFromBytes(byte[] bytes,
                                             BitmapFactory.Options opts) {
            if (bytes != null)
                if (opts != null)
                    return BitmapFactory.decodeByteArray(bytes, 0, bytes.length,
                            opts);
                else
                    return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
            return null;
        }

        public Bitmap zoomBitmap(Bitmap bitmap, int w, int h){
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            float scaleWidth = ((float) w / width);
            float scaleHeight = ((float) h / height);
            matrix.postScale(scaleWidth, scaleHeight);
            Bitmap newBmp = Bitmap.createBitmap(bitmap, 0, 0, width, height,
                    matrix, true);
            return newBmp;
        }

        /**
         * 把Bitmap转Byte
         * @Author HEH
         * @EditTime 2010-07-19 上午11:45:56
         */
        public byte[] Bitmap2Bytes(Bitmap bm){
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bm.compress(Bitmap.CompressFormat.PNG, 100, baos);
            return baos.toByteArray();
        }
        /**
         * 把字节数组保存为一个文件
         * @Author HEH
         * @EditTime 2010-07-19 上午11:45:56
         */
        public File getFileFromBytes(byte[] b, String outputFile) {
            BufferedOutputStream stream = null;
            File file = null;
            try {
                file = new File(outputFile);
                FileOutputStream fstream = new FileOutputStream(file);
                stream = new BufferedOutputStream(fstream);
                stream.write(b);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (IOException e1) {
                        e1.printStackTrace();
                    }
                }
            }
            return file;
        }

    }


}
