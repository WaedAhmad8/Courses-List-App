package com.example.courseslistapp;

public class Course {
    private final int imageResId;
    private final String title;
    private final int lessonsCount;

    public Course(int imageResId, String title, int lessonsCount) {
        this.imageResId = imageResId;
        this.title = title;
        this.lessonsCount = lessonsCount;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getTitle() {
        return title;
    }

    public int getLessonsCount() {
        return lessonsCount;
    }
}