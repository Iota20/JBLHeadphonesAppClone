package com.it.jblheadphonesappclone;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class EqualizerActivity extends AppCompatActivity {

    private EqualizerView detailedEqView;
    private RecyclerView presetsRecyclerView;
    private LinearLayout eqFreqLabels;
    private EqualizerProfile currentProfile;
    private List<EqualizerProfile> presets;
    private String[] frequencies = {"32", "64", "125", "250", "500", "1k", "2k", "4k", "8k", "16k"};

    private final ActivityResultLauncher<Intent> editEqLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    EqualizerProfile updatedProfile = (EqualizerProfile) result.getData().getSerializableExtra("updatedProfile");
                    if (updatedProfile != null) {
                        currentProfile = updatedProfile;
                        // Refresh presets to include updated custom profile
                        setupPresets();
                        updateUI();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equalizer);

        detailedEqView = findViewById(R.id.detailedEqView);
        presetsRecyclerView = findViewById(R.id.presetsRecyclerView);
        eqFreqLabels = findViewById(R.id.eqFreqLabels);

        currentProfile = (EqualizerProfile) getIntent().getSerializableExtra("currentProfile");
        if (currentProfile == null) {
            currentProfile = EqualizerProfile.getFlat();
        }

        setupFreqLabels();
        setupPresets();
        updateUI();

        findViewById(R.id.eqBackButton).setOnClickListener(v -> finish());
        
        findViewById(R.id.settingsButton).setOnClickListener(v -> {
            Intent intent = new Intent(this, EditEqualizerActivity.class);
            intent.putExtra("profile", currentProfile);
            editEqLauncher.launch(intent);
        });

        findViewById(R.id.deleteButton).setOnClickListener(v -> Toast.makeText(this, "Delete clicked", Toast.LENGTH_SHORT).show());
    }

    private void setupFreqLabels() {
        eqFreqLabels.removeAllViews();
        for (String freq : frequencies) {
            TextView tv = new TextView(this);
            tv.setText(freq);
            tv.setTextSize(10);
            tv.setGravity(android.view.Gravity.CENTER);
            tv.setTextColor(android.graphics.Color.GRAY);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
            tv.setLayoutParams(params);
            eqFreqLabels.addView(tv);
        }
    }

    private void setupPresets() {
        presets = new ArrayList<>();
        presets.add(EqualizerProfile.getFlat());
        presets.add(EqualizerProfile.getJazz());
        presets.add(EqualizerProfile.getVocal());
        presets.add(EqualizerProfile.getBass());

        // Ensure the current profile is represented correctly in the presets list
        boolean found = false;
        for (int i = 0; i < presets.size(); i++) {
            if (presets.get(i).getName().equals(currentProfile.getName())) {
                presets.set(i, currentProfile);
                found = true;
                break;
            }
        }
        if (!found) {
            presets.add(currentProfile);
        }

        presetsRecyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        presetsRecyclerView.setAdapter(new PresetsAdapter());
    }

    private void updateUI() {
        detailedEqView.setGains(currentProfile.getGains());
        if (presetsRecyclerView.getAdapter() != null) {
            presetsRecyclerView.getAdapter().notifyDataSetChanged();
        }
    }

    @Override
    public void finish() {
        Intent data = new Intent();
        data.putExtra("updatedProfile", currentProfile);
        setResult(RESULT_OK, data);
        super.finish();
    }

    class PresetsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private static final int TYPE_PRESET = 0;
        private static final int TYPE_ADD = 1;

        @Override
        public int getItemViewType(int position) {
            return position < presets.size() ? TYPE_PRESET : TYPE_ADD;
        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_eq_preset, parent, false);
            return new RecyclerView.ViewHolder(view) {};
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            View circle = holder.itemView.findViewById(R.id.presetCircle);
            View circleBackground = holder.itemView.findViewById(R.id.circleBackground);
            TextView name = holder.itemView.findViewById(R.id.presetName);
            ImageView plus = holder.itemView.findViewById(R.id.plusIcon);

            if (getItemViewType(position) == TYPE_PRESET) {
                EqualizerProfile profile = presets.get(position);
                name.setText(profile.getName());
                name.setVisibility(View.VISIBLE);
                plus.setVisibility(View.GONE);

                // Highlight selected
                if (profile.getName().equals(currentProfile.getName())) {
                    circleBackground.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#FF6600")));
                    name.setTextColor(Color.WHITE);
                } else {
                    circleBackground.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#EEEEEE")));
                    name.setTextColor(Color.BLACK);
                }

                circle.setOnClickListener(v -> {
                    currentProfile = profile;
                    updateUI();
                });
            } else {
                name.setVisibility(View.GONE);
                plus.setVisibility(View.VISIBLE);
                circleBackground.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#CCCCCC")));
                circle.setOnClickListener(v -> Toast.makeText(EqualizerActivity.this, "Add new preset", Toast.LENGTH_SHORT).show());
            }
        }

        @Override
        public int getItemCount() {
            return presets.size() + 1;
        }
    }
}