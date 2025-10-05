package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class Activitycontactorenda extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontactorenda);
        ImageView imgfb=findViewById(R.id.imageView18);
        ImageView imgemail=findViewById(R.id.imageView17);
        ImageView imgeSITE=findViewById(R.id.imageView19);
        ImageView imgform=findViewById(R.id.imageView20);
        TextView fb=findViewById(R.id.textView20);
        TextView email=findViewById(R.id.textView23);
        TextView SITE=findViewById(R.id.textView28);
        TextView FORM=findViewById(R.id.textView29);
    }
}