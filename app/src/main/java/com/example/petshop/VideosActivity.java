package com.example.petshop;

import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petshop.entity.Videos;
import com.example.petshop.utils.BaseUrl;
import com.example.petshop.utils.Result;
import com.example.petshop.utils.StringToResult;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;

import org.json.JSONArray;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class VideosActivity extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.video_fragment);
        FormBody pageForm = new FormBody.Builder().build();
        final BaseUrl baseUrl = new BaseUrl();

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
                    StringToResult stringToResult = new StringToResult();
                    Result result = new Result();
                    String str_json = response.body().string();
                    result = stringToResult.toResult(str_json);
                    String str_data = result.getData().toString();
                    try{
                        Gson gson = new Gson();
                        JSONArray objectList = new JSONArray(str_data);
                        //转换未成功
                        if(objectList == null || objectList.length() == 0){
                            return;
                        }

                        List listT = null;
                        listT = new ArrayList<Videos>();
                        for (int i = 0; objectList.length() > i; i++){
                            Videos videosTerm = new GsonBuilder().create().fromJson(objectList.get(i).toString(), Videos.class);
                            listT.add(videosTerm);
                        }
                        VideoView videoView = findViewById(R.id.videoView);

                        Videos videos = (Videos) listT.get(0);

                        videoView.setVideoPath(baseUrl.getUrl() + "/videos/play/" + videos.getvPath());
                        videoView.start();

                        TextView v_title = findViewById(R.id.v_title);
                        TextView v_describe= findViewById(R.id.v_describe);
                        v_title.setText(videos.getVtitle());
                        v_describe.setText(videos.getVdescribe());

                    }catch (Exception e){
                        Log.i("ERR", e+"");
                    }

                }
            });
        }catch (Exception e){
            Toast.makeText(VideosActivity.this, e+"", Toast.LENGTH_SHORT).show();
        }
    }

}
