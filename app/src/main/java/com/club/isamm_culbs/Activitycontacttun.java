package com.club.isamm_culbs;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activitycontacttun extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitycontacttun);
        ImageView imgfb=findViewById(R.id.imageView10);
        ImageView imgemail=findViewById(R.id.imageView11);
        ImageView imgform=findViewById(R.id.imageView13);
        TextView fb=findViewById(R.id.textView4);
        TextView email=findViewById(R.id.textView17);
        TextView FORM=findViewById(R.id.textView21);
    }
}
