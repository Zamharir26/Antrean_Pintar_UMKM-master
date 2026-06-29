package com.example.antreanpintarumkm;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class RegisterActivity extends AppCompatActivity {

    EditText etNama, etEmail, etWhatsapp, etPassword, etKonfirmasiPassword;
    Button btnDaftar;

    FirebaseAuth mAuth;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        etWhatsapp = findViewById(R.id.etWhatsapp);
        etPassword = findViewById(R.id.etPassword);
        etKonfirmasiPassword = findViewById(R.id.etKonfirmasiPassword);
        btnDaftar = findViewById(R.id.btnDaftar);

        mAuth = FirebaseAuth.getInstance();

        btnDaftar.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {

        String nama = etNama.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String whatsapp = etWhatsapp.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String konfirmasi = etKonfirmasiPassword.getText().toString().trim();

        if (TextUtils.isEmpty(nama)) {
            etNama.setError("Nama harus diisi");
            return;
        }

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email harus diisi");
            return;
        }

        if (TextUtils.isEmpty(whatsapp)) {
            etWhatsapp.setError("Nomor WhatsApp harus diisi");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password harus diisi");
            return;
        }

        if (!password.equals(konfirmasi)) {
            etKonfirmasiPassword.setError("Konfirmasi password tidak sama");
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Password minimal 6 karakter");
            return;
        }

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        FirebaseUser firebaseUser = mAuth.getCurrentUser();

                        if (firebaseUser != null) {

                            String uid = firebaseUser.getUid();

                            databaseReference = FirebaseDatabase
                                    .getInstance()
                                    .getReference("Users");

                            User user = new User(nama, email, whatsapp);

                            databaseReference.child(uid)
                                    .setValue(user)
                                    .addOnCompleteListener(task1 -> {

                                        if (task1.isSuccessful()) {

                                            Toast.makeText(
                                                    RegisterActivity.this,
                                                    "Registrasi Berhasil",
                                                    Toast.LENGTH_SHORT
                                            ).show();

                                            // PERBAIKAN: Memanggil DashboardActivity secara langsung
                                            Intent intent = new Intent(
                                                    RegisterActivity.this,
                                                    DashboardActivity.class
                                            );

                                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                                                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

                                            startActivity(intent);
                                            finish();

                                        } else {

                                            Toast.makeText(
                                                    RegisterActivity.this,
                                                    "Gagal menyimpan data",
                                                    Toast.LENGTH_SHORT
                                            ).show();

                                        }

                                    });

                        }

                    } else {

                        Toast.makeText(
                                RegisterActivity.this,
                                task.getException().getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }
}