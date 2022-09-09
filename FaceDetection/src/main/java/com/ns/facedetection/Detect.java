package com.ns.facedetection;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import java.util.List;

public class Detect extends Initializers{
    public void detect(InputImage image) {
        CnvrtInImgToBm converter = new CnvrtInImgToBm();

        FaceDetectorOptions options =
            new FaceDetectorOptions.Builder()
                .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_ACCURATE)
                .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_ALL)
                .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_ALL)
                .setMinFaceSize(0.15f)
                .enableTracking()
                .build();

        FaceDetector detector = FaceDetection.getClient(options);

        detector.process(image)
            .addOnSuccessListener(
                new OnSuccessListener<List<Face>>() {
                    @Override
                    public void onSuccess(List<Face> faces) {

                        if (faces.size() == 1 && step == 0) {
                            bitmapFace = converter.toBitmap(image);
                            setBitmapFace(bitmapFace);
                            command = "Face detected";
                            step = 1;
                        } else if (faces.size() != 1) {
                            step = 0;
                            command = "No face detected";
                        }

                        for (Face face : faces) {
                            Boolean statusOfRightCheck = face.getHeadEulerAngleY() < -30;
                            Boolean statusOfLeftCheck = face.getHeadEulerAngleY() > 30;
                            Boolean statusOfLeftEyeProbably = face.getLeftEyeOpenProbability() < 0.3;
                            Boolean statusOfRightEyeProbably = face.getRightEyeOpenProbability() < 0.3;
                            Boolean statusOfSmile = face.getSmilingProbability() > 0.3;

                            if (requested == Requested.fullPac) {
                                if (step == 1) {
                                    step = 2;
                                } else if (step == 2) {
                                    command = "Look to the right";

                                    if (statusOfRightCheck) {
                                        bitmapRightCheck = converter.toBitmap(image);
                                        setBitmapRightCheck(bitmapRightCheck);
                                        step = 3;
                                    }
                                } else if (step == 3) {
                                    command = "Look to the left";

                                    if (statusOfLeftCheck) {
                                        bitmapLeftCheck = converter.toBitmap(image);
                                        setBitmapLeftCheck(bitmapLeftCheck);
                                        step = 4;
                                    }
                                } else if (step == 4) {
                                    command = "Blink your eyes";

                                    if (statusOfLeftEyeProbably && statusOfRightEyeProbably) {
                                        bitmapBlink = converter.toBitmap(image);
                                        setBitmapBlink(bitmapBlink);
                                        step = 5;
                                    }
                                } else if (step == 5) {
                                    command = "Smile";

                                    if (statusOfSmile) {
                                        bitmapSmile = converter.toBitmap(image);
                                        setBitmapSmile(bitmapSmile);
                                        step = 6;
                                        command = "Confirmed";
                                    }
                                }
                            } else if (requested == Requested.headRot) {
                                if (step == 1) {
                                    step = 3;
                                } else if (step == 3) {
                                    command = "Look to the left";

                                    if (statusOfLeftCheck) {
                                        bitmapLeftCheck = converter.toBitmap(image);
                                        setBitmapLeftCheck(bitmapLeftCheck);
                                        step = 4;
                                    }
                                } else if (step == 4) {
                                    command = "Look to the right";

                                    if (statusOfRightCheck) {
                                        bitmapRightCheck = converter.toBitmap(image);
                                        setBitmapRightCheck(bitmapRightCheck);
                                        step = 6;
                                        command = "Confirmed";
                                    }
                                }
                            } else if (requested == Requested.blink_HeadRot) {
                                if (step == 1) {
                                    step = 2;
                                } else if (step == 2) {
                                    command = "Blink your eyes";

                                    if (statusOfLeftEyeProbably || statusOfRightEyeProbably) {
                                        bitmapBlink = converter.toBitmap(image);
                                        setBitmapBlink(bitmapBlink);
                                        step = 3;
                                    }
                                } else if (step == 3) {
                                    command = "Look to the left";

                                    if (statusOfLeftCheck) {
                                        bitmapLeftCheck = converter.toBitmap(image);
                                        setBitmapLeftCheck(bitmapLeftCheck);
                                        step = 4;
                                    }
                                } else if (step == 4) {
                                    command = "Look to the right";

                                    if (statusOfRightCheck) {
                                        bitmapRightCheck = converter.toBitmap(image);
                                        setBitmapRightCheck(bitmapRightCheck);
                                        step = 6;
                                        command = "Confirmed";
                                    }
                                }
                            } else if (requested == Requested.headRot_Smile) {
                                if (step == 1) {
                                    step = 3;
                                } else if (step == 3) {
                                    command = "Look to the left";

                                    if (statusOfLeftCheck) {
                                        bitmapLeftCheck = converter.toBitmap(image);
                                        setBitmapLeftCheck(bitmapLeftCheck);
                                        step = 4;
                                    }
                                } else if (step == 4) {
                                    command = "Look to the right";

                                    if (statusOfRightCheck) {
                                        bitmapRightCheck = converter.toBitmap(image);
                                        setBitmapRightCheck(bitmapRightCheck);
                                        step = 5;
                                    }
                                } else if (step == 5) {
                                    command = "Smile";

                                    if (statusOfSmile) {
                                        bitmapSmile = converter.toBitmap(image);
                                        setBitmapSmile(bitmapSmile);
                                        step = 6;
                                        command = "Confirmed";
                                    }
                                }
                            }
                        }
                    }
                })
            .addOnFailureListener(
                new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        command = "No face detected";
                    }
                });
    }
}
