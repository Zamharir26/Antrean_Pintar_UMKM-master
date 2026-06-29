package com.example.antreanpintarumkm;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class Riwayat extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat); // Menghubungkan ke XML Riwayat Anda

        // Mengatur aksi navigasi kembali menggunakan OnBackPressedCallback (Metode Modern Android)
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                kembaliKeDashboard();
            }
        });
    }

    /**
     * Fungsi untuk kembali ke DashboardActivity
     */
    private void kembaliKeDashboard() {
        Intent intent = new Intent(Riwayat.this, DashboardActivity.class);
        // Flag ini memastikan jika Dashboard sudah ada di tumpukan (stack), activity tersebut akan dibawa ke depan
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish(); // Menutup RiwayatActivity agar tidak menumpuk di memori
    }
}