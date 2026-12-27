package com.example.courses;

public class Topic {
    private final int nameResourceId;
    private final int courseCount;
    private final int imageResourceId;

    public Topic(int nameResourceId, int courseCount, int imageResourceId) {
        this.nameResourceId = nameResourceId;
        this.courseCount = courseCount;
        this.imageResourceId = imageResourceId;
    }

    public int getNameResourceId() {
        return nameResourceId;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}
