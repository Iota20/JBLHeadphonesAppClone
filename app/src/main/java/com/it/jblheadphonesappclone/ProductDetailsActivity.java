package com.it.jblheadphonesappclone;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.slider.RangeSlider;
import com.google.android.material.slider.Slider;
import com.google.android.material.switchmaterial.SwitchMaterial;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class ProductDetailsActivity extends AppCompatActivity {

    private Headphone headphone;
    private SwitchMaterial ambientSwitch;
    private TextView modeAnc, modeAmbient, modeTalkthru;
    private Slider levelSlider;
    private LinearLayout modeSelector;

    // Smart Audio & Video views
    private SwitchMaterial smartSwitch;
    private LinearLayout layoutAudioMode, layoutVideoMode;
    private View iconContainerAudio, iconContainerVideo;
    private ImageView ivAudioMode, ivVideoMode;
    private TextView tvAudioMode, tvVideoMode;
    private LinearLayout smartModeSelector;

    // Sound Balance views
    private SwitchMaterial balanceSwitch;
    private RangeSlider balanceSlider;
    private View balanceContainer;
    private EditText etBalanceValue;

    private LinearLayout tabGeneral, tabAudio, tabOther;
    private TextView tvGeneral, tvAudio, tvOther;
    private View indicatorGeneral, indicatorAudio, indicatorOther;
    private ScrollView sectionGeneral, sectionAudio, sectionOther;

    private EqualizerView eqPreview;
    private TextView eqNameTextView;
    private List<EqualizerProfile> eqProfiles;
    private int currentEqIndex = 0;

    // Spatial Sound

    private SwitchMaterial spatialSwitch;
    private LinearLayout layoutMovieMode, layoutMusicMode, layoutGameMode;
    private View containerMovie, containerMusic, containerGame;
    private ImageView ivMovie, ivMusic, ivGame;
    private TextView tvMovie, tvMusic, tvGame;
    private LinearLayout spatialModeSelector;

    private ImageView voicePrompts;
    private SwitchMaterial soundOptimizerSwitch;
    private TextView tvSoundSettingName, tvVoiceSettingName;

    private final ActivityResultLauncher<Intent> equalizerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    EqualizerProfile updatedProfile = (EqualizerProfile) result.getData().getSerializableExtra("updatedProfile");
                    if (updatedProfile != null) {
                        headphone.setCurrentEqProfile(updatedProfile);
                        updateProfilesList(updatedProfile);
                        updateEqPreview();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        headphone = (Headphone) getIntent().getSerializableExtra("headphone");

        if (headphone != null) {
            initEqProfiles();
            initViews();
            setupTabs();
            setupUI();
        }

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
        findViewById(R.id.powerButton).setOnClickListener(v -> showPowerMenu());

        findViewById(R.id.voicePrompt).setOnClickListener(v->{
            Intent intent = new Intent(this, VoicePromptActivity.class);
            startActivity(intent);
        });
    }

    private void initEqProfiles() {
        if (eqProfiles == null) {
            eqProfiles = new ArrayList<>();
            eqProfiles.add(EqualizerProfile.getFlat());
            eqProfiles.add(EqualizerProfile.getJazz());
            eqProfiles.add(EqualizerProfile.getVocal());
            eqProfiles.add(EqualizerProfile.getBass());
        }
        updateProfilesList(headphone.getCurrentEqProfile());
    }

    private void updateProfilesList(EqualizerProfile current) {
        boolean found = false;
        for (int i = 0; i < eqProfiles.size(); i++) {
            if (eqProfiles.get(i).getName().equals(current.getName())) {
                eqProfiles.set(i, current);
                currentEqIndex = i;
                found = true;
                break;
            }
        }
        if (!found) {
            eqProfiles.add(current);
            currentEqIndex = eqProfiles.size() - 1;
        }
    }

    private void initViews() {
        ambientSwitch = findViewById(R.id.ambientControlSwitch);
        modeAnc = findViewById(R.id.modeAnc);
        modeAmbient = findViewById(R.id.modeAmbient);
        modeTalkthru = findViewById(R.id.modeTalkthru);
        levelSlider = findViewById(R.id.ambientLevelSlider);
        modeSelector = findViewById(R.id.modeSelector);

        smartSwitch = findViewById(R.id.smartAudioVideoSwitch);
        smartModeSelector = findViewById(R.id.smartModeSelector);
        layoutAudioMode = findViewById(R.id.layoutAudioMode);
        layoutVideoMode = findViewById(R.id.layoutVideoMode);
        iconContainerAudio = findViewById(R.id.iconContainerAudio);
        iconContainerVideo = findViewById(R.id.iconContainerVideo);
        ivAudioMode = findViewById(R.id.ivAudioMode);
        ivVideoMode = findViewById(R.id.ivVideoMode);
        tvAudioMode = findViewById(R.id.tvAudioMode);
        tvVideoMode = findViewById(R.id.tvVideoMode);

        balanceSwitch = findViewById(R.id.soundBalanceSwitch);
        balanceSlider = findViewById(R.id.soundBalanceSlider);
        balanceContainer = findViewById(R.id.soundBalanceContainer);
        etBalanceValue = findViewById(R.id.etSoundBalanceValue);

        tabGeneral = findViewById(R.id.tabGeneral);
        tabAudio = findViewById(R.id.tabAudio);
        tabOther = findViewById(R.id.tabOther);
        tvGeneral = findViewById(R.id.tvGeneral);
        tvAudio = findViewById(R.id.tvAudio);
        tvOther = findViewById(R.id.tvOther);
        indicatorGeneral = findViewById(R.id.indicatorGeneral);
        indicatorAudio = findViewById(R.id.indicatorAudio);
        indicatorOther = findViewById(R.id.indicatorOther);
        sectionGeneral = findViewById(R.id.sectionGeneral);
        sectionAudio = findViewById(R.id.sectionAudio);
        sectionOther = findViewById(R.id.sectionOther);

        eqPreview = findViewById(R.id.eqPreview);
        eqNameTextView = findViewById(R.id.eqNameTextView);

        spatialSwitch = findViewById(R.id.spatialSoundSwitch);
        spatialModeSelector = findViewById(R.id.spatialModeSelector);
        layoutMovieMode = findViewById(R.id.movieMode);
        layoutMusicMode = findViewById(R.id.musicMode);
        layoutGameMode = findViewById(R.id.gameMode);

        containerMovie = findViewById(R.id.iconContainerMovie);
        containerMusic = findViewById(R.id.iconContainerMusic);
        containerGame = findViewById(R.id.iconGameVideo);
        ivMovie = findViewById(R.id.ivMovieMode);
        ivMusic = findViewById(R.id.ivMusicMode);
        ivGame = findViewById(R.id.ivGameMode);
        tvMovie = findViewById(R.id.tvMovieMode);
        tvMusic = findViewById(R.id.tvMusicMode);
        tvGame = findViewById(R.id.tvGameMode);

        SwitchMaterial volumeLimitSwitch = findViewById(R.id.volumeLimiterSwitch);

        volumeLimitSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            headphone.setMaxVolumeLimitOn(isChecked);
        });

        spatialSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            headphone.setSpatialSoundOn(isChecked);
            updateSpatialControlUI();
        });

        layoutMovieMode.setOnClickListener(v -> toggleSpatialMode(Headphone.SpatialSoundMode.MOVIE));
        layoutMusicMode.setOnClickListener(v -> toggleSpatialMode(Headphone.SpatialSoundMode.MUSIC));
        layoutGameMode.setOnClickListener(v -> toggleSpatialMode(Headphone.SpatialSoundMode.GAME));

        ambientSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            headphone.setAmbientSoundControlOn(isChecked);
            updateAmbientControlUI();
        });

        smartSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            headphone.setSmartAudioVideoOn(isChecked);
            updateSmartControlUI();
        });

        balanceSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            headphone.setSoundBalanceOn(isChecked);
            updateSoundBalanceUI();
        });

        balanceSlider.addOnChangeListener((slider, value, fromUser) -> {
            if (fromUser) {
                // RangeSlider has 2 values to start from center
                List<Float> values = slider.getValues();
                float val;
                if (values.get(0) != 0.0f) {
                    val = values.get(0);
                    slider.setValues(val, 0.0f);
                } else {
                    val = values.get(1);
                    slider.setValues(0.0f, val);
                }
                headphone.setSoundBalanceValue((int) val);
                etBalanceValue.setText(String.valueOf((int) val));
            }
        });

        etBalanceValue.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (etBalanceValue.hasFocus()) {
                    try {
                        int val = Integer.parseInt(s.toString());
                        if (val >= -100 && val <= 100) {
                            headphone.setSoundBalanceValue(val);
                            if (val < 0) {
                                balanceSlider.setValues((float) val, 0.0f);
                            } else {
                                balanceSlider.setValues(0.0f, (float) val);
                            }
                        }
                    } catch (NumberFormatException ignored) {}
                }
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        modeAnc.setOnClickListener(v -> toggleMode(Headphone.AmbientSoundMode.ANC));
        modeAmbient.setOnClickListener(v -> toggleMode(Headphone.AmbientSoundMode.AMBIENT_AWARE));
        modeTalkthru.setOnClickListener(v -> toggleMode(Headphone.AmbientSoundMode.TALKTHRU));

        layoutAudioMode.setOnClickListener(v -> toggleSmartMode(Headphone.SmartAudioVideoMode.AUDIO));
        layoutVideoMode.setOnClickListener(v -> toggleSmartMode(Headphone.SmartAudioVideoMode.VIDEO));

        levelSlider.addOnChangeListener((slider, value, fromUser) -> {
            if (fromUser) {
                int intValue = (int) value;
                if (headphone.getCurrentMode() == Headphone.AmbientSoundMode.ANC) {
                    headphone.setAncLevel(intValue);
                } else if (headphone.getCurrentMode() == Headphone.AmbientSoundMode.AMBIENT_AWARE) {
                    headphone.setAmbientAwareLevel(intValue);
                }
            }
        });

        setupEqPreview();

        soundOptimizerSwitch = findViewById(R.id.soundLevelOptimizerSwitch);
        soundOptimizerSwitch.setOnCheckedChangeListener((btn, isChecked) -> {
            if (headphone != null) {
                headphone.setSoundLevelOptimizerOn(isChecked);
            }
        });


