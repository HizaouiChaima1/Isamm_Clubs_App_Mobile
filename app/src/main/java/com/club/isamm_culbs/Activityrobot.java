package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class Activityrobot extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_activityrobot);
            TextView titrerobot =findViewById(R.id.textView38);
            TextView patarobot =findViewById(R.id.textView39);
            ImageView imagerobot =findViewById(R.id.imageView23);
            Button contact =findViewById(R.id.button14);
            contact.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent in = new Intent(Activityrobot.this, ActivityCONTACTenactus.class);
                    startActivity(in);
                }});
    }
}
