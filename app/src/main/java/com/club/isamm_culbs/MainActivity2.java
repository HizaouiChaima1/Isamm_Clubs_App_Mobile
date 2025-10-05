package com.club.isamm_culbs;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {
    private static final String DATABASE_NAME = "userDB";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_EMAIL = "email";

    private TextView emailTextView;
    private TextView passwordTextView;
    private TextView errorTextView;
    private EditText passwordEditText;
    private EditText emailEditText;
    private Button authenticateButton;
    private Button navigateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        emailTextView = findViewById(R.id.textView);
        passwordTextView = findViewById(R.id.password);
        errorTextView = findViewById(R.id.password2);
        passwordEditText = findViewById(R.id.editTextTextPassword);
        emailEditText = findViewById(R.id.editTextTextEmailAddress);
        authenticateButton = findViewById(R.id.button3);
        navigateButton = findViewById(R.id.button);

        navigateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
                startActivity(intent);
            }
        });

        authenticateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailEditText.getText().toString();
                String password = passwordEditText.getText().toString();
                boolean isAuthenticated = authenticateUser(email, password);
                if (isAuthenticated) {
                    errorTextView.setText(R.string.auth_error_message);

                } else {
                    Intent intent = new Intent(MainActivity2.this, Main_Activity4.class);
                    startActivity(intent);

                }
            }
        });
    }



    private boolean authenticateUser(String email, String password) {
        try (SQLiteDatabase db = this.openOrCreateDatabase(DATABASE_NAME, MODE_PRIVATE, null);
             Cursor cursor = db.query("users", null, "email = ?", new String[] {email}, null, null, null)) {

            if (cursor.moveToFirst()) {
                int passwordColumnIndex = cursor.getColumnIndex(COLUMN_PASSWORD);
                if (passwordColumnIndex == -1) {
                    Log.e("activity2", "Error: password column not found in database.");
                    return false;
                }
                String passwordFromDb = cursor.getString(passwordColumnIndex);
                if (passwordFromDb.equals(password)) {
                    return true;
                }
            }
        } catch (SQLiteException e) {
            Log.e("activity2", "Error querying the database: " + e.getMessage());
        }
        return false;
    }
}

