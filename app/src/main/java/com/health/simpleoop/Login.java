package com.health.simpleoop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // As requested, we completely ignore checking the text input data.
                // We instantly redirect to the MainActivity dashboard using an Intent.
                Intent intent = new Intent(Login.this, MainActivity.class);
                startActivity(intent);

                // finish() destroys Login so pressing the back button
                // from the dashboard won't return the user to the login screen.
                finish();
            }
        });
    }
}