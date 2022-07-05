package com.example.petshop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.petshop.fragments.HomeFragment;

public class EmptycartActivity extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emptycart);
        findViewById(R.id.btn_empty);
    }
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.btn_empty:
                final Intent intent = new Intent(this, HomeFragment.class);
                startActivity(intent);
        }
    }
}
