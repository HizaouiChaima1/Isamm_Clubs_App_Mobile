package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class Activitycontactradio extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontactradio);
        ImageView imgfb =findViewById(R.id.imageView40);
        ImageView imgemail =findViewById(R.id.imageView42);
        ImageView imgform =findViewById(R.id.imageView43);
        TextView fb =findViewById(R.id.textView56);
        TextView EMAIL =findViewById(R.id.textView57);
        TextView FORMS =findViewById(R.id.textView58);
    }
}