package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class Activitycontactrobot extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontactrobot);
        ImageView imgfb =findViewById(R.id.imageView34);
        ImageView imgemail =findViewById(R.id.imageView35);
        ImageView imgform =findViewById(R.id.imageView36);
        TextView fb =findViewById(R.id.textView49);
        TextView EMAIL =findViewById(R.id.textView50);
        TextView FORMS =findViewById(R.id.textView51);
    }
}