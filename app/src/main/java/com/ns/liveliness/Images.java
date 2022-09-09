package com.ns.liveliness;

import android.graphics.Bitmap;

public class Images {
    private Bitmap face=null;
    private Bitmap right=null;
    private Bitmap left=null;
    private Bitmap blink=null;
    private Bitmap smile=null;

    private static Images images;

    private Images(){}
    public static  Images getInstance(){
        if(images==null)
            images=new Images();
        return images;
    }

    public Bitmap getFace() {
        return face;
    }
    public void setFace(Bitmap face) {
        this.face = face;
    }

    public Bitmap getRight() {
        return right;
    }
    public void setRight(Bitmap right) {
        this.right = right;
    }

    public Bitmap getLeft() {
        return left;
    }
    public void setLeft(Bitmap left) {
        this.left = left;
    }

    public Bitmap getBlink() {
        return blink;
    }
    public void setBlink(Bitmap blink) {
        this.blink = blink;
    }

    public Bitmap getSmile() {
        return smile;
    }
    public void setSmile(Bitmap smile) {
        this.smile = smile;
    }
}
