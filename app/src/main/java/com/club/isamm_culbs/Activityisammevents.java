package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activityisammevents extends AppCompatActivity {
    Button contact;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activityisammevents);
        ImageView imgevent =findViewById(R.id.imageView4);
        TextView titreevent =findViewById(R.id.textView18);
        TextView paraevent =findViewById(R.id.textView19);
        contact = (Button) findViewById(R.id.button19);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activityisammevents.this, Activitycontactevent.class);
                startActivity(in);
            }});
    }}
