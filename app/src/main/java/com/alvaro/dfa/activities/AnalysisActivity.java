package com.alvaro.dfa.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.alvaro.dfa.R;
import com.alvaro.dfa.adapters.CropMatchAdapter;
import com.alvaro.dfa.databinding.ActivityAnalysisBinding;
import com.alvaro.dfa.models.CropCondition;
import com.alvaro.dfa.models.CropMatch;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AnalysisActivity extends AppCompatActivity {

    private ActivityAnalysisBinding binding;

    private PopupWindow popupWindow;
    double temp, rainfall, ph, humidity, altitude;
    String soil;
    String pressed = "pressed", notPressed = "notPressed";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAnalysisBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        temp = Double.parseDouble(getIntent().getExtras().getString("Temperature"));
        rainfall = Double.parseDouble(getIntent().getExtras().getString("Rainfall"));
        ph = Double.parseDouble(getIntent().getExtras().getString("pH"));
        humidity = Double.parseDouble(getIntent().getExtras().getString("Humidity"));
        altitude = Double.parseDouble(getIntent().getExtras().getString("Altitude"));
        soil = getIntent().getExtras().getString("SoilType");

        analyse();

        binding.btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        binding.conditionsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPopupWindow();
            }
        });

        binding.modifyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private void analyse() {
        List<CropCondition> crops = Arrays.asList(
                new CropCondition("Apple", 7, 24, 600, 1200, 6.0, 7.0, 65, 95, 1000, 2000, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Silty-Loam", "Volcanic")),
                new CropCondition("Avocado", 15, 30, 1000, 1500, 5.0, 6.5, 60, 80, 0, 2400, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Red-Loam", "Lateritic", "Volcanic")),
                new CropCondition("Coffee (Arabica)", 15, 22, 1500, 2500, 4.5, 6.0, 60, 80, 1000, 2000, Arrays.asList("Red-Loam", "Clay-Loam", "Sandy-Loam", "Silty-Loam", "Volcanic-Loam")),
                new CropCondition("Coffee (Robusta)", 22, 30, 2000, 3000, 4.5, 6.5, 70, 85, 0, 800, Arrays.asList("Red-Loam", "Clay-Loam", "Sandy-Loam", "Ferralsols", "Volcanic")),
                new CropCondition("Macadamia", 16, 25, 1000, 2000, 5.0, 6.5, 65, 80, 0, 1200, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Red-Loam", "Lateritic", "Volcanic")),
                new CropCondition("Banana", 26, 30, 1200, 2500, 5.5, 7.0, 60, 90, 0, 1000, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Silty-Loam", "Volcanic")),
                new CropCondition("Tea", 18, 30, 1200, 2500, 4.5, 5.5, 70, 90, 600, 2000, Arrays.asList("Red-Loam", "Clay-Loam", "Sandy-Loam", "Ferralsols", "Volcanic")),
                new CropCondition("Mango", 24, 30, 700, 2000, 5.5, 7.5, 60, 80, 0, 1200, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Red-Loam", "Lateritic", "Alluvial")),
                new CropCondition("Pineapple", 20, 30, 1000, 2500, 4.5, 6.5, 60, 80, 0, 1000, Arrays.asList("Loam", "Sandy-Loam", "Silty-Loam", "Lateritic", "Volcanic")),
                new CropCondition("Passion", 18, 25, 1000, 2500, 6.0, 7.0, 65, 85, 500, 2000, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Red-Loam", "Volcanic")),
                new CropCondition("Pawpaw (Papaya)", 21, 33, 1000, 1500, 5.5, 7.0, 60, 80, 0, 1500, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Lateritic", "Alluvial", "Volcanic")),
                new CropCondition("Orange", 15, 30, 800, 1600, 6.0, 7.5, 50, 80, 0, 1200, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Red-Loam", "Alluvial", "Volcanic")),
                new CropCondition("Tangerine", 15, 30, 800, 1600, 6.0, 7.5, 50, 80, 0, 1200, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Red-Loam", "Alluvial", "Volcanic")),
                new CropCondition("Lemon", 15, 30, 800, 1600, 6.0, 7.5, 50, 80, 0, 1200, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Red-Loam", "Alluvial", "Volcanic")),
                new CropCondition("Sugarcane", 21, 27, 1200, 1500, 5.5, 6.5, 60, 90, 0, 1600, Arrays.asList("Loam", "Sandy-Loam", "Clay-Loam", "Silty-Loam", "Alluvial", "Black-Cotton", "Red-Volcanic")),
                new CropCondition("Maize (Corn)", 18, 30, 500, 800, 5.5, 7.0, 65, 95, 0, 2200, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Silty-Loam", "Alluvial", "Volcanic")),
                new CropCondition("Onion", 13, 25, 350, 700, 6.0, 6.8, 50, 70, 500, 2000, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Silty-Loam", "Black Soil (Vertisol)", "Volcanic")),
                new CropCondition("Rice (Paddy)", 20, 30, 1200, 2000, 5.5, 6.5, 70, 90, 0, 1500, Arrays.asList("Loam", "Sandy-Loam", "Clay", "Clay-Loam", "Silty-Clay", "Black Soil (Vertisol)", "Alluvial")),
                new CropCondition("Sukuma Wiki (Collard Kale)", 15, 25, 600, 1200, 6.0, 7.0, 65, 95, 800, 2200, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Alluvial", "Volcanic")),
                new CropCondition("Tomato", 15, 28, 600, 1200, 5.5, 7.0, 60, 80, 0, 2000, Arrays.asList("Loam", "Clay-Loam", "Sandy-Loam", "Silty-Loam", "Alluvial", "Volcanic")),
                new CropCondition("Wheat", 12, 25, 500, 1000, 6.0, 7.5, 65, 95, 0, 3000, Arrays.asList("Loam", "Clay-Loam", "Silty-Loam", "Alluvial", "Black Soil (Vertisol)", "Red-Volcanic"))
        );

        List<CropMatch> matches = new ArrayList<>();

        for (CropCondition crop : crops) {
            int score = crop.getMatchScore(temp, rainfall, ph, humidity, altitude, soil);
            if (score >= 50) {
                int imageResId = getImageResource(crop.name);
                matches.add(new CropMatch(crop.name, score, imageResId));
            }
        }

        // Sort by score descending
        Collections.sort(matches, (a, b) -> b.matchPercent - a.matchPercent);

        // Display in RecyclerView
        binding.recyclerView.setVisibility(View.VISIBLE);

        binding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2)); // 2 columns
        binding.recyclerView.setAdapter(new CropMatchAdapter(this, matches));
    }

    private void showPopupWindow() {

        LayoutInflater layoutInflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
        View popupView = layoutInflater.inflate(R.layout.popup_layout, null);

        //Create the Popup Window
        View rootView = findViewById(android.R.id.content);
        final int MARGIN = 30;
        int parentWidth = rootView.getWidth();
        int popupWidth = parentWidth - (2 * MARGIN);
        int height = LinearLayout.LayoutParams.WRAP_CONTENT;
        boolean focusable = false; //Tap outside should not dismiss the popup
        popupWindow = new PopupWindow(popupView, popupWidth, height, focusable);

        //Show the popup window anchored to the root content view
        popupWindow.showAtLocation(rootView, Gravity.CENTER, 0, 0);

        TextView tempTv = popupView.findViewById(R.id.tempTv);
        TextView rainfallTv = popupView.findViewById(R.id.rainfallTv);
        TextView phTv = popupView.findViewById(R.id.phTv);
        TextView humidityTv = popupView.findViewById(R.id.humidityTv);
        TextView altitudeTv = popupView.findViewById(R.id.altitudeTv);
        TextView soilTv = popupView.findViewById(R.id.soilTv);
        ImageView btnClose = popupView.findViewById(R.id.btnClose);

        tempTv.setText("Temperature: " + temp + "°C");
        rainfallTv.setText("Rainfall: " + rainfall + "mm");
        phTv.setText("pH value: " + ph);
        humidityTv.setText("Humidity: " + humidity + "%");
        altitudeTv.setText("Altitude: " + altitude + "m");
        soilTv.setText("Soil: " + soil);

        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                popupWindow.dismiss();
            }
        });
    }

    private int getImageResource(String name) {
        switch (name) {
            case "Apple": return R.drawable.apple;
            case "Avocado": return R.drawable.avocado;
            case "Coffee (Arabica)":
            case "Coffee (Robusta)": return R.drawable.coffee;
            case "Macadamia": return R.drawable.macadamia;
            case "Banana": return R.drawable.banana;
            case "Tea": return R.drawable.tea_leaves;
            case "Mango": return R.drawable.mango;
            case "Pineapple": return R.drawable.pineapple;
            case "Passion": return R.drawable.passion;
            case "Pawpaw (Papaya)": return R.drawable.pawpaw;
            case "Orange": return R.drawable.orange;
            case "Tangerine": return R.drawable.tangerine;
            case "Lemon": return R.drawable.lemon;
            case "Sugarcane": return R.drawable.sugarcane;
            case "Maize (Corn)": return R.drawable.maize;
            case "Onion": return R.drawable.onion;
            case "Rice (Paddy)": return R.drawable.rice;
            case "Sukuma Wiki (Collard Kale)": return R.drawable.sukuma;
            case "Tomato": return R.drawable.tomato;
            case "Wheat": return R.drawable.wheat;
            default: return R.drawable.no_image;
        }
    }
}