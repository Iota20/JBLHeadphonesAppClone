package com.it.jblheadphonesappclone;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class EditEqualizerActivity extends AppCompatActivity {

    private EqualizerView editEqView;
    private LinearLayout editEqBandsLayout;
    private LinearLayout editFreqLabels;
    private EqualizerProfile profile;
    private TextView tvProfileName;
    private String[] frequencies = {"32", "64", "125", "250", "500", "1k", "2k", "4k", "8k", "16k"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_equalizer);

        editEqView = findViewById(R.id.editEqView);
        editEqBandsLayout = findViewById(R.id.editEqBandsLayout);
        editFreqLabels = findViewById(R.id.editFreqLabels);
        tvProfileName = findViewById(R.id.tvProfileName);

        profile = (EqualizerProfile) getIntent().getSerializableExtra("profile");
        if (profile == null) {
            profile = EqualizerProfile.getFlat();
        }

        tvProfileName.setText(profile.getName());

        editEqBandsLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                editEqBandsLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                setupBands();
                setupFreqLabels();
                updateUI();
            }
        });

        findViewById(R.id.editEqBackButton).setOnClickListener(v -> finish());
        
        findViewById(R.id.btnEditName).setOnClickListener(v -> showEditNameDialog());

        findViewById(R.id.saveEqButton).setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra("updatedProfile", profile);
            setResult(RESULT_OK, data);
            finish();
        });
    }

    private void showEditNameDialog() {
        EditText editText = new EditText(this);
        editText.setText(profile.getName());
        editText.setSelectAllOnFocus(true);

        new AlertDialog.Builder(this)
                .setTitle("Edit Profile Name")
                .setView(editText)
                .setPositiveButton("Save", (dialog, which) -> {
                    String newName = editText.getText().toString().trim();
                    if (!newName.isEmpty()) {
                        profile.setName(newName);
                        tvProfileName.setText(newName);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void setupBands() {
        editEqBandsLayout.removeAllViews();
        
        // The drawing height of the EqualizerView is containerHeight - paddingTop - paddingBottom
        // activity_edit_equalizer.xml has paddingTop=120dp, paddingBottom=60dp for EqualizerView
        // We must match this for the sliders.
        int containerHeight = editEqBandsLayout.getHeight();
        float density = getResources().getDisplayMetrics().density;
        int paddingTop = (int) (120 * density);
        int paddingBottom = (int) (60 * density);
        int drawingHeight = containerHeight - paddingTop - paddingBottom;

        float[] gains = profile.getGains();
        for (int i = 0; i < 10; i++) {
            View bandView = LayoutInflater.from(this).inflate(R.layout.layout_eq_band, editEqBandsLayout, false);
            EditText gainEdit = bandView.findViewById(R.id.gainValue);
            SeekBar seekBar = bandView.findViewById(R.id.eqSeekBar);

            gainEdit.setText(String.format(Locale.US, "%.1f", gains[i]));

            // Increase max for float precision (e.g., 0.1 steps)
            seekBar.setMax(240);
            seekBar.setProgress((int) ((gains[i] + 12) * 10));
            
            // Set SeekBar width to match exactly the curve drawing height
            ViewGroup.LayoutParams lp = seekBar.getLayoutParams();
            lp.width = drawingHeight;
            seekBar.setLayoutParams(lp);

            seekBar.setThumbOffset(0);
            seekBar.setPadding(0, 0, 0, 0);

            final int index = i;
            
            gainEdit.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if (gainEdit.hasFocus()) {
                        try {
                            float val = Float.parseFloat(s.toString());
                            if (val >= -12f && val <= 12f) {
                                profile.getGains()[index] = val;
                                seekBar.setProgress((int) ((val + 12) * 10));
                                editEqView.setGains(profile.getGains());
                            }
                        } catch (NumberFormatException ignored) {}
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });

            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    if (fromUser) {
                        float gain = (progress / 10.0f) - 12.0f;
                        profile.getGains()[index] = gain;
                        gainEdit.setText(String.format(Locale.US, "%.1f", gain));
                        editEqView.setGains(profile.getGains());
                    }
                }
                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {}
                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {}
            });

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1.0f);
            bandView.setLayoutParams(params);
            editEqBandsLayout.addView(bandView);
        }
    }

    private void setupFreqLabels() {
        editFreqLabels.removeAllViews();
        for (String freq : frequencies) {
            TextView tv = new TextView(this);
            tv.setText(freq);
            tv.setTextSize(10);
            tv.setGravity(android.view.Gravity.CENTER);
            tv.setTextColor(android.graphics.Color.GRAY);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
            tv.setLayoutParams(params);
            editFreqLabels.addView(tv);
        }
    }

    private void updateUI() {
        editEqView.setGains(profile.getGains());
    }
}