// Sound Setting Navigation
        findViewById(R.id.btnPrevSoundSetting).setOnClickListener(v -> cycleSoundSetting(-1));
        findViewById(R.id.btnNextSoundSetting).setOnClickListener(v -> cycleSoundSetting(1));

// Voice Setting Navigation
        findViewById(R.id.btnPrevVoiceSetting).setOnClickListener(v -> cycleVoiceSetting(-1));
        findViewById(R.id.btnNextVoiceSetting).setOnClickListener(v -> cycleVoiceSetting(1));
    }

    private void toggleMode(Headphone.AmbientSoundMode mode) {
        if (headphone.isAmbientSoundControlOn()) {
            headphone.setCurrentMode(mode);
            updateModeSelection();
            updateSliderVisibility();
        }
    }

    private void toggleSmartMode(Headphone.SmartAudioVideoMode mode) {
        if (headphone.isSmartAudioVideoOn()) {
            headphone.setCurrentSmartMode(mode);
            updateSmartModeSelection();
        }
    }

    private void updateSliderVisibility() {
        if (headphone.getCurrentMode() == Headphone.AmbientSoundMode.TALKTHRU) {
            levelSlider.setVisibility(View.GONE);
        } else {
            levelSlider.setVisibility(View.VISIBLE);
            updateSliderValue();
        }
    }

    private void updateSliderValue() {
        switch (headphone.getCurrentMode()) {
            case ANC: levelSlider.setValue(headphone.getAncLevel()); break;
            case AMBIENT_AWARE: levelSlider.setValue(headphone.getAmbientAwareLevel()); break;
        }
    }

    private void setupEqPreview() {
        findViewById(R.id.prevEqButton).setOnClickListener(v -> {
            currentEqIndex = (currentEqIndex - 1 + eqProfiles.size()) % eqProfiles.size();
            updateEqPreview();
        });

        findViewById(R.id.nextEqButton).setOnClickListener(v -> {
            currentEqIndex = (currentEqIndex + 1) % eqProfiles.size();
            updateEqPreview();
        });

        findViewById(R.id.eqPreviewContainer).setOnClickListener(v -> {
            Intent intent = new Intent(this, EqualizerActivity.class);
            intent.putExtra("currentProfile", headphone.getCurrentEqProfile());
            equalizerLauncher.launch(intent);
        });
    }

    private void updateEqPreview() {
        EqualizerProfile profile = eqProfiles.get(currentEqIndex);
        headphone.setCurrentEqProfile(profile);
        eqNameTextView.setText(profile.getName());
        eqPreview.setGains(profile.getGains());
    }

    private void setupTabs() {
        tabGeneral.setOnClickListener(v -> switchSection("General"));
        tabAudio.setOnClickListener(v -> switchSection("Audio"));
        tabOther.setOnClickListener(v -> switchSection("Other"));
    }

    private void switchSection(String section) {
        indicatorGeneral.setBackgroundColor(Color.TRANSPARENT);
        indicatorAudio.setBackgroundColor(Color.TRANSPARENT);
        indicatorOther.setBackgroundColor(Color.TRANSPARENT);
        tvGeneral.setTypeface(null, android.graphics.Typeface.NORMAL);
        tvAudio.setTypeface(null, android.graphics.Typeface.NORMAL);
        tvOther.setTypeface(null, android.graphics.Typeface.NORMAL);
        sectionGeneral.setVisibility(View.GONE);
        sectionAudio.setVisibility(View.GONE);
        sectionOther.setVisibility(View.GONE);

        int orangeColor = Color.parseColor("#FF6600");
        if (section.equals("General")) {
            indicatorGeneral.setBackgroundColor(orangeColor);
            tvGeneral.setTypeface(null, android.graphics.Typeface.BOLD);
            sectionGeneral.setVisibility(View.VISIBLE);
        } else if (section.equals("Audio")) {
            indicatorAudio.setBackgroundColor(orangeColor);
            tvAudio.setTypeface(null, android.graphics.Typeface.BOLD);
            sectionAudio.setVisibility(View.VISIBLE);
            updateEqPreview();
        } else if (section.equals("Other")) {
            indicatorOther.setBackgroundColor(orangeColor);
            tvOther.setTypeface(null, android.graphics.Typeface.BOLD);
            sectionOther.setVisibility(View.VISIBLE);
        }
    }

    private void setupUI() {
        TextView nameTextView = findViewById(R.id.productNameTextView);
        nameTextView.setText(headphone.getName());

        ShapeableImageView productImage = findViewById(R.id.productImageCircle);
        if (headphone.getImageResId() != 0) {
            productImage.setImageResource(headphone.getImageResId());
        }

        if (headphone.getProductType() == Headphone.ProductType.EARBUDS) {
            ProgressBar caseBar = findViewById(R.id.caseBatteryBar);
            TextView caseText = findViewById(R.id.caseBatteryText);

            findViewById(R.id.leftBatteryLayout).setVisibility(View.VISIBLE);
            findViewById(R.id.rightBatteryLayout).setVisibility(View.VISIBLE);
            findViewById(R.id.caseBatteryLayout).setVisibility(View.VISIBLE);
            findViewById(R.id.mainBatteryLayout).setVisibility(View.GONE);

            ProgressBar leftBar = findViewById(R.id.leftBatteryBar);
            TextView leftText = findViewById(R.id.leftBatteryText);
            leftBar.setProgress(headphone.getLeftBattery());
            leftText.setText(String.format(Locale.US, "L %d%%", headphone.getLeftBattery()));

            ProgressBar rightBar = findViewById(R.id.rightBatteryBar);
            TextView rightText = findViewById(R.id.rightBatteryText);
            rightBar.setProgress(headphone.getRightBattery());
            rightText.setText(String.format(Locale.US, "R %d%%", headphone.getRightBattery()));

            if (caseBar != null && caseText != null) {
                caseBar.setProgress(headphone.getCaseBattery());
                caseText.setText(String.format(Locale.US, "Case %d%%", headphone.getCaseBattery()));
            }
        } else {
            findViewById(R.id.leftBatteryLayout).setVisibility(View.GONE);
            findViewById(R.id.rightBatteryLayout).setVisibility(View.GONE);
            findViewById(R.id.mainBatteryLayout).setVisibility(View.VISIBLE);
            findViewById(R.id.caseBatteryLayout).setVisibility(View.GONE);

            ProgressBar mainBar = findViewById(R.id.mainBatteryBar);
            TextView mainText = findViewById(R.id.mainBatteryText);
            mainBar.setProgress(headphone.getHeadphoneBattery());
            mainText.setText(String.format(Locale.US, "%d%%", headphone.getHeadphoneBattery()));
        }

        ambientSwitch.setChecked(headphone.isAmbientSoundControlOn());
        updateAmbientControlUI();

        smartSwitch.setChecked(headphone.isSmartAudioVideoOn());
        updateSmartControlUI();

        balanceSwitch.setChecked(headphone.isSoundBalanceOn());
        int balanceVal = headphone.getSoundBalanceValue();
        etBalanceValue.setText(String.valueOf(balanceVal));
        if (balanceVal < 0) {
            balanceSlider.setValues((float) balanceVal, 0.0f);
        } else {
            balanceSlider.setValues(0.0f, (float) balanceVal);
        }
        updateSoundBalanceUI();

        spatialSwitch.setChecked(headphone.isSpatialSoundOn());
        updateSpatialControlUI();

        SwitchMaterial volumeLimitSwitch = findViewById(R.id.volumeLimiterSwitch);
        if (volumeLimitSwitch != null) {
            volumeLimitSwitch.setChecked(headphone.isMaxVolumeLimitOn());
        }

        if (soundOptimizerSwitch != null) {
            soundOptimizerSwitch.setChecked(headphone.isSoundLevelOptimizerOn());
        }
        updateSoundSettingUI();
        updateVoiceSettingUI();
    }

    private void updateAmbientControlUI() {
        boolean isOn = headphone.isAmbientSoundControlOn();
        float alpha = isOn ? 1.0f : 0.4f;
        modeSelector.setAlpha(alpha);
        levelSlider.setAlpha(alpha);
        levelSlider.setEnabled(isOn);
        updateModeSelection();
        updateSliderVisibility();
    }

    private void updateSmartControlUI() {
        boolean isOn = headphone.isSmartAudioVideoOn();
        float alpha = isOn ? 1.0f : 0.4f;
        smartModeSelector.setAlpha(alpha);
        updateSmartModeSelection();
    }

    private void updateSoundBalanceUI() {
        boolean isOn = headphone.isSoundBalanceOn();
        float alpha = isOn ? 1.0f : 0.4f;
        balanceSlider.setEnabled(isOn);
        balanceSlider.setAlpha(alpha);
        etBalanceValue.setEnabled(isOn);
        findViewById(R.id.balanceLabels).setAlpha(alpha);
    }

    private void updateModeSelection() {
        boolean isOn = headphone.isAmbientSoundControlOn();
        int highlightedColor = Color.parseColor("#FF6600");
        int defaultColor = Color.BLACK;

        modeAnc.setBackgroundResource(0);
        modeAmbient.setBackgroundResource(0);
        modeTalkthru.setBackgroundResource(0);
        modeAnc.setTextColor(defaultColor);
        modeAmbient.setTextColor(defaultColor);
        modeTalkthru.setTextColor(defaultColor);

        if (isOn) {
            switch (headphone.getCurrentMode()) {
                case ANC:
                    modeAnc.setBackgroundResource(R.drawable.bg_mode_selected);
                    modeAnc.setTextColor(highlightedColor);
                    break;
                case AMBIENT_AWARE:
                    modeAmbient.setBackgroundResource(R.drawable.bg_mode_selected);
                    modeAmbient.setTextColor(highlightedColor);
                    break;
                case TALKTHRU:
                    modeTalkthru.setBackgroundResource(R.drawable.bg_mode_selected);
                    modeTalkthru.setTextColor(highlightedColor);
                    break;
            }
        }
    }

    private void updateSmartModeSelection() {
        boolean isOn = headphone.isSmartAudioVideoOn();
        int orangeColor = Color.parseColor("#FF6600");
        int blackColor = Color.BLACK;

        iconContainerAudio.setBackgroundResource(R.drawable.bg_icon_gray_rounded);
        iconContainerVideo.setBackgroundResource(R.drawable.bg_icon_gray_rounded);
        layoutAudioMode.setBackgroundResource(0);
        layoutVideoMode.setBackgroundResource(0);
        
        ivAudioMode.setColorFilter(blackColor);
        ivVideoMode.setColorFilter(blackColor);
        tvAudioMode.setTextColor(blackColor);
        tvVideoMode.setTextColor(blackColor);

        if (isOn) {
            if (headphone.getCurrentSmartMode() == Headphone.SmartAudioVideoMode.AUDIO) {
                layoutAudioMode.setBackgroundResource(R.drawable.bg_mode_selected);
                ivAudioMode.setColorFilter(orangeColor);
                tvAudioMode.setTextColor(orangeColor);
            } else {
                layoutVideoMode.setBackgroundResource(R.drawable.bg_mode_selected);
                ivVideoMode.setColorFilter(orangeColor);
                tvVideoMode.setTextColor(orangeColor);
            }
        }
    }

    private void showPowerMenu() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View view = LayoutInflater.from(this).inflate(R.layout.layout_power_menu, null);
        view.findViewById(R.id.powerOffOption).setOnClickListener(v -> {
            bottomSheetDialog.dismiss();
            android.widget.Toast.makeText(this,
                    "The device has been turned off",
                    android.widget.Toast.LENGTH_SHORT).show();
            new android.os.Handler().postDelayed(this::finish, 1000);
        });
        view.findViewById(R.id.cancelOption).setOnClickListener(v -> bottomSheetDialog.dismiss());
        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.show();
    }

    private void toggleSpatialMode(Headphone.SpatialSoundMode mode) {
        if (headphone.isSpatialSoundOn()) {
            headphone.setCurrentSpatialMode(mode);
            updateSpatialModeSelection();
        }
    }

    private void updateSpatialControlUI() {
        boolean isOn = headphone.isSpatialSoundOn();
        spatialModeSelector.setAlpha(isOn ? 1.0f : 0.5f);
        updateSpatialModeSelection();
    }

    private void updateSpatialModeSelection() {
        boolean isOn = headphone.isSpatialSoundOn();
        Headphone.SpatialSoundMode current = headphone.getCurrentSpatialMode();

        // Reset all
        resetSpatialIcons();

        if (isOn) {
            if (current == Headphone.SpatialSoundMode.MOVIE) {
                containerMovie.setBackgroundResource(R.drawable.bg_icon_orange_rounded);
                ivMovie.setColorFilter(Color.WHITE);
                tvMovie.setTextColor(getResources().getColor(R.color.orange));
            } else if (current == Headphone.SpatialSoundMode.MUSIC) {
                containerMusic.setBackgroundResource(R.drawable.bg_icon_orange_rounded);
                ivMusic.setColorFilter(Color.WHITE);
                tvMusic.setTextColor(getResources().getColor(R.color.orange));
            } else if (current == Headphone.SpatialSoundMode.GAME) {
                containerGame.setBackgroundResource(R.drawable.bg_icon_orange_rounded);
                ivGame.setColorFilter(Color.WHITE);
                tvGame.setTextColor(getResources().getColor(R.color.orange));
            }
        }
    }

    private void resetSpatialIcons() {
        containerMovie.setBackgroundResource(R.drawable.bg_icon_gray_rounded);
        containerMusic.setBackgroundResource(R.drawable.bg_icon_gray_rounded);
        containerGame.setBackgroundResource(R.drawable.bg_icon_gray_rounded);

        ivMovie.setColorFilter(Color.BLACK);
        ivMusic.setColorFilter(Color.BLACK);
        ivGame.setColorFilter(Color.BLACK);

        tvMovie.setTextColor(Color.BLACK);
        tvMusic.setTextColor(Color.BLACK);
        tvGame.setTextColor(Color.BLACK);
    }

    private void cycleSoundSetting(int delta) {
        Headphone.SoundSettingMode[] modes = Headphone.SoundSettingMode.values();
        int nextIndex = (headphone.getCurrentSoundSetting().ordinal() + delta + modes.length) % modes.length;
        headphone.setCurrentSoundSetting(modes[nextIndex]);
        updateSoundSettingUI();
    }

    private void cycleVoiceSetting(int delta) {
        Headphone.VoiceSettingMode[] modes = Headphone.VoiceSettingMode.values();
        int nextIndex = (headphone.getCurrentVoiceSetting().ordinal() + delta + modes.length) % modes.length;
        headphone.setCurrentVoiceSetting(modes[nextIndex]);
        updateVoiceSettingUI();
    }

    private void updateSoundSettingUI() {
        String text = headphone.getCurrentSoundSetting().name().replace("_", " ");
        // Convert to Title Case (e.g., INCREASED BASS -> Increased Bass)
        ((TextView)findViewById(R.id.tvSoundSettingName)).setText(text.substring(0,1) + text.substring(1).toLowerCase());
    }

    private void updateVoiceSettingUI() {
        String text = headphone.getCurrentVoiceSetting().name();
        ((TextView)findViewById(R.id.tvVoiceSettingName)).setText(text.substring(0,1) + text.substring(1).toLowerCase());
    }


    @Override
    public void finish() {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("updatedHeadphone", headphone);
        setResult(RESULT_OK, resultIntent);
        super.finish();
    }
}