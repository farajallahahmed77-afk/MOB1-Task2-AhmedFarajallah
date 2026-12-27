package com.example.courses;

import java.util.ArrayList;
import java.util.List;

public class DataSource {
    public static List<Topic> loadTopics() {
        List<Topic> list = new ArrayList<>();
        list.add(new Topic(R.string.architecture, 58, R.drawable.architecture));
        list.add(new Topic(R.string.automotive, 30, R.drawable.automotive));
        list.add(new Topic(R.string.biology, 90, R.drawable.biology));
        list.add(new Topic(R.string.crafts, 121, R.drawable.crafts));
        list.add(new Topic(R.string.business, 78, R.drawable.business));
        list.add(new Topic(R.string.culinary, 118, R.drawable.culinary));
        list.add(new Topic(R.string.design, 423, R.drawable.design));
        list.add(new Topic(R.string.ecology, 28, R.drawable.ecology));
        list.add(new Topic(R.string.engineering, 67, R.drawable.engineering));
        list.add(new Topic(R.string.fashion, 92, R.drawable.fashion));
        list.add(new Topic(R.string.finance, 100, R.drawable.finance));
        list.add(new Topic(R.string.film, 165, R.drawable.film));
        list.add(new Topic(R.string.gaming, 37, R.drawable.gaming));
        list.add(new Topic(R.string.geology, 290, R.drawable.geology));
        list.add(new Topic(R.string.drawing, 326, R.drawable.drawing));
        list.add(new Topic(R.string.history, 189, R.drawable.history));
        list.add(new Topic(R.string.journalism, 96, R.drawable.journalism));
        list.add(new Topic(R.string.law, 58, R.drawable.law));
        list.add(new Topic(R.string.lifestyle, 305, R.drawable.lifestyle));
        list.add(new Topic(R.string.music, 212, R.drawable.music));
        list.add(new Topic(R.string.painting, 334, R.drawable.painting));
        list.add(new Topic(R.string.photography, 140, R.drawable.photography));
        list.add(new Topic(R.string.physics, 56, R.drawable.physics));
        list.add(new Topic(R.string.technology, 118, R.drawable.technology));
        return list;
    }
}
