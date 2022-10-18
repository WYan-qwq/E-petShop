package com.example.petshop.fragments;


import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.petshop.GoodsBean;
import com.example.petshop.MainActivity;
import com.example.petshop.PayActivity;
import com.example.petshop.R;
import com.example.petshop.adapter.CartAdapter;
import com.example.petshop.entity.Adress;
import com.example.petshop.entity.Cart;
import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.CartStorage;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class CartFragment extends Fragment  {

    private CartViewModel mViewModel;
    private View view;
    private RecyclerView mRecyclerView;
    private CartAdapter mCartAdapter;
    private List<Cart> data = new ArrayList<>();
    private Context mContext;
    private TextView account;
    private TextView total;
    private BaseUrl baseUrl = new BaseUrl();
    private String checkedData;
    public static final String JSON_CART = "json_cart";
    private static final String STATEPAY = "0";
    //private LayoutInflater mLayoutInflater;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.cart_fragment, container, false);
        }
        account = view.findViewById(R.id.tv_settlement);
        //mLayoutInflater = LayoutInflater.from(mContext);

        onResume();

        return view;
    }

    public void onResume(){
        super.onResume();
        initData();
        initRecyclerview();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {

        super.onActivityCreated(savedInstanceState);
        //mViewModel = ViewModelProviders.of(this).get(CartViewModel.class);

        account.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                try {
                checkedData = "";
                for (int i = 0; i < data.size(); i++){
                    Log.i("WWW", "111");
                    if (data.get(i).getEtc().equals("checked")){
                        checkedData += data.get(i).getId();
                        checkedData += ",";

                    }
                }

                }
                catch (Exception e){
                    Log.i("error", e + "");
                }
                SharedPreferences sharedPreferences1 = mContext.getSharedPreferences("myConfig", Context.MODE_PRIVATE);
                String token = sharedPreferences1.getString("token", null);

                SharedPreferences sharedPreferencesTotal = mContext.getSharedPreferences("quq", Context.MODE_PRIVATE);
                String total = sharedPreferencesTotal.getString("total", null);

                if (checkedData != null && !checkedData.equals("")){

                    FormBody pageForm = new FormBody.Builder()
                            .add("dataForm", checkedData)
                            .add("token", token)
                            .add("state", STATEPAY)
                            .build();
                    try{
                        OkHttpClient client = new OkHttpClient();
                        final Request request = new Request.Builder()
                                .url(baseUrl.getUrl() + "/qaq/save")
                                .post(pageForm)
                                .build();

                        client.newCall(request).enqueue(new Callback() {
                            @Override
                            public void onFailure(Call call, IOException e) {

                            }

                            @Override
                            public void onResponse(Call call, Response response) throws IOException {
                                Intent intent = new Intent(getActivity(), PayActivity.class);
                                intent.putExtra("ids", checkedData);
                                startActivity(intent);
                                return;

                            }
                        });
                    }catch (Exception e){
                        //Toast.makeText(VideosActivity.this, e+"", Toast.LENGTH_SHORT).show();
                    }

                }else{
                    Log.i("QQQ", "null");
                }


            }
        });

    }

    private void initRecyclerview(){

        mCartAdapter = new CartAdapter(data, getContext());
        mRecyclerView = view.findViewById(R.id.rv_store);
        LinearLayoutManager manager=new LinearLayoutManager(getContext());
        mRecyclerView.setLayoutManager(manager);
        mRecyclerView.setAdapter(mCartAdapter);

//        SharedPreferences sharedPreferences = mContext.getSharedPreferences("quq", 0);
//        String str_da = sharedPreferences.getString("str", null);
//        Log.i("WWW", str_da);

    }


    private void initData(){

        mContext = getContext();
        SharedPreferences sharedPreferences1 = mContext.getSharedPreferences("myConfig", Context.MODE_PRIVATE);
        String token = sharedPreferences1.getString("token", null);

        FormBody pageForm = new FormBody.Builder()
                .add("token", token)
                .build();
        try{
            OkHttpClient client = new OkHttpClient();
            final Request request = new Request.Builder()
                    .url(baseUrl.getUrl() + "/cart/page")
                    .post(pageForm)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {

                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    try{
                        StringToResult stringToResult = new StringToResult();
                        Result result = new Result();
                        String str_json = response.body().string();
                        result = stringToResult.toResult(str_json);
                        String str_data = result.getData().toString();

                        SharedPreferences.Editor editor = mContext.getSharedPreferences(JSON_CART, 0).edit();
                        editor.remove("str");
                        editor.putString("str", str_data);
                        editor.commit();


                    }catch (Exception e){
                        Log.i("WWWWWWW", e + "");
                    }

                }
            });
        }catch (Exception e){
            //Toast.makeText(VideosActivity.this, e+"", Toast.LENGTH_SHORT).show();
        }

        try{
            SharedPreferences sharedPreferences = mContext.getSharedPreferences(JSON_CART, 0);
            String str_data = sharedPreferences.getString("str", null);
            List<Adress> listT = new ArrayList<>();

            Gson gson = new Gson();
            List<Cart> listT1 = new ArrayList<>();
            if (!TextUtils.isEmpty(str_data)){
                data = new Gson().fromJson(str_data, new TypeToken<List<Cart>>(){}.getType());
            }
        }catch (Exception e){
            Log.i("ERRR2", e + "");
        }
    }

}
