package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activityenactus extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activityenactus);
        TextView titreen =findViewById(R.id.textView36);
        TextView paraen =findViewById(R.id.textView37);
        ImageView imageen =findViewById(R.id.imageView22);
        Button contact =findViewById(R.id.button13);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activityenactus.this, ActivityCONTACTenactus.class);
                startActivity(in);
            }});
    }
}
