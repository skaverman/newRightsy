package com.example.Rightsy;


import android.content.Intent;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    EditText edUsername, edPassword, edEmail, edConfirm;
    Button btn;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edUsername = findViewById(R.id.editTextAppFull);
        edPassword = findViewById(R.id.editTextAppContactNumber);
        edEmail = findViewById(R.id.editTextAppAddress);
        edConfirm = findViewById(R.id.editTextAppFees);
        btn = findViewById(R.id.buttonCheckout);
        tv = findViewById(R.id.textViewExistingUser);

        btn.setOnClickListener(v -> {
            String username = edUsername.getText().toString().trim();
            String password = edPassword.getText().toString().trim();
            String email = edEmail.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty() || email.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            }else if(!isValid(password)){
                Toast.makeText(this, "Password must contain:\n- At least 8 characters\n- A letter\n- A digit\n- A special character", Toast.LENGTH_LONG).show();

            }
            else {
                registerUser(username, password, email);
            }
        });

        tv.setOnClickListener(v -> startActivity(new Intent(RegisterActivity.this, LoginActivity.class)));
    }

    public void registerUser(String username, String password, String email) {
        String url = "http://10.255.243.68/rightsyphp/register.php";

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    Log.d("RegisterResponse", "Response: " + response);

                    if (response.trim().equals("success")) {
                        Toast.makeText(getApplicationContext(), "Registration Successful! Please Login.", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                    } else {
                        Toast.makeText(this, "Registration Failed: " + response, Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Toast.makeText(this, "Error: " + error.toString(), Toast.LENGTH_LONG).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("username", username);
                params.put("password", password);
                params.put("email", email);
                return params;
            }
        };

        queue.add(request);
    }

    public static boolean isValid(String passwordhere) {
        int f1 = 0, f2 = 0, f3 = 0;
        if (passwordhere.length() < 8)
            return false;
        for (int i = 0; i < passwordhere.length(); i++) {
            char c = passwordhere.charAt(i);
            if (Character.isLetter(c))
                f1 = 1;
            else if (Character.isDigit(c))
                f2 = 1;
            else if ((c >= 33 && c <= 46) || c == 64) // special characters ! " # $ % & ' ( ) * + , - . /
                f3 = 1;
        }
        return f1 == 1 && f2 == 1 && f3 == 1;
    }
}



