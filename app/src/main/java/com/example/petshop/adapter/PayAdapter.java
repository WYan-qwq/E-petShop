package com.example.petshop.adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.petshop.R;

import com.example.petshop.entity.Order;

import java.util.List;


public class PayAdapter extends RecyclerView.Adapter<PayAdapter.ViewHolder> {

    private List<Order> data;
    private Context mContext;
    private LayoutInflater mLayoutInflater;

    public PayAdapter(List<Order> data, Context mContext) {
        this.data = data;
        this.mContext = mContext;
        mLayoutInflater = LayoutInflater.from(mContext);
    }

    @NonNull
    @Override
    public PayAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.list_paying,parent,false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull PayAdapter.ViewHolder holder, final int position) {

        final Order order = data.get(position);

        holder.orderId.setText(data.get(position).getId());
        holder.orderGoodName.setText(data.get(position).getGoodName());
        holder.orderCount.setText(data.get(position).getCount() + "");
        holder.orderPrice.setText(data.get(position).getPrice() * data.get(position).getCount() + "");
        holder.orderTime.setText(data.get(position).getCreateTime());

    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public void refreshData(List<Order> list){
        this.data = list;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView orderId;
        TextView orderGoodName;
        TextView orderCount;
        TextView orderPrice;
        TextView orderTime;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            orderId = itemView.findViewById(R.id.tv_paying_id);
            orderGoodName = itemView.findViewById(R.id.tv_paying_good_name);
            orderCount = itemView.findViewById(R.id.tv_paying_count);
            orderPrice = itemView.findViewById(R.id.tv_paying_price);
            orderTime = itemView.findViewById(R.id.tv_paying_time);

        }
    }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(mContext,"成功", Toast.LENGTH_SHORT).show();
            else if (msg.what == 6)
                Toast.makeText(mContext,"error", Toast.LENGTH_SHORT).show();
        }

    };

}
