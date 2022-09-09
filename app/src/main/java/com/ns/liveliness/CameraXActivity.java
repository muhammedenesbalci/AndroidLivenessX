package com.ns.liveliness;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.Image;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.mlkit.vision.common.InputImage;
import com.ns.facedetection.FaceDetectionClass;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

public class CameraXActivity extends AppCompatActivity implements ImageAnalysis.Analyzer {
    private ImageCapture imageCapture;
    private ListenableFuture<ProcessCameraProvider> cameraProviderFuture;
    PreviewView previewView;
    ProcessCameraProvider cameraProviderX;

    FaceDetectionClass faceDetectionClass;
    Images images;

    TextView textView;

    Intent intentToResultAct;
    Intent infoIntent;

    String info;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera_xactivity);

        previewView = findViewById(R.id.previewView);
        textView = findViewById(R.id.textView);

        intentToResultAct = new Intent(CameraXActivity.this,ResultActivity.class);

        images=Images.getInstance();

        infoIntent = getIntent();
        info = infoIntent.getStringExtra("info");

        if(info.matches("fullPac"))
            faceDetectionClass =new FaceDetectionClass(FaceDetectionClass.Requested.fullPac,0);
        else if(info.matches("headRot_Smile"))
            faceDetectionClass =new FaceDetectionClass(FaceDetectionClass.Requested.headRot_Smile,0);
        else if(info.matches("blink_HeadRot"))
            faceDetectionClass =new FaceDetectionClass(FaceDetectionClass.Requested.blink_HeadRot,0);
        else if(info.matches("headRot"))
            faceDetectionClass =new FaceDetectionClass(FaceDetectionClass.Requested.headRot,0);

        if(ContextCompat.checkSelfPermission(CameraXActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(CameraXActivity.this,new String[] {Manifest.permission.CAMERA},100);
        }else{
            cam();
        }
    }

    public void cam(){
        cameraProviderFuture = ProcessCameraProvider.getInstance(this);
        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();
                startCameraX(cameraProvider);
            } catch (ExecutionException | InterruptedException e) {
                e.printStackTrace();
            }

        }, getExecutor());
    }

    Executor getExecutor() {
        return ContextCompat.getMainExecutor(this);
    }

    @SuppressLint("RestrictedApi")
    private void startCameraX(ProcessCameraProvider cameraProvider) {
        cameraProviderX = cameraProvider; //for reaching outside and turn off cam
        cameraProvider.unbindAll();

        CameraSelector cameraSelector = new CameraSelector.Builder()
                .requireLensFacing(CameraSelector.LENS_FACING_FRONT)
                .build();

        Preview preview = new Preview.Builder()
                .build();
        preview.setSurfaceProvider(previewView.getSurfaceProvider());

        imageCapture = new ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build();

        ImageAnalysis imageAnalysis = new ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build();

        imageAnalysis.setAnalyzer(getExecutor(), this);

        cameraProvider.bindToLifecycle((LifecycleOwner) this, cameraSelector, preview, imageCapture, imageAnalysis);
    }
    @Override
    public void analyze(@NonNull ImageProxy imageProxy) {
        Image mediaImage = imageProxy.getImage();

        if(mediaImage != null){
            InputImage image = InputImage.fromMediaImage(mediaImage,imageProxy.getImageInfo().getRotationDegrees());

            faceDetectionClass.detect(image);
        }

        new CountDownTimer(700, 700) {
            @Override
            public void onTick(long l) {}

            @Override
            public void onFinish() {
                Log.i("CAMERAX", String.valueOf(faceDetectionClass.getStep()));
                String command = faceDetectionClass.getCommand();
                textView.setText(command);

                if(faceDetectionClass.getStep() == 6){
                    if(faceDetectionClass.getBitmapFace()!=null){
                        images.setFace(faceDetectionClass.bitmapFace);
                    }
                    if(faceDetectionClass.getBitmapRightCheck()!=null){
                        images.setRight(faceDetectionClass.bitmapRightCheck);
                    }
                    if(faceDetectionClass.getBitmapLeftCheck()!=null){
                        images.setLeft(faceDetectionClass.getBitmapLeftCheck());
                    }
                    if(faceDetectionClass.getBitmapBlink()!=null){
                        images.setBlink(faceDetectionClass.getBitmapBlink());
                    }
                    if(faceDetectionClass.getBitmapSmile()!=null){
                        images.setSmile(faceDetectionClass.getBitmapSmile());
                    }

                    turnOffCam();

                    intentToResultAct.putExtra("info",info);
                    startActivity(intentToResultAct);

                    finish();
                }

                imageProxy.close();
            }
        }.start();

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "gallery permission granted", Toast.LENGTH_LONG).show();
            cam();
        } else {
            Toast.makeText(this, "gallery permission denied", Toast.LENGTH_LONG).show();
        }
    }

    public void turnOffCam(){
        cameraProviderX.unbindAll();
    }
}