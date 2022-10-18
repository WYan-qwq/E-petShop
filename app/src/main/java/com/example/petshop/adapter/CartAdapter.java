package com.example.petshop.adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.util.JsonToken;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petshop.R;
import com.example.petshop.entity.Cart;
import com.example.petshop.utils.BaseUrl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private List<Cart> data;
    String emm = null;
    private List<Cart> dataChecked;
    private float mount;
    private static String total;
    private Context mContext;
    private BaseUrl baseUrl = new BaseUrl();

    public CartAdapter(List<Cart> data, Context mContext) {
        this.data = data;
        this.mContext = mContext;
    }

    @NonNull
    @Override
    public CartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.list_cart, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull final CartAdapter.ViewHolder holder, final int position) {
        holder.goodName.setText(data.get(position).getGoodName());
        holder.goodPrice.setText(data.get(position).getPrice() + "");
        holder.goodCount.setText(data.get(position).getCount() + "");
        LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view0 = inflater.inflate(R.layout.cart_fragment, null);
        TextView tvAccount = (TextView) view0.findViewById(R.id.tv_settlement);

        mount = 0;
        total = String.format("%.2f", mount);

        SharedPreferences.Editor editor = mContext.getSharedPreferences("quq", 0).edit();
        editor.remove("total");
        editor.putString("total", total);
        editor.commit();

        dataChecked = new ArrayList<Cart>();

        for (int i = 0; i < data.size(); i ++){
            data.get(i).setEtc("none");
        }

        tvAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


            }
        });

        holder.checkBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (holder.checkBox.isChecked()) {
                    dataChecked.add(data.get(position));
                } else {
                    for (int i = 0; i < dataChecked.size(); i++) {
                        if (dataChecked.get(i).equals(data.get(position))) {
                            dataChecked.remove(i);
                            data.get(position).setEtc("none");
                        }
                    }
                }
                for (int i = 0; i < dataChecked.size(); i++) {
                    data.get(position).setEtc("checked");
                    mount += dataChecked.get(i).getPrice() * dataChecked.get(i).getCount();
                    total = String.format("%.2f", mount);

                }
                SharedPreferences.Editor editor = mContext.getSharedPreferences("quq", 0).edit();
                editor.remove("total");
                editor.putString("total", total);
                editor.commit();
                //handler.sendEmptyMessage(1);
                LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                View view1 = inflater.inflate(R.layout.cart_fragment, null);
                TextView textView = (TextView) view1.findViewById(R.id.tv_total);
                textView.setText(total);
                //Log.i("WWW1", textView.getText() + "");

            }

        });

        holder.btAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                holder.goodCount.setText(Integer.parseInt(holder.goodCount.getText().toString()) + 1 + "");
                FormBody formBody = new FormBody.Builder()
                        .add("cartId", data.get(position).getId())
                        .add("count", holder.goodCount.getText().toString())
                        .build();
                try {
                    OkHttpClient client = new OkHttpClient();
                    Request request = new Request.Builder()
                            .url(baseUrl.getUrl() + "/cart/update")
                            .post(formBody)
                            .build();
                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            handler.sendEmptyMessage(2);

                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {

                        }
                    });
                }catch (Exception e){
                    Log.i("error", e + "");
                }

            }
        });


        holder.btSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (Integer.parseInt(holder.goodCount.getText().toString()) < 2 ){
                    handler.sendEmptyMessage(2);
                    return;
                }
                holder.goodCount.setText(Integer.parseInt(holder.goodCount.getText().toString()) - 1 + "");
                FormBody formBody = new FormBody.Builder()
                        .add("cartId", data.get(position).getId())
                        .add("count", holder.goodCount.getText().toString())
                        .build();
                try {
                    OkHttpClient client = new OkHttpClient();
                    Request request = new Request.Builder()
                            .url(baseUrl.getUrl() + "/cart/update")
                            .post(formBody)
                            .build();
                    client.newCall(request).enqueue(new Callback() {
                        @Override
                        public void onFailure(Call call, IOException e) {
                            handler.sendEmptyMessage(2);

                        }

                        @Override
                        public void onResponse(Call call, Response response) throws IOException {

                        }
                    });
                }catch (Exception e){
                    Log.i("error", e + "");
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return data.size();
    }


    public void refreshData(List<Cart> list) {
        this.data = list;
        notifyDataSetChanged();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView goodName;
        TextView goodCount;
        TextView goodPrice;
        ViewGroup rlContainer;
        CheckBox checkBox;
        Button btAdd, btSub;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            goodName = itemView.findViewById(R.id.good_name);
            goodCount = itemView.findViewById(R.id.good_count);
            goodPrice = itemView.findViewById(R.id.good_price);
            this.rlContainer = itemView.findViewById(R.id.rl_item_cart);
            checkBox = itemView.findViewById(R.id.cart_checkBox);
            btAdd = itemView.findViewById(R.id.count_add);
            btSub = itemView.findViewById(R.id.count_sub);

        }
    }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(mContext, "删除成功", Toast.LENGTH_SHORT).show();
            else if (msg.what == 1)
                Toast.makeText(mContext, "error", Toast.LENGTH_SHORT).show();
            else if (msg.what == 2)
                Toast.makeText(mContext, "无法减少", Toast.LENGTH_SHORT).show();

        }

    };
}

