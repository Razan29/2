package com.example.myapplication1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView count;
    private Button r,l,u,d;
    private ImageView img1;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        count=findViewById(R.id.textView);

        r=findViewById(R.id.button2);
        r.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img1.setX(img1.getX()+5);
            }
        });


        l=findViewById(R.id.button3);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img1.setX(img1.getX()-5);
            }
        });


        u=findViewById(R.id.button4);
        u.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img1.setY(img1.getY()+5);
            }
        });


        d=findViewById(R.id.button5);
        d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img1.setY(img1.getY()-5);
            }
        });
        img1=findViewById(R.id.imageView2);



        };
    }
