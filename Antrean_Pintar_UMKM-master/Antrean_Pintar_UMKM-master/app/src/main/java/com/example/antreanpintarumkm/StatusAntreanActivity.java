package com.example.antreanpintarumkm;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class StatusAntreanActivity extends AppCompatActivity {

    private MaterialButton btnRefresh;

    // Deklarasi komponen TextView untuk menampilkan data dinamis
    private TextView tvNamaUmkm, tvNomorAntrean;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_status_antrean);

        // Inisialisasi komponen UI dari layout XML
        btnRefresh = findViewById(R.id.btnRefresh);
        tvNamaUmkm = findViewById(R.id.tvNamaUmkm);
        tvNomorAntrean = findViewById(R.id.tvNomorAntrean);

        // ======================================================================
        // MENANGKAP DATA DARI AMBIL ANTREAN (SALING TERHUBUNG)
        // ======================================================================
        if (getIntent() != null) {
            String namaUmkm = getIntent().getStringExtra("NAMA_UMKM");
            String nomorAntrean = getIntent().getStringExtra("NOMOR_ANTREAN");

            // Jika datanya ada, langsung tampilkan ke layar tiket digital
            if (namaUmkm != null) {
                tvNamaUmkm.setText(namaUmkm);
            }
            if (nomorAntrean != null) {
                tvNomorAntrean.setText(nomorAntrean);
            }
        }

        // Aksi ketika pengguna menekan tombol Perbarui Status
        btnRefresh.setOnClickListener(v -> {
            Toast.makeText(StatusAntreanActivity.this, "Status antrean berhasil diperbarui", Toast.LENGTH_SHORT).show();
            // Di sini kamu bisa memanggil ulang data terbaru dari Firebase Realtime Database nantinya
        });

        // Menangani tombol back fisik/gesture smartphone agar kembali ke Dashboard
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish(); // Tutup activity status antrean
            }
        });
    }
}