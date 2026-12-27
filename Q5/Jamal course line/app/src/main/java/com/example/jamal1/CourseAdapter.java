package com.example.jamal1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.io.InputStream;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    public interface OnCourseImageClickListener {
        void onChangeImageClick(int position, Course course);
    }

    private final List<Course> courses;
    private final OnCourseImageClickListener listener;

    public CourseAdapter(List<Course> courses, OnCourseImageClickListener listener) {
        this.courses = courses;
        this.listener = listener;
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvTitle;
        TextView tvCredits;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivCourseImage);
            tvTitle = itemView.findViewById(R.id.tvCourseTitle);
            tvCredits = itemView.findViewById(R.id.tvCourseCredits);
        }
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courses.get(position);
        holder.tvTitle.setText(course.getTitle());
        holder.tvCredits.setText(course.getCredits());

        if (course.getCustomImageUri() != null) {
            Bitmap bmp = decodeUriSampled(holder.itemView, course.getCustomImageUri(), 400, 400);
            if (bmp != null) {
                holder.ivImage.setImageBitmap(bmp);
            } else {
                holder.ivImage.setImageResource(course.getImageResId());
            }
        } else {
            Bitmap bmp = decodeResourceSampled(holder.itemView.getResources(), course.getImageResId(), 400, 400);
            if (bmp != null) {
                holder.ivImage.setImageBitmap(bmp);
            } else {
                holder.ivImage.setImageResource(course.getImageResId());
            }
        }

        holder.ivImage.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (listener != null && pos != RecyclerView.NO_POSITION) {
                listener.onChangeImageClick(pos, course);
            }
        });
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    private static Bitmap decodeResourceSampled(Resources res, int resId, int reqW, int reqH) {
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(res, resId, opts);
        opts.inSampleSize = calcSampleSize(opts, reqW, reqH);
        opts.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(res, resId, opts);
    }

    private static Bitmap decodeUriSampled(View view, Uri uri, int reqW, int reqH) {
        try {
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inJustDecodeBounds = true;
            try (InputStream is = view.getContext().getContentResolver().openInputStream(uri)) {
                if (is == null) return null;
                BitmapFactory.decodeStream(is, null, opts);
            }
            opts.inSampleSize = calcSampleSize(opts, reqW, reqH);
            opts.inJustDecodeBounds = false;
            try (InputStream is = view.getContext().getContentResolver().openInputStream(uri)) {
                if (is == null) return null;
                return BitmapFactory.decodeStream(is, null, opts);
            }
        } catch (Exception e) {
            return null;
        }
    }

    private static int calcSampleSize(BitmapFactory.Options opts, int reqW, int reqH) {
        int sample = 1;
        while ((opts.outHeight / sample) > reqH || (opts.outWidth / sample) > reqW) {
            sample *= 2;
        }
        return Math.max(1, sample);
    }
}