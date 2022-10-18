package com.example.petshop.adapter;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petshop.CancerSuccessfulAcitivity;
import com.example.petshop.EvaluateActivity;
import com.example.petshop.LoginActivity;
import com.example.petshop.MainActivity;
import com.example.petshop.PaySuccessfulAcitivity;
import com.example.petshop.PayingActivity;
import com.example.petshop.R;
import com.example.petshop.ReceiveSuccessfulAcitivity;
import com.example.petshop.RefundActivity;
import com.example.petshop.entity.Order;
import com.example.petshop.showshopActivity;
import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;

import java.io.IOException;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {

    private List<Order> data;
    private Context mContext;
    private LayoutInflater mLayoutInflater;

    public OrderAdapter(List<Order> data, Context mContext) {
        this.data = data;
        this.mContext = mContext;
        mLayoutInflater = LayoutInflater.from(mContext);
    }

    @NonNull
    @Override
    public OrderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.list_order,parent,false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull OrderAdapter.ViewHolder holder, final int position) {

        holder.orderId.setText(data.get(position).getId());
        holder.orderGoodName.setText(data.get(position).getGoodName());
        holder.orderCount.setText(data.get(position).getCount() + "");
        final Order order = data.get(position);
        //holder.orderPrice.setText(data.get(position).getPrice() * data.get(position).getCount() + "");
        holder.orderTime.setText(data.get(position).getCreateTime());
        final BaseUrl baseUrl = new BaseUrl();
        if (data.get(position).getState() == 0){
            holder.button1.setText("取消订单");
            holder.button2.setText("付款");
        }
        if (data.get(position).getState() == 1){
            holder.button1.setText("取消订单");
            holder.button2.setText("提醒发货");
        }
        if (data.get(position).getState() == 2){
            holder.button1.setText("申请退款");
            holder.button2.setText("确认收货");
        }
        if (data.get(position).getState() == 3){
            holder.button1.setText("申请退款");
            holder.button2.setText("评价");
        }
        if (data.get(position).getState() == 4){
            holder.button1.setVisibility(View.INVISIBLE);
            holder.button2.setVisibility(View.INVISIBLE);
        }
        holder.button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //取消订单
                if (data.get(position).getState() == 0 || data.get(position).getState() == 1){
                    // 弹出弹窗
                    final Dialog dialog = new Dialog(mContext, android.R.style.ThemeOverlay_Material_Dialog_Alert);
                    View dialogView = mLayoutInflater.inflate(R.layout.dialog_order_cancer, null);
                    Button cancer0 = dialogView.findViewById(R.id.dialog_cancer_0);
                    Button cancer1 = dialogView.findViewById(R.id.dialog_cancer_1);
                    //暂不取消
                    cancer0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    //确认取消
                    cancer1.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            FormBody formBody = new FormBody.Builder()
                                    .add("id", data.get(position).getId())
                                    .build();
                            try{
                                OkHttpClient client = new OkHttpClient();
                                final Request request = new Request.Builder()
                                        .url(baseUrl.getUrl() + "/qaq/delete")
                                        .post(formBody)
                                        .build();
                                client.newCall(request).enqueue(new Callback() {
                                    @Override
                                    public void onFailure(Call call, IOException e) {

                                    }

                                    @Override
                                    public void onResponse(Call call, Response response) throws IOException {
                                        Result result = new Result();
                                        StringToResult stringToResult = new StringToResult();
                                        String str = response.body().string();
                                        result = stringToResult.toResult(str);
                                        if (result.isSuccess()){
                                            Intent intent=new Intent(mContext, CancerSuccessfulAcitivity.class);
                                            mContext.startActivity(intent);
                                            return;
                                        }
                                        else if (result.getMessage().equals("未查询到该订单"));{
                                            handler.sendEmptyMessage(1);
                                            dialog.dismiss();
                                        }

                                    }
                                });
                            }catch (Exception e){
                                Log.i("ERR", e + "");
                            }

                        }
                    });

                    dialog.setContentView(dialogView);
                    Window window = dialog.getWindow();
                    window.setGravity(Gravity.BOTTOM);

                    dialog.setCanceledOnTouchOutside(false);
                    dialog.show();
                }

                //申请退款
                if (data.get(position).getState() == 2 || data.get(position).getState() == 3){
                    Intent intent = new Intent(mContext, RefundActivity.class);
                    intent.putExtra("order", order);
                    mContext.startActivity(intent);

                }
            }
        });

        holder.button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //付款
                if (data.get(position).getState() == 0) {
                    final Dialog dialog = new Dialog(mContext, android.R.style.ThemeOverlay_Material_Dialog_Alert);
                    View dialogPay = mLayoutInflater.inflate(R.layout.dialog_order_pay, null);
                    TextView tvDialogPay = dialogPay.findViewById(R.id.pay_total);
                    Button btDialogPay = dialogPay.findViewById(R.id.bt_dialog_pay);
                    tvDialogPay.setText("￥" + order.getPrice() * order.getCount());

                    dialog.setContentView(dialogPay);
                    Window window = dialog.getWindow();
                    window.setGravity(Gravity.BOTTOM);
                    dialog.setCanceledOnTouchOutside(false);
                    dialog.show();

                    btDialogPay.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            changeState(position);
                            dialog.dismiss();
                        }
                    });

                }

                //提醒发货
                else if (data.get(position).getState() == 1) {
                    FormBody formBodyD = new FormBody.Builder()
                            .add("orderId", order.getId())
                            .build();

                    try{

                        OkHttpClient client = new OkHttpClient();
                        final Request request = new Request.Builder()
                                .url(baseUrl.getUrl() + "/delivers/save")
                                .post(formBodyD)
                                .build();
                        client.newCall(request).enqueue(new Callback() {
                            @Override
                            public void onFailure(Call call, IOException e) {
                                handler.sendEmptyMessage(6);
                            }

                            @Override
                            public void onResponse(Call call, Response response) throws IOException {
                                handler.sendEmptyMessage(2);

                            }
                        });

                    }catch (Exception e){
                        Log.i("error" ,e+ "");
                    }
                    return;
                }
                //确认收货
                else if (data.get(position).getState() == 2) {
                    // 弹出弹窗
                    final Dialog dialog = new Dialog(mContext, android.R.style.ThemeOverlay_Material_Dialog_Alert);
                    View dialogView = mLayoutInflater.inflate(R.layout.dialog_order_receive, null);
                    Button receive0 = dialogView.findViewById(R.id.dialog_receive_0);
                    Button receive1 = dialogView.findViewById(R.id.dialog_receive_1);
                    dialog.setContentView(dialogView);
                    Window window = dialog.getWindow();
                    window.setGravity(Gravity.BOTTOM);

                    dialog.setCanceledOnTouchOutside(false);
                    dialog.show();
                    //暂不确认
                    receive0.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
                    //确认收货
                    receive1.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            changeState(position);
                            dialog.dismiss();
                        }
                    });
                    return;
                }
                //评价
                else if (data.get(position).getState() == 3) {
                    Intent intent = new Intent(mContext, EvaluateActivity.class);
                    intent.putExtra("order", order);
                    mContext.startActivity(intent);
                    return;
                }
            }
        });


    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public void changeState(final int position){
        BaseUrl baseUrl = new BaseUrl();
        FormBody formBody = new FormBody.Builder()
                .add("id", data.get(position).getId())
                .add("state", data.get(position).getState() + 1 + "")
                .build();
        try {
            OkHttpClient client = new OkHttpClient();
            final Request request = new Request.Builder()
                    .url(baseUrl.getUrl() + "/qaq/update")
                    .post(formBody)
                    .build();
            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    handler.sendEmptyMessage(6);

                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    Result result = new Result();
                    StringToResult stringToResult = new StringToResult();
                    String str = response.body().string();
                    result = stringToResult.toResult(str);
                    if (!result.isSuccess()){
                        handler.sendEmptyMessage(1);
                        return;
                    }

                    if (data.get(position).getState() == 0){
                        Intent intent=new Intent(mContext, PaySuccessfulAcitivity.class);
                        mContext.startActivity(intent);
                    }

                    if (data.get(position).getState() == 2){
                        Intent intent=new Intent(mContext, ReceiveSuccessfulAcitivity.class);
                        mContext.startActivity(intent);
                    }
                }
            });
        }catch (Exception e){
            Log.i("EWWWW", e + "");
        }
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
        Button button1, button2;
        ViewGroup rlContainer;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            orderId = itemView.findViewById(R.id.tv_order_id);
            orderGoodName = itemView.findViewById(R.id.tv_good_name);
            orderCount = itemView.findViewById(R.id.tv_order_count);
            orderPrice = itemView.findViewById(R.id.tv_order_price);
            orderTime = itemView.findViewById(R.id.tv_order_time);
            button1 = itemView.findViewById(R.id.order_button1);
            button2 = itemView.findViewById(R.id.order_button2);
            this.rlContainer = itemView.findViewById(R.id.rl_item_container);

        }
    }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(mContext,"删除成功", Toast.LENGTH_SHORT).show();
            else if (msg.what == 1)
                Toast.makeText(mContext,"未查询到该订单", Toast.LENGTH_SHORT).show();
            else if (msg.what == 2)
                Toast.makeText(mContext,"提醒成功", Toast.LENGTH_SHORT).show();
            else if (msg.what == 6)
                Toast.makeText(mContext,"error", Toast.LENGTH_SHORT).show();
        }

    };

}
