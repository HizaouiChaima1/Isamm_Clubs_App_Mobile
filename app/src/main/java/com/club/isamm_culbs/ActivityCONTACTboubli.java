package com.club.isamm_culbs;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class ActivityCONTACTboubli extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactboubli);
        ImageView imgfb =findViewById(R.id.imageView37);
        ImageView imgmail =findViewById(R.id.imageView38);
        ImageView imgSITE =findViewById(R.id.imageView41);
        ImageView imgFORM =findViewById(R.id.imageView39);
        TextView fb=findViewById(R.id.textView52);
        TextView email=findViewById(R.id.textView53);
        TextView site=findViewById(R.id.textView54);
        TextView form=findViewById(R.id.textView55);
    }
}