package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activityboubli extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activityboubli);
        TextView titreboubli =findViewById(R.id.textView40);
        TextView paraboubli =findViewById(R.id.textView41);
        ImageView imageboubli =findViewById(R.id.imageView24);
        Button contact =findViewById(R.id.buttonid);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activityboubli.this, ActivityCONTACTboubli.class);
                startActivity(in);
            }});
    }
}
