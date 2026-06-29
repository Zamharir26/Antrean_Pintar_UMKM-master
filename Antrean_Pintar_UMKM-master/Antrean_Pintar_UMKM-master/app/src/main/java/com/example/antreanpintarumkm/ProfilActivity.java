package com.example.antreanpintarumkm;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfilActivity extends AppCompatActivity {

    private TextView tvNama, tvEmail, tvWhatsapp;
    private FirebaseAuth mAuth;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        tvNama = findViewById(R.id.tvNamaProfil);
        tvEmail = findViewById(R.id.tvEmailProfil);
        tvWhatsapp = findViewById(R.id.tvWhatsappProfil);

        mAuth = FirebaseAuth.getInstance();
        FirebaseUser firebaseUser = mAuth.getCurrentUser();

        if (firebaseUser != null) {
            String uid = firebaseUser.getUid();
            databaseReference = FirebaseDatabase.getInstance().getReference("Users").child(uid);

            // Mengambil data profil riil secara langsung dari Firebase
            databaseReference.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        String nama = snapshot.child("nama").getValue(String.class);
                        String email = snapshot.child("email").getValue(String.class);
                        String whatsapp = snapshot.child("whatsapp").getValue(String.class);

                        tvNama.setText(nama);
                        tvEmail.setText(email);
                        tvWhatsapp.setText(whatsapp);
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(ProfilActivity.this, "Gagal memuat data", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Kembali ke Dashboard saat tombol back ditekan
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });
    }
}