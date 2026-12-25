package com.example.affirmations;

// بيانات العبارة والصورة
public class Affirmation {
    private final int stringResId;
    private final int imageResId;

    public Affirmation(int stringResId, int imageResId) {
        this.stringResId = stringResId;
        this.imageResId = imageResId;
    }

    public int getStringResId() {
        return stringResId;
    }

    public int getImageResId() {
        return imageResId;
    }
}
