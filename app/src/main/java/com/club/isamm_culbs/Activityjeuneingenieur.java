package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activityjeuneingenieur extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activityjeuneingenieur);
        ImageView imgjeunne =findViewById(R.id.image20);
        TextView titrejen =findViewById(R.id.textView8);
        TextView paraje =findViewById(R.id.textView26);
        Button bjeune =findViewById(R.id.button20);
        bjeune.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Activityjeuneingenieur.this, Activitycontactjeunes.class);
                startActivity(in);
            }});
    }
}
