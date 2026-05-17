package com.example.publiclibrary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // Username Text
        TextView userNameText = findViewById(R.id.txtname);

        String username = getIntent().getStringExtra("username");

        if(username != null){
            userNameText.setText(username);
        }

        // Main Buttons
        Button btnBook = findViewById(R.id.btnbook);
        Button btnMember = findViewById(R.id.btnmember);
        Button btnLend = findViewById(R.id.btnlendbook);
        Button btnReturn = findViewById(R.id.btnreturn);

        // Bottom Navbar Buttons
        Button btnHome = findViewById(R.id.btnhome);
        Button btnSearch = findViewById(R.id.btnsearch);
        Button btnNotification = findViewById(R.id.btnnotification);
        Button btnStore = findViewById(R.id.btnstore);

        // BOOK Button
        btnBook.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, Book.class);
            startActivity(intent);
        });

        // MEMBER Button
        btnMember.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, Member.class);
            startActivity(intent);
        });

        // LEND Button
        btnLend.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, ReservationActivity.class);
            startActivity(intent);
        });

        // RETURN Button
        btnReturn.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, ViewReservedBook.class);
            startActivity(intent);
        });

        // HOME Button
        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, Home.class);
            startActivity(intent);
        });

        // SEARCH Button
        btnSearch.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, ViewBook.class);
            startActivity(intent);
        });

        // NOTIFICATION Button
        btnNotification.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, ViewReservedBook.class);
            startActivity(intent);
        });

        // STORE Button
        btnStore.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, Book.class);
            startActivity(intent);
        });
    }
}