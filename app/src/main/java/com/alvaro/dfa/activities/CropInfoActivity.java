package com.alvaro.dfa.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.alvaro.dfa.databinding.ActivityCropInfoBinding;

public class CropInfoActivity extends AppCompatActivity {

    private ActivityCropInfoBinding binding;

    String pressed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityCropInfoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intent = getIntent();
        pressed = intent.getStringExtra("pressed");

        if (pressed == null) {
            Toast.makeText(this, "No crop selected", Toast.LENGTH_SHORT).show();
            finish(); // Or load a default page
            return;
        }

        binding.btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        switch (pressed) {
            case "Apple":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/apple_farming_guide.html");
                break;
            case "Avocado":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/avocado_farming_guide.html");
                break;
            case "Coffee (Arabica)":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/coffee_arabica_farming_guide.html");
                break;
            case "Coffee (Robusta)":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/coffee_robusta_farming_guide.html");
                break;
            case "Macadamia":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/macadamia_farming_guide.html");
                break;
            case "Banana":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/banana_farming_guide.html");
                break;
            case "Tea":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/tea_farming_guide.html");
                break;
            case "Mango":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/mango_farming_guide.html");
                break;
            case "Pineapple":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/pineapple_farming_guide.html");
                break;
            case "Passion":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/passion_farming_guide.html");
                break;
            case "Pawpaw (Papaya)":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/pawpaw_farming_guide.html");
                break;
            case "Orange":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/orange_farming_guide.html");
                break;
            case "Tangerine":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/tangerine_farming_guide.html");
                break;
            case "Lemon":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/lemon_farming_guide.html");
                break;
            case "Sugarcane":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/sugarcane_farming_guide.html");
                break;
            case "Maize (Corn)":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/maize_farming_guide.html");
                break;
            case "Onion":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/onion_farming_guide.html");
                break;
            case "Rice (Paddy)":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/rice_farming_guide.html");
                break;
            case "Sukuma Wiki (Collard Kale)":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/sukuma_farming_guide.html");
                break;
            case "Tomato":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/tomato_farming_guide.html");
                break;
            case "Wheat":
                binding.nameTv.setText(pressed + " Farming Manual");
                binding.webView.loadUrl("file:///android_asset/pages/wheat_farming_guide.html");
                break;
        }
        binding.webView.getSettings().setBuiltInZoomControls(true);
        binding.webView.getSettings().setDisplayZoomControls(false);
    }
}