package com.it.jblheadphonesappclone;

import java.io.Serializable;

public class Headphone implements Serializable {
    public enum ProductType {
        EARBUDS, HEADPHONES
    }

    public enum AmbientSoundMode {
        ANC, AMBIENT_AWARE, TALKTHRU
    }

    public enum SmartAudioVideoMode {
        AUDIO, VIDEO
    }

    public enum SpatialSoundMode {
        MOVIE, MUSIC, GAME
    }

    private String name;
    private ProductType productType;
    private int ancLevel;
    private int ambientAwareLevel;
    private AmbientSoundMode currentMode;
    private boolean ambientSoundControlOn;
    private EqualizerProfile currentEqProfile;

    private boolean smartAudioVideoOn;
    private SmartAudioVideoMode currentSmartMode;

    private boolean spatialSoundOn;
    private SpatialSoundMode currentSpatialMode;

    private boolean powerSavingOn;
    private boolean findingBuds;
    private int imageResId;

    private boolean soundBalanceOn;
    private int soundBalanceValue; // -100 (Left) to 100 (Right), 0 is center

    private boolean maxVolumeLimitOn;

    public enum SoundSettingMode { NATURAL, INCREASED_TREBLE, INCREASED_BASS }
    public enum VoiceSettingMode { NATURAL, POWERFUL, BRIGHT }

    private boolean soundLevelOptimizerOn;
    private SoundSettingMode currentSoundSetting = SoundSettingMode.NATURAL;
    private VoiceSettingMode currentVoiceSetting = VoiceSettingMode.NATURAL;


    // Battery levels (0-100)
    private int leftBattery;
    private int rightBattery;
    private int caseBattery;
    private int headphoneBattery;

    public Headphone(String name, ProductType productType, int imageResId) {
        this.name = name;
        this.productType = productType;
        this.imageResId = imageResId;
        this.ancLevel = 0;
        this.ambientAwareLevel = 0;
        this.currentMode = AmbientSoundMode.ANC;
        this.ambientSoundControlOn = true;
        this.currentEqProfile = EqualizerProfile.getFlat();
        this.smartAudioVideoOn = true;
        this.currentSmartMode = SmartAudioVideoMode.AUDIO;
        this.spatialSoundOn = false;
        this.currentSpatialMode = SpatialSoundMode.MUSIC;
        this.powerSavingOn = false;
        this.findingBuds = false;
        this.soundBalanceOn = false;
        this.soundBalanceValue = 0;
        this.maxVolumeLimitOn = false;
        this.soundLevelOptimizerOn = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductType getProductType() {
        return productType;
    }

    public void setProductType(ProductType productType) {
        this.productType = productType;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public int getAncLevel() {
        return ancLevel;
    }

    public void setAncLevel(int ancLevel) {
        if (ancLevel >= 0 && ancLevel <= 7) {
            this.ancLevel = ancLevel;
        }
    }

    public int getAmbientAwareLevel() {
        return ambientAwareLevel;
    }

    public void setAmbientAwareLevel(int ambientAwareLevel) {
        if (ambientAwareLevel >= 0 && ambientAwareLevel <= 7) {
            this.ambientAwareLevel = ambientAwareLevel;
        }
    }

    public AmbientSoundMode getCurrentMode() {
        return currentMode;
    }

    public void setCurrentMode(AmbientSoundMode currentMode) {
        this.currentMode = currentMode;
    }

    public boolean isAmbientSoundControlOn() {
        return ambientSoundControlOn;
    }

    public void setAmbientSoundControlOn(boolean ambientSoundControlOn) {
        this.ambientSoundControlOn = ambientSoundControlOn;
    }

    public int getLeftBattery() {
        return leftBattery;
    }

    public void setLeftBattery(int leftBattery) {
        this.leftBattery = leftBattery;
    }

    public int getRightBattery() {
        return rightBattery;
    }

    public void setRightBattery(int rightBattery) {
        this.rightBattery = rightBattery;
    }

    public int getCaseBattery() {
        return caseBattery;
    }

    public void setCaseBattery(int caseBattery) {
        this.caseBattery = caseBattery;
    }

    public int getHeadphoneBattery() {
        return headphoneBattery;
    }

    public void setHeadphoneBattery(int headphoneBattery) {
        this.headphoneBattery = headphoneBattery;
    }

    public EqualizerProfile getCurrentEqProfile() {
        return currentEqProfile;
    }

    public void setCurrentEqProfile(EqualizerProfile currentEqProfile) {
        this.currentEqProfile = currentEqProfile;
    }

    public boolean isSmartAudioVideoOn() {
        return smartAudioVideoOn;
    }

    public void setSmartAudioVideoOn(boolean smartAudioVideoOn) {
        this.smartAudioVideoOn = smartAudioVideoOn;
    }

    public SmartAudioVideoMode getCurrentSmartMode() {
        return currentSmartMode;
    }

    public void setCurrentSmartMode(SmartAudioVideoMode currentSmartMode) {
        this.currentSmartMode = currentSmartMode;
    }

    public boolean isSpatialSoundOn() {
        return spatialSoundOn;
    }

    public void setSpatialSoundOn(boolean spatialSoundOn) {
        this.spatialSoundOn = spatialSoundOn;
    }

    public SpatialSoundMode getCurrentSpatialMode() {
        return currentSpatialMode;
    }

    public void setCurrentSpatialMode(SpatialSoundMode currentSpatialMode) {
        this.currentSpatialMode = currentSpatialMode;
    }

    public boolean isPowerSavingOn() {
        return powerSavingOn;
    }

    public void setPowerSavingOn(boolean powerSavingOn) {
        this.powerSavingOn = powerSavingOn;
    }

    public boolean isFindingBuds() {
        return findingBuds;
    }

    public void setFindingBuds(boolean findingBuds) {
        this.findingBuds = findingBuds;
    }

    public boolean isSoundBalanceOn() {
        return soundBalanceOn;
    }

    public void setSoundBalanceOn(boolean soundBalanceOn) {
        this.soundBalanceOn = soundBalanceOn;
    }

    public int getSoundBalanceValue() {
        return soundBalanceValue;
    }

    public void setSoundBalanceValue(int soundBalanceValue) {
        this.soundBalanceValue = soundBalanceValue;
    }

    public boolean isMaxVolumeLimitOn() {
        return maxVolumeLimitOn;
    }

    public void setMaxVolumeLimitOn(boolean maxVolumeLimitOn) {
        this.maxVolumeLimitOn = maxVolumeLimitOn;
    }

    public boolean isSoundLevelOptimizerOn() { return soundLevelOptimizerOn; }
    public void setSoundLevelOptimizerOn(boolean on) { this.soundLevelOptimizerOn = on; }

    public SoundSettingMode getCurrentSoundSetting() { return currentSoundSetting; }
    public void setCurrentSoundSetting(SoundSettingMode mode) { this.currentSoundSetting = mode; }

    public VoiceSettingMode getCurrentVoiceSetting() { return currentVoiceSetting; }
    public void setCurrentVoiceSetting(VoiceSettingMode mode) { this.currentVoiceSetting = mode; }
}