package com.example.petshop.fragments;

import androidx.lifecycle.ViewModelProviders;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.TimeUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import com.example.petshop.AddAdressAcivity;
import com.example.petshop.AdressActivity;
import com.example.petshop.R;
import com.example.petshop.VideosActivity;
import com.example.petshop.entity.Videos;
import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.CacheUtils;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;
import com.example.petshop.utils.ToastUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class VideoFragment extends Fragment {

    private VideoViewModel mViewModel;
    private View root;
    private VideoView videoView;
    private TextView vTitle;
    private TextView vDescribe;
    private Button vButton;
    private Button vButton1;
    private BaseUrl baseUrl = new BaseUrl();
    public static final String JSON_VIDEO = "json_video";
    public static final String COUNT = "count";



    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        if (root == null) {
            root = inflater.inflate(R.layout.video_fragment, container, false);
        }

        videoView = root.findViewById(R.id.videoView);
        vTitle = root.findViewById(R.id.v_title);
        vDescribe = root.findViewById(R.id.v_describe);
        vButton = root.findViewById(R.id.v_next);
        vButton1 = root.findViewById(R.id.v_button1);

        SharedPreferences mSharedPreferences = getContext().getSharedPreferences("mSharedPreferences", 0);
        SharedPreferences.Editor editor = mSharedPreferences.edit();
        editor.putInt(COUNT, 0);
        editor.commit();

        return root;
    }

    public void show(){
        try {
            SharedPreferences mSharedPreferences = getContext().getSharedPreferences("mSharedPreferences", 0);

            String str_data = mSharedPreferences.getString(JSON_VIDEO, null);
            Gson gson = new Gson();
            List<Videos> listT = new ArrayList<>();
            if (!TextUtils.isEmpty(str_data)){
                listT = new Gson().fromJson(str_data, new TypeToken<List<Videos>>(){}.getType());
            }
            int i = mSharedPreferences.getInt(COUNT, 0);
            if (i >= listT.size()){
                Toast.makeText(getActivity(), "最后一个辣", Toast.LENGTH_SHORT).show();
                return;
            }
            if (i < 0){
                Toast.makeText(getActivity(), "已经是一个辣", Toast.LENGTH_SHORT).show();
                return;
            }

            Videos videos = (Videos) listT.get(i);
            videoView.setVideoPath(baseUrl.getUrl() + "/videos/play/" + videos.getvPath());
            videoView.start();
            vTitle.setText(videos.getVtitle());
            vDescribe.setText(videos.getVdescribe());
        }catch (Exception e){
            Log.i("ERR", e + "");
        }
    }

    public void getList(){

        FormBody pageForm = new FormBody.Builder().build();

        try{
            OkHttpClient client = new OkHttpClient();
            final Request request = new Request.Builder()
                    .url(baseUrl.getUrl() + "/videos/page")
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
                        SharedPreferences mSharedPreferences = getContext().getSharedPreferences("mSharedPreferences", 0);
                        SharedPreferences.Editor editor = mSharedPreferences.edit();
                        editor.putString(JSON_VIDEO, str_data);
                        editor.putInt(COUNT, 0);
                        editor.commit();

                    }catch (Exception e){
                        Log.i("ERR", e + "");
                    }

                }
            });
        }catch (Exception e){
            //Toast.makeText(VideosActivity.this, e+"", Toast.LENGTH_SHORT).show();
        }

    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = ViewModelProviders.of(this).get(VideoViewModel.class);

        // TODO: Use the ViewModel
        getList();
        show();
        vButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences mSharedPreferences = getContext().getSharedPreferences("mSharedPreferences", 0);
                int i = mSharedPreferences.getInt(COUNT, 0);
                i ++;
                SharedPreferences.Editor editor = mSharedPreferences.edit();
                editor.putInt(COUNT, i);
                editor.commit();
                show();

            }
        });

        vButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences mSharedPreferences = getContext().getSharedPreferences("mSharedPreferences", 0);
                int i = mSharedPreferences.getInt(COUNT, 0);
                i --;
                SharedPreferences.Editor editor = mSharedPreferences.edit();
                editor.putInt(COUNT, i);
                editor.commit();
                show();

            }
        });

    }
}
