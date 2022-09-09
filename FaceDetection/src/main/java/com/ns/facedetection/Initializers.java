package com.ns.facedetection;

import android.graphics.Bitmap;

public class Initializers {
    int step;
    FaceDetectionClass.Requested requested;
    String command = "Detection..";

    public Bitmap bitmapFace=null;
    public Bitmap bitmapRightCheck=null;
    public Bitmap bitmapLeftCheck=null;
    public Bitmap bitmapBlink=null;
    public Bitmap bitmapSmile=null;

    public int getStep(){
        return step;
    }

    public void setCommand(String c) {
        command = c;
    }
    public String getCommand(){
        return command;
    }

    public Bitmap getBitmapFace() {
        return bitmapFace;
    }
    public void setBitmapFace(Bitmap bitmapFace) {
        this.bitmapFace = bitmapFace;
    }

    public Bitmap getBitmapRightCheck() {
        return bitmapRightCheck;
    }
    public void setBitmapRightCheck(Bitmap bitmapRightCheck) {
        this.bitmapRightCheck = bitmapRightCheck;
    }

    public Bitmap getBitmapLeftCheck() {
        return bitmapLeftCheck;
    }
    public void setBitmapLeftCheck(Bitmap bitmapLeftCheck) {
        this.bitmapLeftCheck = bitmapLeftCheck;
    }

    public Bitmap getBitmapBlink() {
        return bitmapBlink;
    }
    public void setBitmapBlink(Bitmap bitmapBlink) {
        this.bitmapBlink = bitmapBlink;
    }

    public Bitmap getBitmapSmile() {
        return bitmapSmile;
    }
    public void setBitmapSmile(Bitmap bitmapSmile) {
        this.bitmapSmile = bitmapSmile;
    }

    public enum Requested{headRot, blink_HeadRot, headRot_Smile, fullPac}
}

