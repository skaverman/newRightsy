package com.example.Rightsy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class LoginActivity extends AppCompatActivity {

    EditText edUsername, edPassword;
    Button btn;
    TextView tv, gov;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.orangeStatusBar));
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login2);

        edUsername = findViewById(R.id.editTextLoginUsername);
        edPassword = findViewById(R.id.editTextLoginPassword);
        btn = findViewById(R.id.buttonLogin);
        tv = findViewById(R.id.textViewNewUser);
        gov = findViewById(R.id.govLogin);
       // RequestQueue requestQueue = Volley.newRequestQueue(this);

        gov.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, GovActivity.class)));

        btn.setOnClickListener(v -> {
            String username = edUsername.getText().toString().trim();
            String password = edPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill the field", Toast.LENGTH_SHORT).show();//Returns the application-level Context of your app.
            } else {
                loginUser(username, password);
            }
        });

        tv.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    public void loginUser(String username, String password) {
        String url = "http://10.255.243.68/rightsyphp/login.php";

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());//HTTP it is a transfer protocol that is used by the web to exchange information

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    Log.d("LoginResponse", "Response: " + response);//print the result in logcat(usefull for debuging)
                    //api is set of rule and defination that allow to differnt software program to commnunicate to each other
                    if (response.trim().equals("success")) {
                        Toast.makeText(getApplicationContext(), "Login Success", Toast.LENGTH_SHORT).show();

                        SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);//interface
                        SharedPreferences.Editor editor = sharedPreferences.edit();//.editor is an inner interface
                        editor.putString("username", username);
                        editor.putString("password", password);
                        editor.apply();


                        startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                        finish();
                    } else {
                        Toast.makeText(this, "Invalid Username and Password", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Toast.makeText(this, "Error: " + error.toString(), Toast.LENGTH_LONG).show();
                }
        ) {
            @Override
            //This sends the username and password to the server (PHP file).
            //this override the function from parent class (stringRequest);
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("username", username);
                params.put("password", password);
                return params;
            }
        };


//        Adding the request to the queue
//
//        queue.add(request);
//
//
//        This executes the request.
        queue.add(request);
    }




}
