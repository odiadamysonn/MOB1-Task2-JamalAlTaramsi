package com.example.jamal1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_SCROLL_STATE = "jamal1_scroll_state";
    private static final String PREFS_NAME = "jamal1_course_images";

    private GridLayoutManager layoutManager;
    private Parcelable savedScrollState;
    private CourseAdapter adapter;
    private List<Course> courses;
    private int pendingEditPosition = -1;

    private final ActivityResultLauncher<String[]> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null && pendingEditPosition >= 0 && pendingEditPosition < courses.size()) {
                    try {
                        getContentResolver().takePersistableUriPermission(
                                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                        );
                    } catch (SecurityException ignored) {
                    }

                    Course target = courses.get(pendingEditPosition);
                    target.setCustomImageUri(uri);

                    SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
                    prefs.edit().putString("img_" + pendingEditPosition, uri.toString()).apply();

                    adapter.notifyItemChanged(pendingEditPosition);
                }
                pendingEditPosition = -1;
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            savedScrollState = savedInstanceState.getParcelable(KEY_SCROLL_STATE);
        }

        int spanCount = getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE
                ? 3 : 2;

        RecyclerView rvCourses = findViewById(R.id.rvCourses);
        layoutManager = new GridLayoutManager(this, spanCount);
        rvCourses.setLayoutManager(layoutManager);

        courses = Arrays.asList(
                new Course(R.drawable.img1, getString(R.string.course_1_title), getString(R.string.course_1_credits)),
                new Course(R.drawable.img2, getString(R.string.course_2_title), getString(R.string.course_2_credits)),
                new Course(R.drawable.img3, getString(R.string.course_3_title), getString(R.string.course_3_credits)),
                new Course(R.drawable.img4, getString(R.string.course_4_title), getString(R.string.course_4_credits)),
                new Course(R.drawable.img5, getString(R.string.course_5_title), getString(R.string.course_5_credits)),
                new Course(R.drawable.img6, getString(R.string.course_6_title), getString(R.string.course_6_credits)),
                new Course(R.drawable.img7, getString(R.string.course_7_title), getString(R.string.course_7_credits))
        );

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        for (int i = 0; i < courses.size(); i++) {
            String savedUri = prefs.getString("img_" + i, null);
            if (savedUri != null) {
                courses.get(i).setCustomImageUri(Uri.parse(savedUri));
            }
        }

        adapter = new CourseAdapter(courses, (position, course) -> {
            pendingEditPosition = position;
            pickImageLauncher.launch(new String[]{"image/*"});
        });
        rvCourses.setAdapter(adapter);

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