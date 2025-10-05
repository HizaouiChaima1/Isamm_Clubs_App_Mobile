package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class Activityorenda extends AppCompatActivity {
    Button contact;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activityorenda);
        TextView titreor =findViewById(R.id.textView11);
        TextView paraor =findViewById(R.id.textView13);
        ImageView imgor =findViewById(R.id.imageView5);
        contact =(Button) findViewById(R.id.button21);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activityorenda.this, Activitycontactorenda.class);
                startActivity(in);
            }});
    }
}