package com.ns.liveliness;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    TextView textView2;
    TextView textView3;
    TextView textView5;
    TextView textView6;
    TextView textView7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        textView2=findViewById(R.id.textView2);
        textView3=findViewById(R.id.textView3);
        textView5=findViewById(R.id.textView5);
        textView6=findViewById(R.id.textView6);
        textView7=findViewById(R.id.textView7);

        Images images=Images.getInstance();
        Intent intent=getIntent();
        String info=intent.getStringExtra("info");

        ImageView imageView=findViewById(R.id.imageView);
        Bitmap face=images.getFace();

        ImageView imageView2=findViewById(R.id.imageView2);
        Bitmap right=images.getRight();

        ImageView imageView3=findViewById(R.id.imageView3);
        Bitmap left=images.getLeft();

        ImageView imageView4=findViewById(R.id.imageView4);
        Bitmap blink=images.getBlink();

        ImageView imageView5=findViewById(R.id.imageView5);
        Bitmap smile=images.getSmile();


        if(info.matches("fullPac")){
            imageView.setImageBitmap(face);
            imageView2.setImageBitmap(right);
            imageView3.setImageBitmap(left);
            imageView4.setImageBitmap(blink);
            imageView5.setImageBitmap(smile);
        }
        else if(info.matches("headRot_Smile")){
            textView6.setText("");
            imageView.setImageBitmap(face);
            imageView2.setImageBitmap(right);
            imageView3.setImageBitmap(left);
            imageView5.setImageBitmap(smile);
        }

        else if(info.matches("blink_HeadRot")){
            textView7.setText("");
            imageView.setImageBitmap(face);
            imageView2.setImageBitmap(right);
            imageView3.setImageBitmap(left);
            imageView4.setImageBitmap(blink);
        }

        else if(info.matches("headRot")){
            textView6.setText("");
            textView7.setText("");
            imageView.setImageBitmap(face);
            imageView2.setImageBitmap(right);
            imageView3.setImageBitmap(left);
        }



    }
}