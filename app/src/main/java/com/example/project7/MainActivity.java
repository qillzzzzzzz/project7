package com.example.project7;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText etTinggi, etBerat;
    Button btnHitung;
    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTinggi = findViewById(R.id.etTinggi);
        etBerat = findViewById(R.id.etBerat);
        btnHitung = findViewById(R.id.btnHitung);
        tvHasil = findViewById(R.id.tvHasil);

        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double tinggiCm = Double.parseDouble(etTinggi.getText().toString());
                double berat = Double.parseDouble(etBerat.getText().toString());

                double tinggiM = tinggiCm / 100;
                double bmi = berat / (tinggiM * tinggiM);

                String kategori;

                if (bmi < 18.5) {
                    kategori = "Kurus";
                } else if (bmi < 24.9) {
                    kategori = "Ideal";
                } else if (bmi < 30) {
                    kategori = "Overweight";
                } else {
                    kategori = "Obesitas";
                }

                tvHasil.setText(
                        "BMI: " + String.format("%.1f", bmi) +
                                "\nKategori: " + kategori
                );
            }
        });
    }
}
