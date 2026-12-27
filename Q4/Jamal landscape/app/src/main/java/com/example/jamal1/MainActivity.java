package com.example.jamal1;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_SCROLL_STATE = "rv_scroll_state";

    private RecyclerView rvAffirmations;
    private LinearLayoutManager layoutManager;
    private Parcelable savedScrollState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            savedScrollState = savedInstanceState.getParcelable(KEY_SCROLL_STATE);
        }

        rvAffirmations = findViewById(R.id.rvAffirmations);
        layoutManager = new LinearLayoutManager(this);
        rvAffirmations.setLayoutManager(layoutManager);

        List<com.example.jamal1.Artwork> affirmations = Arrays.asList(
                new com.example.jamal1.Artwork(R.drawable.img1, getString(R.string.affirmation_1_title), getString(R.string.affirmation_1_desc)),
                new com.example.jamal1.Artwork(R.drawable.img2, getString(R.string.affirmation_2_title), getString(R.string.affirmation_2_desc)),
                new com.example.jamal1.Artwork(R.drawable.img3, getString(R.string.affirmation_3_title), getString(R.string.affirmation_3_desc))
        );

        com.example.jamal1.ArtworkDetailsActivity adapter = new com.example.jamal1.ArtworkDetailsActivity(affirmations);
        rvAffirmations.setAdapter(adapter);

        if (savedScrollState != null) {
            layoutManager.onRestoreInstanceState(savedScrollState);
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (layoutManager != null) {
            outState.putParcelable(KEY_SCROLL_STATE, layoutManager.onSaveInstanceState());
        }
    }
}