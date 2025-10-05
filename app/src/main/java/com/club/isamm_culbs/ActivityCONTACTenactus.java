package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class ActivityCONTACTenactus extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactenactus);
        ImageView imgfb =findViewById(R.id.imageView31);
        ImageView imgemail =findViewById(R.id.imageView32);
        ImageView imgform =findViewById(R.id.imageView33);
        TextView fb =findViewById(R.id.textView46);
        TextView EMAIL =findViewById(R.id.textView47);
        TextView FORMS =findViewById(R.id.textView48);
    }
}