package com.example.courseslist;

// بيانات كل مساق
public class Course {
    private final int nameResId;
    private final int availableCount;
    private final int imageResId;

    public Course(int nameResId, int availableCount, int imageResId) {
        this.nameResId = nameResId;
        this.availableCount = availableCount;
        this.imageResId = imageResId;
    }

    public int getNameResId() {
        return nameResId;
    }

    public int getAvailableCount() {
        return availableCount;
    }

    public int getImageResId() {
        return imageResId;
    }
}
