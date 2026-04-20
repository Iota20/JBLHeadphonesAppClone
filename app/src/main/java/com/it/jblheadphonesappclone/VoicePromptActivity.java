package com.it.jblheadphonesappclone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class VoicePromptActivity extends AppCompatActivity {

    private SwitchMaterial voicePromptSwitch;
    private TextView voicePromptInfo;
    private ImageView languageSelector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_voice_prompt);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        voicePromptSwitch = findViewById(R.id.voicePromptSwitch);
        voicePromptInfo = findViewById(R.id.voicePromptInfo);
        languageSelector = findViewById(R.id.languageSelector);

        updateVoiceInfoText(voicePromptSwitch.isChecked());

        // 2. UPDATE TEXT WHEN TOGGLED
        voicePromptSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateVoiceInfoText(isChecked);
        });

        // Back Button Logic
        findViewById(R.id.backButton).setOnClickListener(v -> finish());


        // Language Dropdown UI Logic (Display only)
        languageSelector.setOnClickListener(v -> {
            android.widget.Toast.makeText(this, "Language selection opened", android.widget.Toast.LENGTH_SHORT).show();
        });

    }

    private void updateVoiceInfoText(boolean isVoiceActive) {
        if (isVoiceActive) {
            voicePromptInfo.setText("You will hear a voice when\nactivating or deactivating features");
        } else {
            voicePromptInfo.setText("You will hear a tone when\nactivating or deactivating features");
        }
    }
}