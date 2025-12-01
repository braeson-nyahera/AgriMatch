package com.alvaro.dfa.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.alvaro.dfa.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    String temp, rainfall, ph, humidity, altitude, selectedSoilType;

    private final String[] soilType = {"Select", "Loam", "Silty-Loam", "Sandy-Loam", "Red-Loam", "Volcanic-Loam", "Clay-Loam", "Clay", "Sand", "Alluvial", "Ferralsol", "Lateritic", "Black-Cotton", "Black Soil (Vertisol)", "Red-Volcanic", "Volcanic"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.soilTypeTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                soilTypePickDialog();
            }
        });

        binding.analyseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                validateData();
            }
        });
    }

    private void validateData() {

        //Get data
        temp = binding.tempEt.getText().toString().trim();
        rainfall = binding.rainfallEt.getText().toString().trim();
        ph = binding.phEt.getText().toString().trim();
        humidity = binding.humidityEt.getText().toString().trim();
        altitude = binding.altitudeEt.getText().toString().trim();
        selectedSoilType = binding.soilTypeTv.getText().toString().trim();

        //Validate data
        if (TextUtils.isEmpty(temp)) {
            Toast.makeText(this, "Enter temperature", Toast.LENGTH_SHORT).show();
        } else if (TextUtils.isEmpty(rainfall)) {
            Toast.makeText(this, "Enter rainfall", Toast.LENGTH_SHORT).show();
        } else if (TextUtils.isEmpty(ph)) {
            Toast.makeText(this, "Enter pH value", Toast.LENGTH_SHORT).show();
        } else if (TextUtils.isEmpty(humidity)) {
            Toast.makeText(this, "Enter humidity", Toast.LENGTH_SHORT).show();
        } else if (TextUtils.isEmpty(altitude)) {
            Toast.makeText(this, "Enter altitude", Toast.LENGTH_SHORT).show();
        } else if (TextUtils.isEmpty(selectedSoilType) || selectedSoilType.equals("Select")) {
            Toast.makeText(this, "Choose soil type", Toast.LENGTH_SHORT).show();
        } else {
            Analyze();
        }
    }

    private void Analyze() {
        Intent intent = new Intent(MainActivity.this, AnalysisActivity.class);
        temp = binding.tempEt.getText().toString();
        rainfall = binding.rainfallEt.getText().toString();
        ph = binding.phEt.getText().toString();
        humidity = binding.humidityEt.getText().toString();
        altitude = binding.altitudeEt.getText().toString();
        selectedSoilType = binding.soilTypeTv.getText().toString().trim();

        intent.putExtra("Temperature", temp);
        intent.putExtra("Rainfall", rainfall);
        intent.putExtra("pH", ph);
        intent.putExtra("Humidity", humidity);
        intent.putExtra("Altitude", altitude);
        intent.putExtra("SoilType", selectedSoilType);
        startActivity(intent);
    }

    private void soilTypePickDialog() {
        // Alert dialog for levels
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select level")
                .setItems(soilType, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        // Get clicked item from list
                        selectedSoilType = soilType[i];
                        // Set clicked item to TextView
                        binding.soilTypeTv.setText(selectedSoilType);
                    }
                })
                .show();
    }
}