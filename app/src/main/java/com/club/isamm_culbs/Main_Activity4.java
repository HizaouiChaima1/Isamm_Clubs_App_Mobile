package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Main_Activity4 extends AppCompatActivity {

    TextView text1;
    TextView text2;
    Button bto;
    ImageView img;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);
        text1= findViewById(R.id.textView6 );
        text2= findViewById(R.id.textView8 );
        bto = (Button) findViewById(R.id.button4);
        img= findViewById(R.id.imageView49);
        bto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Main_Activity4.this, Main_Activity5.class);
                startActivity(intent);
            }});
    }
}
