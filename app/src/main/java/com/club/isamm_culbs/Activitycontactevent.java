package com.club.isamm_culbs;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activitycontactevent extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontactevent);
        ImageView imgfb=findViewById(R.id.imageView12);
        ImageView imgemail=findViewById(R.id.imageView15);
        ImageView imgeform=findViewById(R.id.imageView16);
        TextView fb=findViewById(R.id.textView22);
        TextView email=findViewById(R.id.textView25);
        TextView form=findViewById(R.id.textView27);
    }
}
