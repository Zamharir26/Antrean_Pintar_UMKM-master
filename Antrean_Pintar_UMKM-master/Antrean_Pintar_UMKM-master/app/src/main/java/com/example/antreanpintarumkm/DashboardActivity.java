package com.example.antreanpintarumkm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView; // Import MaterialCardView

public class DashboardActivity extends AppCompatActivity {

    // 1. Deklarasi menggunakan MaterialCardView agar sinkron dan tidak terjadi eror casting tag
    private MaterialCardView btnAmbil, btnStatus, btnRiwayat, btnProfil, btnLokasi;
    private MaterialButton btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 2. Inisialisasi ID komponen sesuai yang tertulis di file XML kamu
        btnAmbil = findViewById(R.id.btnMenuAmbil);
        btnStatus = findViewById(R.id.btnMenuStatus);
        btnRiwayat = findViewById(R.id.btnMenuRiwayat);
        btnProfil = findViewById(R.id.btnMenuProfil);
        btnLokasi = findViewById(R.id.btnMenuLokasi);
        btnLogout = findViewById(R.id.btnLogout);

        // ==========================================
        // AKSI NAVIGASI TOMBOL MENU (SALING TERHUBUNG)
        // ==========================================

        // Menuju Halaman Ambil Antrean langsung
        btnAmbil.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, AmbilAntreanActivity.class));
        });

        // Menuju Halaman Cek Status Antrean Aktif
        btnStatus.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, StatusAntreanActivity.class));
        });

        // Menuju Halaman Riwayat Transaksi Antrean Masa Lalu
        btnRiwayat.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, Riwayat.class));
        });

        // Menuju Halaman Profil Pengguna
        btnProfil.setOnClickListener(v -> {
            Toast.makeText(DashboardActivity.this, "Membuka Menu Profil", Toast.LENGTH_SHORT).show();
            // Jika sudah ada ProfilActivity, buka komentarnya:
            // startActivity(new Intent(DashboardActivity.this, ProfilActivity.class));
        });

        // Menuju Halaman Daftar Lokasi UMKM Terdekat (Peta Google Maps)
        btnLokasi.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, DaftarUmkmActivity.class));
        });

        // Aksi Tombol Logout
        btnLogout.setOnClickListener(v -> {
            Toast.makeText(DashboardActivity.this, "Berhasil Keluar Akun", Toast.LENGTH_SHORT).show();
            finish(); // Menutup halaman dashboard
        });
    }
}