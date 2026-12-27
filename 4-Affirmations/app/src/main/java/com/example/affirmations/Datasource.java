package com.example.affirmations;

import java.util.ArrayList;
import java.util.List;

public class Datasource {
    public static List<Affirmation> loadAffirmations() {
        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation(R.string.affirmation1, R.drawable.image1));
        list.add(new Affirmation(R.string.affirmation2, R.drawable.image2));
        list.add(new Affirmation(R.string.affirmation3, R.drawable.image3));
        list.add(new Affirmation(R.string.affirmation4, R.drawable.image4));
        list.add(new Affirmation(R.string.affirmation5, R.drawable.image5));
        list.add(new Affirmation(R.string.affirmation6, R.drawable.image6));
        list.add(new Affirmation(R.string.affirmation7, R.drawable.image7));
        list.add(new Affirmation(R.string.affirmation8, R.drawable.image8));
        list.add(new Affirmation(R.string.affirmation9, R.drawable.image9));
        list.add(new Affirmation(R.string.affirmation10, R.drawable.image10));
        return list;
    }
}
