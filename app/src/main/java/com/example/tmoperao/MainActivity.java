package com.example.tmoperao;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

public class MainActivity extends AppCompatActivity {

    ImageButton btnMulai;
    Button btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMulai = findViewById(R.id.btnMulai);
        btnExit = findViewById(R.id.btnExit);

        // Tombol mulai transaksi
        btnMulai.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TransaksiActivity.class);
            startActivity(intent);
        });

        // Tombol exit aplikasi
        btnExit.setOnClickListener(v -> {
            finishAffinity();
            System.exit(0);
        });
    }
}
