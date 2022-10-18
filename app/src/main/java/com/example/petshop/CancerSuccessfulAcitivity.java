package com.example.petshop;

        import android.content.Intent;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.Button;
        import android.widget.TextView;

        import androidx.appcompat.app.AppCompatActivity;

public class CancerSuccessfulAcitivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cancer_successful);
        TextView tvTitle = findViewById(R.id.tv_suc_title);
        TextView tvDetails = findViewById(R.id.tv_suc_details);

        tvTitle.setText("已取消");
        tvDetails.setText("订单已取消，看看其他的吧");

        Button returnHome = findViewById(R.id.return_home);
        returnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CancerSuccessfulAcitivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
