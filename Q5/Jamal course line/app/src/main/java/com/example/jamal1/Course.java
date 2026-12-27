package com.example.jamal1;

import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;

public class Course {
    @DrawableRes
    private final int imageResId;
    @Nullable
    private Uri customImageUri;
    private final String title;
    private final String credits;

    public Course(@DrawableRes int imageResId, String title, String credits) {
        this.imageResId = imageResId;
        this.title = title;
        this.credits = credits;
    }

    @DrawableRes
    public int getImageResId() {
        return imageResId;
    }

    @Nullable
    public Uri getCustomImageUri() {
        return customImageUri;
    }

    public void setCustomImageUri(@Nullable Uri customImageUri) {
        this.customImageUri = customImageUri;
    }

    public String getTitle() {
        return title;
    }

    public String getCredits() {
        return credits;
    }
}