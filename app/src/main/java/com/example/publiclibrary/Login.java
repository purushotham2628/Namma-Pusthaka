package com.example.publiclibrary;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Declare EditTexts and Button
        EditText email = findViewById(R.id.txtloginemail);
        EditText password = findViewById(R.id.txtloginpassword);
        Button Login = findViewById(R.id.btnlogin);

        Login.setOnClickListener(v -> {

            // Get user input
            String Email = email.getText().toString().trim();
            String Password = password.getText().toString().trim();

            // Check fields are not empty
            if(!Email.isEmpty() && !Password.isEmpty()){

                try (DbHelper dbHelper = new DbHelper(Login.this)) {

                    // Check login
                    if(dbHelper.loginUser(Email, Password)){

                        Toast.makeText(Login.this,
                                "Login successful !",
                                Toast.LENGTH_SHORT).show();

                        // Send data to Home Activity
                        Intent intent = new Intent(Login.this, Home.class);

                        // Passing username/email
                        intent.putExtra("username", Email);

                        startActivity(intent);
                        finish();

                    } else {

                        Toast.makeText(Login.this,
                                "Invalid email or password",
                                Toast.LENGTH_SHORT).show();
                    }

                } catch (Exception e) {

                    Log.e("LoginActivity",
                            "DB Error occurred",
                            e);
                }
            }
        });

        // Register button
        TextView Register = findViewById(R.id.btnswapregister);

        Register.setOnClickListener(v -> {

            Intent intent = new Intent(Login.this, Register.class);
            startActivity(intent);

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });
    }
}