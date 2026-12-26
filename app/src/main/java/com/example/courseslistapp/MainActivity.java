package com.example.courseslistapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.coursesRecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Course> courses = new ArrayList<>();
        courses.add(new Course(R.drawable.architecture, "Architecture", 58));
        courses.add(new Course(R.drawable.automotive, "Automotive", 30));
        courses.add(new Course(R.drawable.biology, "Biology", 90));
        courses.add(new Course(R.drawable.crafts, "Crafts", 121));
        courses.add(new Course(R.drawable.business, "Business", 78));
        courses.add(new Course(R.drawable.culinary, "Culinary", 118));
        courses.add(new Course(R.drawable.design, "Design", 423));
        courses.add(new Course(R.drawable.ecology, "Ecology", 28));
        courses.add(new Course(R.drawable.engineering, "Engineering", 67));
        courses.add(new Course(R.drawable.fashion, "Fashion", 92));
        courses.add(new Course(R.drawable.finance, "Finance", 100));
        courses.add(new Course(R.drawable.film, "Film", 165));
        courses.add(new Course(R.drawable.gaming, "Gaming", 37));
        courses.add(new Course(R.drawable.geology, "Geology", 290));

        recyclerView.setAdapter(new CourseAdapter(courses));
    }
}