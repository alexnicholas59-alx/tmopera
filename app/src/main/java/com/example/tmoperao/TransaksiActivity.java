package com.example.tmoperao;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class TransaksiActivity extends AppCompatActivity {

    EditText etHarga, etJumlah, etBayar, etNama;
    TextView tvHasil, tvKembali;
    Button btnProses, btnBayar, btnBack;
    ImageView imgSukses;

    int totalHarga, diskon, totalBayar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaksi);


        etNama = findViewById(R.id.etNama);
        etHarga = findViewById(R.id.etHarga);
        etJumlah = findViewById(R.id.etJumlah);
        etBayar = findViewById(R.id.etBayar);


        tvHasil = findViewById(R.id.tvHasil);
        tvKembali = findViewById(R.id.tvKembali);


        btnProses = findViewById(R.id.btnProses);
        btnBayar = findViewById(R.id.btnBayar);
        btnBack = findViewById(R.id.btnBack);


        imgSukses = findViewById(R.id.imgSukses);
        imgSukses.setVisibility(View.GONE);


        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(TransaksiActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // biar nggak balik lagi ke halaman ini
        });



        btnProses.setOnClickListener(v -> {

            if (etHarga.getText().toString().isEmpty() ||
                    etJumlah.getText().toString().isEmpty()) {

                Toast.makeText(this, "Isi harga dan jumlah dulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            int harga = Integer.parseInt(etHarga.getText().toString());
            int jumlah = Integer.parseInt(etJumlah.getText().toString());

            totalHarga = harga * jumlah;

            // Logika Diskon
            if (jumlah >= 10) {
                diskon = (int) (totalHarga * 0.10);
            } else if (jumlah >= 5) {
                diskon = (int) (totalHarga * 0.07);
            } else if (jumlah >= 2) {
                diskon = (int) (totalHarga * 0.05);
            } else {
                diskon = 0;
            }

            totalBayar = totalHarga - diskon;

            tvHasil.setText(
                    "Jumlah Harga : " + totalHarga +
                            "\nDiskon : " + diskon +
                            "\nTotal Dibayar : " + totalBayar
            );

            imgSukses.setVisibility(View.GONE);
            tvKembali.setText("");
        });

        btnBayar.setOnClickListener(v -> {

            if (etBayar.getText().toString().isEmpty()) {
                Toast.makeText(this, "Isi uang pembayaran dulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            int bayar = Integer.parseInt(etBayar.getText().toString());


            if (bayar < totalBayar) {
                Toast.makeText(this, "Uang tidak cukup!", Toast.LENGTH_SHORT).show();
                imgSukses.setVisibility(View.GONE);
                tvKembali.setText("Kembalian : -");
                return;
            }


            int kembali = bayar - totalBayar;

            tvKembali.setText("Kembalian : " + kembali);
            imgSukses.setVisibility(View.VISIBLE);
        });
    }
}
