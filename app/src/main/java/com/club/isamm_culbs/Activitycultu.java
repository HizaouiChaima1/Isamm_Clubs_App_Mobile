package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class Activitycultu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycultu);
        TextView titrecultu =findViewById(R.id.textView9);
        TextView paracultu =findViewById(R.id.textView10);
        ImageView imgcultu =findViewById(R.id.imageView2);
        Button contact=(Button) findViewById(R.id.button16);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activitycultu.this, ActivityCONTACTcultu.class);
                startActivity(in);
            }});
    }
}