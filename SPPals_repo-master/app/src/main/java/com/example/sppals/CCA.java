package com.example.sppals;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.cardview.widget.CardView;

import com.example.sppals.Adapter.PostAdapter;
import com.example.sppals.Model.Post;

import java.util.ArrayList;
import java.util.List;

public class CCA extends AppCompatActivity {
    private PostAdapter postAdapter;
    private List<Post> postLists;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cca);
         postLists = new ArrayList<>();
        postAdapter = new PostAdapter(this, postLists);

        // Find the CardView
        CardView Astro = findViewById(R.id.astroCard); // Replace with your CardView id
        CardView Basketball = findViewById(R.id.basketballCard); // Replace with your CardView id
        CardView Acer = findViewById(R.id.acerCard); // Replace with your CardView id
        CardView EEE = findViewById(R.id.eeeCard); // Replace with your CardView id
        CardView MAE = findViewById(R.id.maeCard); // Replace with your CardView id
        CardView Photography = findViewById(R.id.photographyCard); // Replace with your CardView id


        // Add more CardViews as needed

        // Set the onClickListener for the CardView
        Astro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CCA.this, CCA_Astro.class);
                startActivity(intent);
            }
        });

        Basketball.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CCA.this, CCA_BasketBall.class);
                startActivity(intent);
            }
        });

        Acer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CCA.this, CCA_Acer.class);
                startActivity(intent);
            }
        });

        EEE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CCA.this, CCA_EEC.class);
                startActivity(intent);
            }
        });

        MAE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CCA.this, CCA_MAE_Profile_Fragment.class);
                startActivity(intent);
            }
        });
        Photography.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CCA.this, CCA_Photography.class);
                startActivity(intent);
            }
        });

        // Add more onClickListeners as needed
    }
}