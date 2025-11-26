package com.example.nipangeapplication;

import android.os.Bundle;
import android.widget.GridLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Hide action bar if present
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Initialize Quick Action buttons
        CardView nearMeCard = findViewById(R.id.nearMeCard);
        CardView thisWeekCard = findViewById(R.id.thisWeekCard);
        CardView trendingCard = findViewById(R.id.trendingCard);
        CardView allEventsCard = findViewById(R.id.allEventsCard);

        // Initialize Category cards
        CardView romanticCard = findViewById(R.id.romanticCard);
        CardView outdoorCard = findViewById(R.id.outdoorCard);
        CardView familyCard = findViewById(R.id.familyCard);
        CardView wellnessCard = findViewById(R.id.wellnessCard);

        // Set click listeners for Quick Actions
        nearMeCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "Near Me clicked", Toast.LENGTH_SHORT).show()
        );

        thisWeekCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "This Week clicked", Toast.LENGTH_SHORT).show()
        );

        trendingCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "Trending clicked", Toast.LENGTH_SHORT).show()
        );

        allEventsCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "All Events clicked", Toast.LENGTH_SHORT).show()
        );

        // Set click listeners for Categories
        romanticCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "Romantic, Eats & Dates clicked", Toast.LENGTH_SHORT).show()
        );

        outdoorCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "Outdoor Adventures clicked", Toast.LENGTH_SHORT).show()
        );

        familyCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "Family & Kids Outing clicked", Toast.LENGTH_SHORT).show()
        );

        wellnessCard.setOnClickListener(v ->
                Toast.makeText(HomeActivity.this, "Wellness clicked", Toast.LENGTH_SHORT).show()
        );
    }
}