package com.example.antreanpintarumkm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class AmbilAntreanActivity extends AppCompatActivity {

    private MaterialCardView cardReguler, cardCepat;
    private RadioButton rbReguler, rbCepat;
    private MaterialButton btnAmbilAntrean;
    private boolean isRegulerSelected = true;

    // Deklarasi variabel untuk menampung nama UMKM yang dikirim halaman sebelumnya
    private String namaUmkm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ambil_antrean);

        cardReguler = findViewById(R.id.cardLayananReguler);
        cardCepat = findViewById(R.id.cardLayananCepat);
        rbReguler = findViewById(R.id.rbReguler);
        rbCepat = findViewById(R.id.rbCepat);
        btnAmbilAntrean = findViewById(R.id.btnAmbilAntrean);

        // ======================================================================
        // MENANGKAP DATA DARI DAFTAR UMKM
        // ======================================================================
        if (getIntent() != null && getIntent().hasExtra("NAMA_UMKM")) {
            namaUmkm = getIntent().getStringExtra("NAMA_UMKM");

            // Opsional: Jika kamu punya TextView untuk nama UMKM di layout ini (misal id: tvNamaUmkmDiatas)
            // kamu bisa mengubah teksnya di sini agar dinamis. Contoh:
            // TextView tvNama = findViewById(R.id.tvNamaUmkmDiatas);
            // tvNama.setText(namaUmkm);
        } else {
            namaUmkm = "UMKM Pilihan"; // Default jika data tidak terkirim
        }

        // Logika interaktif perpindahan pilihan tipe layanan
        cardReguler.setOnClickListener(v -> selectReguler());
        cardCepat.setOnClickListener(v -> selectCepat());

        // Aksi saat tombol cetak/ambil tiket diklik
        btnAmbilAntrean.setOnClickListener(v -> {
            String layanan = isRegulerSelected ? "Reguler" : "Ambil Cepat (Pick-up)";
            Toast.makeText(this, "Berhasil mengambil antrean " + layanan, Toast.LENGTH_LONG).show();

            // Di sini nanti kamu bisa menaruh fungsi push data antrean baru ke Firebase Database

            // ======================================================================
            // BERPINDAH KE HALAMAN STATUS ANTREAN (SALING TERHUBUNG)
            // ======================================================================
            Intent intent = new Intent(AmbilAntreanActivity.this, StatusAntreanActivity.class);

            // Mengoper nama UMKM dan nomor antrean tiruan ke halaman status tiket
            intent.putExtra("NAMA_UMKM", namaUmkm);
            intent.putExtra("NOMOR_ANTREAN", isRegulerSelected ? "A-024" : "B-007");

            startActivity(intent);

            finish(); // Tutup halaman ambil antrean agar pengguna tidak bisa kembali ke form ini
        });

        // Penanganan tombol navigasi ponsel kembali
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });
    }

    private void selectReguler() {
        isRegulerSelected = true;
        rbReguler.setChecked(true);
        rbCepat.setChecked(false);

        // Mengubah visual kartu terpilih menjadi menyala teal
        cardReguler.setCardBackgroundColor(android.graphics.Color.parseColor("#00FFDD"));
        cardReguler.setCardElevation(2);

        // Mengembalikan kartu lainnya menjadi transparan premium
        cardCepat.setCardBackgroundColor(android.graphics.Color.parseColor("#26FFFFFF"));
        cardCepat.setCardElevation(0);
    }

    private void selectCepat() {
        isRegulerSelected = false;
        rbReguler.setChecked(false);
        rbCepat.setChecked(true);

        cardCepat.setCardBackgroundColor(android.graphics.Color.parseColor("#00FFDD"));
        cardCepat.setCardElevation(2);

        cardReguler.setCardBackgroundColor(android.graphics.Color.parseColor("#26FFFFFF"));
        cardReguler.setCardElevation(0);
    }
}