package com.club.isamm_culbs;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activitycontactmicro extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontactmicro);
        ImageView imgfb=findViewById(R.id.imageView6);
        ImageView imgemail=findViewById(R.id.imageView7);
        ImageView imgsite=findViewById(R.id.imageView8);
        ImageView imgform=findViewById(R.id.imageView9);
        TextView fb=findViewById(R.id.textView7);
        TextView EMAIL=findViewById(R.id.textView15);
        TextView SITE=findViewById(R.id.textView5);
        TextView fORM=findViewById(R.id.textView16);
    }
}
