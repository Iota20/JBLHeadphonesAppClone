package com.it.jblheadphonesappclone;

import java.io.Serializable;
import java.util.Arrays;

public class EqualizerProfile implements Serializable {
    private String name;
    private float[] gains; // 10 bands: 32, 64, 125, 250, 500, 1k, 2k, 4k, 8k, 16k

    public EqualizerProfile(String name, float[] gains) {
        this.name = name;
        this.gains = gains;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float[] getGains() {
        return gains;
    }

    public void setGains(float[] gains) {
        this.gains = gains;
    }

    public static EqualizerProfile getJazz() {
        return new EqualizerProfile("Jazz", new float[]{4, 3, 1, 2, -2, -2, 0, 1, 3, 4});
    }

    public static EqualizerProfile getVocal() {
        return new EqualizerProfile("Vocal", new float[]{-2, -3, -3, 1, 4, 4, 3, 1, -1, -2});
    }

    public static EqualizerProfile getBass() {
        return new EqualizerProfile("Bass", new float[]{6, 5, 4, 2, 0, 0, 0, 0, 0, 0});
    }
    
    public static EqualizerProfile getFlat() {
        return new EqualizerProfile("Flat", new float[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    }
}