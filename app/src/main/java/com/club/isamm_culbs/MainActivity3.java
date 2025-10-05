package com.club.isamm_culbs;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.provider.BaseColumns;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


final class MyDatabaseContract {
    public static class UserEntry implements BaseColumns {
        public static final String TABLE_NAME = "users";
        public static final String COLUMN_NAME = "name";
        public static final String COLUMN_EMAIL = "email";
        public static final String COLUMN_PASSWORD = "password";
        public static final String COLUMN_SEX = "sex";
    }
}
public class MainActivity3 extends AppCompatActivity {
    private static final String TAG = "MainActivity3";
    private EditText nameEditText, emailEditText, passwordEditText, confirmPasswordEditText;
    private RadioButton maleRadioButton, femaleRadioButton;
    private SQLiteDatabase db = null;

    public EditText getEmailEditText() {
        return emailEditText;
    }

    public void setEmailEditText(EditText emailEditText) {
        this.emailEditText = emailEditText;
    }

    public EditText getPasswordEditText() {
        return passwordEditText;
    }

    public void setPasswordEditText(EditText passwordEditText) {
        this.passwordEditText = passwordEditText;
    }

    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main30);

        // Get reference to database
        db = getWritableDatabase();

        nameEditText = findViewById(R.id.editTextTextPersonName);
        emailEditText = findViewById(R.id.editTextTextEmailAddress2);
        passwordEditText = findViewById(R.id.editTextTextPassword3);
        confirmPasswordEditText = findViewById(R.id.editTextTextPassword2);

        Button submitButton = findViewById(R.id.button2);
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validate form fields
                if (validateFormFields()) {
                    // Display user data in a Toast message
                    String message = "Name: " + nameEditText.getText().toString().trim() +
                            "\nEmail: " + emailEditText.getText().toString().trim() +
                            "\nPassword: " + passwordEditText.getText().toString().trim();
                    Toast.makeText(MainActivity3.this, message, Toast.LENGTH_LONG).show();

                    // Insert user data into database
                    String name = nameEditText.getText().toString().trim();
                    String email = emailEditText.getText().toString().trim();
                    String password = passwordEditText.getText().toString().trim();
                    insertUserData(name, email, password);

                    // Start next activity
                    Intent intent = new Intent(MainActivity3.this, Main_Activity4.class);
                    startActivity(intent);
                }
            }
        });
    }

    private boolean validateFormFields() {
        String name = nameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String confirmPassword = confirmPasswordEditText.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(MainActivity3.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return false;
        } else if (!password.equals(confirmPassword)) {
            Toast.makeText(MainActivity3.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void insertUserData(String name, String email, String password) {
        ContentValues values = new ContentValues();
        values.put(MyDatabaseContract.UserEntry.COLUMN_NAME, name);
        values.put(MyDatabaseContract.UserEntry.COLUMN_EMAIL, email);
        values.put(MyDatabaseContract.UserEntry.COLUMN_PASSWORD, password);
        db.beginTransaction();
        try {
            db.insert(MyDatabaseContract.UserEntry.TABLE_NAME, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e(MainActivity3.class.getSimpleName(), "Error inserting user data", e);
        } finally {
            db.endTransaction();
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null && db.isOpen()) {
            db.close();
        }
    }

    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase db = null;

        try {
            db = openOrCreateDatabase("my_db", MODE_PRIVATE, null);
            db.execSQL("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT, password TEXT, sex TEXT)");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return db;
    }}
