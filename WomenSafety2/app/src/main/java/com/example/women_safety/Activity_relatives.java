package com.example.women_safety;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity_relatives extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_relatives);
        LinearLayout add_relatives = findViewById(R.id.Layout_add);
        CardView viewRelatives = findViewById(R.id.card_view_relatives);
        add_relatives.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Activity_relatives.this, Activity_add_relatives.class);
                startActivity(intent);
            }
        });

        viewRelatives.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Activity_relatives.this, Activity_display_relatives.class);
                startActivity(intent);
            }
        });

        //back button
        ImageButton back = findViewById(R.id.back_button);
        back.setOnClickListener(v -> finish());
    }
}