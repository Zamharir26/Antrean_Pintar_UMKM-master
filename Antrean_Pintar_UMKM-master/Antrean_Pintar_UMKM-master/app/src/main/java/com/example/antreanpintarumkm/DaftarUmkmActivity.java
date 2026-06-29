package com.example.antreanpintarumkm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

// NAMA KELAS WAJIB STRUKTUR CAMELCASE & SAMA DENGAN NAMA FILE (DaftarUmkmActivity.java)
public class DaftarUmkmActivity extends AppCompatActivity {

    // Deklarasi tombol sesuai dengan ID yang ada di file XML kamu
    private MaterialButton btnMaps1, btnAntre1, btnMaps2, btnAntre2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daftar_umkm); // Menghubungkan ke XML yang kamu kirim

        // 1. Inisialisasi komponen UI berdasarkan ID di XML
        btnMaps1 = findViewById(R.id.btnMapsUmkm1);
        btnAntre1 = findViewById(R.id.btnAntreUmkm1);
        btnMaps2 = findViewById(R.id.btnMapsUmkm2);
        btnAntre2 = findViewById(R.id.btnAntreUmkm2);

        // ==========================================
        // AKSI UNTUK UMKM 1: GUDANG DIGITAL
        // ==========================================
        btnMaps1.setOnClickListener(v -> {
            // Membuka rute lokasi di Google Maps
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Jl. Merdeka No. 45, Pusat Kota"));
            startActivity(intent);
        });

        btnAntre1.setOnClickListener(v -> {
            // Pindah ke halaman Ambil Antrean dengan membawa data UMKM 1
            Intent intent = new Intent(DaftarUmkmActivity.this, AmbilAntreanActivity.class);
            intent.putExtra("NAMA_UMKM", "Gudang Digital UMKM");
            startActivity(intent);
        });

        // ==========================================
        // AKSI UNTUK UMKM 2: ANGKRINGAN BERKAH
        // ==========================================
        btnMaps2.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Jl. Pemuda Gang 3, Sleman"));
            startActivity(intent);
        });

        btnAntre2.setOnClickListener(v -> {
            // Pindah ke halaman Ambil Antrean dengan membawa data UMKM 2
            Intent intent = new Intent(DaftarUmkmActivity.this, AmbilAntreanActivity.class);
            intent.putExtra("NAMA_UMKM", "Angkringan Berkah");
            startActivity(intent);
        });

        // Menangani tombol back agar kembali ke DashboardActivity dengan aman
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });
    }
}