package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activitymicrosoft extends AppCompatActivity {
    Button contact;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activitymicrosoft);
        ImageView img =findViewById(R.id.imageView3);
        TextView titre =findViewById(R.id.textView2);
        TextView para =findViewById(R.id.textView);
        contact = (Button) findViewById(R.id.button17);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activitymicrosoft.this, Activitycontactmicro.class);
                startActivity(in);
            }});
    }
}
