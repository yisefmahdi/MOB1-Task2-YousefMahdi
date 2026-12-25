package com.example.courseslist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

// يوسف مهدي - 1320235804
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // شبكة عمودين
        RecyclerView recyclerView = findViewById(R.id.recycler_courses);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setHasFixedSize(true);

        List<Course> courses = loadCourses();
        CourseAdapter adapter = new CourseAdapter(this, courses);
        recyclerView.setAdapter(adapter);
    }

    private List<Course> loadCourses() {
        List<Course> list = new ArrayList<>();
        list.add(new Course(R.string.architecture, 58, R.drawable.course_architecture));
        list.add(new Course(R.string.automotive, 30, R.drawable.course_automotive));
        list.add(new Course(R.string.biology, 90, R.drawable.course_biology));
        list.add(new Course(R.string.crafts, 121, R.drawable.course_crafts));
        list.add(new Course(R.string.business, 78, R.drawable.course_business));
        list.add(new Course(R.string.culinary, 118, R.drawable.course_culinary));
        list.add(new Course(R.string.design, 423, R.drawable.course_design));
        list.add(new Course(R.string.ecology, 28, R.drawable.course_ecology));
        list.add(new Course(R.string.engineering, 67, R.drawable.course_engineering));
        list.add(new Course(R.string.fashion, 92, R.drawable.course_fashion));
        list.add(new Course(R.string.finance, 100, R.drawable.course_finance));
        list.add(new Course(R.string.film, 165, R.drawable.course_film));
        list.add(new Course(R.string.gaming, 37, R.drawable.course_gaming));
        list.add(new Course(R.string.geology, 290, R.drawable.course_geology));
        return list;
    }
}
