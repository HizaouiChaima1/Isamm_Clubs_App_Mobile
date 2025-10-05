package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class ActivityCONTACTcultu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactcultu);
        ImageView imgfb =findViewById(R.id.imageView44);
        ImageView imgemail =findViewById(R.id.imageView45);
        ImageView imgform =findViewById(R.id.imageView46);
        TextView fb =findViewById(R.id.textView60);
        TextView EMAIL =findViewById(R.id.textView61);
        TextView FORMS =findViewById(R.id.textView62);
    }
}