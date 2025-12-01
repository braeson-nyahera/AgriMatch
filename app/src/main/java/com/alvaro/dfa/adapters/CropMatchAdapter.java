// CropMatchAdapter.java
package com.alvaro.dfa.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alvaro.dfa.R;
import com.alvaro.dfa.activities.CropInfoActivity;
import com.alvaro.dfa.models.CropMatch;
import java.util.List;

public class CropMatchAdapter extends RecyclerView.Adapter<CropMatchAdapter.ViewHolder> {
    private Context context;
    private List<CropMatch> cropList;

    public CropMatchAdapter(Context context, List<CropMatch> cropList) {
        this.context = context;
        this.cropList = cropList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_crop_match, parent, false);
        return new ViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CropMatch crop = cropList.get(position);
        holder.cropName.setText(crop.name);
        holder.cropScore.setText(crop.matchPercent + "%");
        holder.cropImage.setImageResource(crop.imageResId);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, CropInfoActivity.class);

            // Put all crops as "notPressed" by default
            String[] allCrops = {
                    "Apple", "Avocado", "Coffee (Arabica)", "Coffee (Robusta)", "Macadamia", "Banana", "Tea", "Mango", "Pineapple", "Passion",
                    "Pawpaw (Papaya)", "Orange", "Tangerine", "Lemon", "Sugarcane", "Maize (Corn)", "Onion", "Rice (Paddy)", "Sukuma Wiki (Collard Kale)", "Tomato", "Wheat"
            };
            for (String cropName : allCrops) {
                intent.putExtra(cropName, "notPressed");
            }

            // Set the clicked one as "pressed"
            intent.putExtra("pressed", crop.name);

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return cropList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView cropName, cropScore;
        ImageView cropImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cropName = itemView.findViewById(R.id.cropName);
            cropScore = itemView.findViewById(R.id.cropScore);
            cropImage = itemView.findViewById(R.id.cropImage);
        }
    }
}
