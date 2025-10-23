package com.eduvos.nutec;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        Button loginBtn = findViewById(R.id.login_button);

        String userString=username.getText().toString();

        loginBtn.setOnClickListener(v -> {
            // Dummy check for now
            if (username.getText().toString().equals("admin") && password.getText().toString().equals("1234")) {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                username.setError("Invalid credentials");
            }
        });

    }

    private void handleSuccessfulLogin(String userName) {
        // 1. Get SharedPreferences instance
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // 2. Save the login status and the user's name
        editor.putBoolean("loggedIn", true);
        editor.putString("userName", userName); // <-- Save the user's name here
        editor.apply(); // Use apply() to save asynchronously

        // 3. Navigate to MainActivity
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish(); // Close LoginActivity so the user can't go back to it
    }

    // Example of how you might call this
    private void onLoginButtonClick() {
        // ... (validate user credentials) ...

        // Assuming validation is successful and you have the user's name
        String loggedInUserName = "Sardi"; // Example name
        handleSuccessfulLogin(loggedInUserName);
    }

}
