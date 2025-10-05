package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activitylog extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitylog);
        TextView titrelog =findViewById(R.id.textView34);
        TextView paralog =findViewById(R.id.textView35);
        ImageView imagelog =findViewById(R.id.imageView21);
        Button contact_us =findViewById(R.id.button3);
        contact_us.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activitylog.this, Activitycontactlog.class);
                startActivity(in);
            }});
    }
}