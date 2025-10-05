package com.club.isamm_culbs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Main_Activity5 extends AppCompatActivity {
    Button microsoft;
    Button tunivisions;
    Button isammevents;
    Button jeuneing;
    Button log;
    Button enactus;
    Button robot;
    Button boubli;
    Button radio;
    Button cultu;
    Button orenda;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);
        microsoft = (Button) findViewById(R.id.button1);
        microsoft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Main_Activity5.this, Activitymicrosoft.class);
                startActivity(intent);
            }});
        tunivisions = (Button) findViewById(R.id.button4);
        tunivisions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(Main_Activity5.this, Activitytunivisions.class);
                startActivity(in);
            }});
        isammevents = (Button) findViewById(R.id.button5);
        isammevents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activityisammevents.class);
                startActivity(i);
            }});
        orenda = (Button) findViewById(R.id.button6);
       orenda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activityorenda.class);
                startActivity(i);
            }});
        jeuneing = (Button) findViewById(R.id.button7);
        jeuneing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1 = new Intent(Main_Activity5.this, Activityjeuneingenieur.class);
                startActivity(i1);
            }});
        log = (Button) findViewById(R.id.button8);
        log.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activitylog.class);
                startActivity(i);
            }});
        enactus = (Button) findViewById(R.id.button9);
        enactus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activityenactus.class);
                startActivity(i);
            }});
        robot = (Button) findViewById(R.id.button10);
        robot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activityrobot.class);
                startActivity(i);
            }});
        boubli = (Button) findViewById(R.id.button11);
        boubli.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activityboubli.class);
                startActivity(i);
            }});
        radio = (Button) findViewById(R.id.button12);
        radio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activityradio.class);
                startActivity(i);
            }});
        cultu = (Button) findViewById(R.id.button15);
        cultu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Main_Activity5.this, Activitycultu.class);
                startActivity(i);
            }});





    }
}
