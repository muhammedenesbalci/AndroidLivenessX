package com.ns.liveliness;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class EntryActivity extends AppCompatActivity {
    Intent intentToCamera;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entry);

        intentToCamera=new Intent(EntryActivity.this,CameraXActivity.class);
    }

    public void fullPac(View view){
        intentToCamera.putExtra("info","fullPac");
        startActivity(intentToCamera);
    }

    public void headRot_Smile(View view){
        intentToCamera.putExtra("info","headRot_Smile");
        startActivity(intentToCamera);
    }

    public void blink_HeadRot(View view){
        intentToCamera.putExtra("info","blink_HeadRot");
        startActivity(intentToCamera);
    }

    public void headRot(View view){
        intentToCamera.putExtra("info","headRot");
        startActivity(intentToCamera);
    }
}