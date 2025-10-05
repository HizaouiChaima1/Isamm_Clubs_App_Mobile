package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class Activitycontactjeunes extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontactjeunes);
        ImageView imgfb =findViewById(R.id.imageView14);
        ImageView imgemail =findViewById(R.id.imageView26);
        ImageView imgform =findViewById(R.id.imageView27);
        TextView fb =findViewById(R.id.textView24);
        TextView EMAIL =findViewById(R.id.textView31);
        TextView FORMS =findViewById(R.id.textView32);
    }
}