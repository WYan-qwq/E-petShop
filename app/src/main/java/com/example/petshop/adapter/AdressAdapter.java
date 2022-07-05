package com.example.petshop.adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petshop.AdressActivity;
import com.example.petshop.LoginActivity;
import com.example.petshop.R;
import com.example.petshop.entity.Adress;
import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.ToastUtil;

import java.io.IOException;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class AdressAdapter extends RecyclerView.Adapter<AdressAdapter.ViewHolder> {

    private List<Adress> data;
    private Context mContext;

    public AdressAdapter(List<Adress> data, Context mContext) {
        this.data = data;
        this.mContext = mContext;
    }

    @NonNull
    @Override
    public AdressAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.list_item,parent,false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull AdressAdapter.ViewHolder holder, final int position) {
        holder.ad_name.setText(data.get(position).getUserName());
        holder.ad_phone.setText(data.get(position).getUserPhone());
        holder.ad_adress.setText(data.get(position).getArea() + "-" + data.get(position).getDetailArea());

        holder.rlContainer.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                //长按弹出弹窗，编辑或删除
                final Dialog dialog = new Dialog(mContext, android.R.style.ThemeOverlay_Material_Dialog_Alert);
                View dialogView = LayoutInflater.from(mContext).inflate(R.layout.list_item_dialog_layout, null);
                TextView tvDelete = dialogView.findViewById(R.id.tv_delete);
                TextView tvEdit = dialogView.findViewById(R.id.tv_edit);

                tvDelete.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String adressId = data.get(position).getId();
                        FormBody adressForm = new FormBody.Builder()
                                .add("ids", adressId)
                                .build();

                        try{
                            OkHttpClient client = new OkHttpClient();
                            BaseUrl baseUrl = new BaseUrl();
                            final Request request = new Request.Builder()
                                    .url(baseUrl.getUrl() +"/adress/delete")
                                    .post(adressForm)
                                    .build();
                            //Log.i("xxx", userForm + "");
                            client.newCall(request).enqueue(new Callback() {
                                @Override
                                public void onFailure(Call call, IOException e) {

                                }

                                @Override
                                public void onResponse(Call call, Response response) throws IOException {
                                    handler.sendEmptyMessage(0);
                                    dialog.dismiss();

                                }
                            });
                        }catch (Exception e){
                            Log.i("ERRR", e + "");
                        }
                        data.remove(position);
                        notifyItemRemoved(position);
                    }

                });

                tvEdit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
//                        Intent intent = new Intent(mContext, EditActivity.class);
//                        intent.putExtra("note", note);
//                        mContext.startActivity(intent);
//                        dialog.dismiss();
                    }
                });

                dialog.setContentView(dialogView);
                dialog.show();
                return false;
            }
        });


    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public void refreshData(List<Adress> list){
        this.data = list;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView ad_name;
        TextView ad_phone;
        TextView ad_adress;
        ViewGroup rlContainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ad_name = itemView.findViewById(R.id.adress_name);
            ad_phone = itemView.findViewById(R.id.adress_phone);
            ad_adress = itemView.findViewById(R.id.adress_adress);
            this.rlContainer = itemView.findViewById(R.id.rl_item_container);
        }
    }

    private Handler handler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            if (msg.what == 0)
                Toast.makeText(mContext,"删除成功", Toast.LENGTH_SHORT).show();
        }

    };

}
