package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activitytunivisions extends AppCompatActivity {
    Button contact;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activitytunivisions);
        ImageView imgtunivisions =findViewById(R.id.imageView);
        TextView titretuni =findViewById(R.id.textView12);
        TextView paratuni =findViewById(R.id.textView14);
        contact =(Button) findViewById(R.id.button18);
        contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activitytunivisions.this, Activitycontacttun.class);
                startActivity(in);
            }});
    }
}
