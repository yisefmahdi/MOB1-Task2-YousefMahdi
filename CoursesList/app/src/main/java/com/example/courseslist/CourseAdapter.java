package com.example.courseslist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private final Context mContext;
    private final List<Course> mCourses;

    public CourseAdapter(Context context, List<Course> courses) {
        this.mContext = context;
        this.mCourses = courses;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    // بنعبي اسم المساق والعدد والصورة
    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = mCourses.get(position);
        String name = mContext.getString(course.getNameResId());
        holder.mTextCourseName.setText(name);
        holder.mTextCourseCount.setText(String.valueOf(course.getAvailableCount()));
        holder.mImageCourse.setImageResource(course.getImageResId());
        holder.mImageCourse.setContentDescription(name);
    }

    @Override
    public int getItemCount() {
        return mCourses.size();
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        final ImageView mImageCourse;
        final TextView mTextCourseName;
        final TextView mTextCourseCount;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            mImageCourse = itemView.findViewById(R.id.image_course);
            mTextCourseName = itemView.findViewById(R.id.text_course_name);
            mTextCourseCount = itemView.findViewById(R.id.text_course_count);
        }
    }
}
