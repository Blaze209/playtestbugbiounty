package com.mrousavy.camera.react;

import V9.s0;
import V9.t0;
import X9.TakeSnapshotOptions;
import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraView+TakeSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mrousavy/camera/react/o;", "LX9/t;", "options", "Lcom/facebook/react/bridge/WritableMap;", "a", "(Lcom/mrousavy/camera/react/o;LX9/t;)Lcom/facebook/react/bridge/WritableMap;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y {
    public static final WritableMap a(o oVar, TakeSnapshotOptions options) throws t0, IOException, s0 {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        kotlin.jvm.internal.l.g(options, "options");
        Log.i("CameraView.takeSnapshot", "Capturing snapshot of Camera View...");
        p068e0.m previewView = oVar.getPreviewView();
        if (previewView == null) {
            throw new t0();
        }
        Bitmap bitmap = previewView.getBitmap();
        if (bitmap == null) {
            throw new s0();
        }
        oVar.i(X9.r.SNAPSHOT);
        Y9.g.Companion companion = Y9.g.INSTANCE;
        File file = options.getFile().getFile();
        kotlin.jvm.internal.l.f(file, "<get-file>(...)");
        companion.c(bitmap, file, options.getQuality());
        Log.i("CameraView.takeSnapshot", "Successfully saved snapshot to file!");
        X9.i iVarY0 = oVar.getCameraSession().Y0();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("path", options.getFile().getFile().getAbsolutePath());
        writableMapCreateMap.putInt(Snapshot.WIDTH, bitmap.getWidth());
        writableMapCreateMap.putInt(Snapshot.HEIGHT, bitmap.getHeight());
        writableMapCreateMap.putString("orientation", iVarY0.getUnionValue());
        writableMapCreateMap.putBoolean("isMirrored", false);
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        return writableMapCreateMap;
    }
}
