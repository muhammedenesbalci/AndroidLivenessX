package com.ns.facedetection;

import android.graphics.Bitmap;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.ImageConvertUtils;

public class CnvrtInImgToBm {
    public Bitmap toBitmap(InputImage img) {
        Bitmap bm = null;

        try {
            bm = ImageConvertUtils.getInstance().getUpRightBitmap(img);
        } catch (MlKitException e) {
            e.printStackTrace();
        }

        return bm;
    }
}
