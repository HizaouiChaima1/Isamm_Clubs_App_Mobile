package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class Activitycontactlog extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontactlog);
        ImageView imgfb =findViewById(R.id.imageView28);
        ImageView imgemail =findViewById(R.id.imageView29);
        ImageView imgform =findViewById(R.id.imageView30);
        TextView fb =findViewById(R.id.textView30);
        TextView EMAIL =findViewById(R.id.textView33);
        TextView FORMS =findViewById(R.id.textView45);
    }
}