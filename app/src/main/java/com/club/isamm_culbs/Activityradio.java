package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activityradio extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activityradio);
        TextView titreradio =findViewById(R.id.textView42);
        TextView slogon =findViewById(R.id.textView43);
        TextView pararadio =findViewById(R.id.textView44);
        ImageView iamgeradio =findViewById(R.id.imageView25);
        Button contact = findViewById(R.id.button);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activityradio.this, Activitycontactradio.class);
                startActivity(in);
            }});
    }
}
