package com.example.affirmations;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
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

        RecyclerView recyclerView = findViewById(R.id.recycler_affirmations);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        // ربط العبارات بالادابتر
        List<Affirmation> affirmations = loadAffirmations();
        AffirmationAdapter adapter = new AffirmationAdapter(this, affirmations);
        recyclerView.setAdapter(adapter);
    }

    private List<Affirmation> loadAffirmations() {
        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation(R.string.affirmation_1, R.drawable.affirmation_1));
        list.add(new Affirmation(R.string.affirmation_2, R.drawable.affirmation_2));
        list.add(new Affirmation(R.string.affirmation_3, R.drawable.affirmation_3));
        list.add(new Affirmation(R.string.affirmation_4, R.drawable.affirmation_4));
        list.add(new Affirmation(R.string.affirmation_5, R.drawable.affirmation_5));
        list.add(new Affirmation(R.string.affirmation_6, R.drawable.affirmation_6));
        list.add(new Affirmation(R.string.affirmation_7, R.drawable.affirmation_7));
        list.add(new Affirmation(R.string.affirmation_8, R.drawable.affirmation_8));
        list.add(new Affirmation(R.string.affirmation_9, R.drawable.affirmation_9));
        list.add(new Affirmation(R.string.affirmation_10, R.drawable.affirmation_10));
        return list;
    }
}
