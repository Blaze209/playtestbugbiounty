package com.mrousavy.camera.react;

import V9.C1146j;
import V9.C1156u;
import V9.Photo;
import X9.TakePhotoOptions;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraView+TakePhoto.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mrousavy/camera/react/o;", "Lcom/facebook/react/bridge/ReadableMap;", "optionsMap", "Lcom/facebook/react/bridge/WritableMap;", "a", "(Lcom/mrousavy/camera/react/o;Lcom/facebook/react/bridge/ReadableMap;Lwc/d;)Ljava/lang/Object;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x {

    /* JADX INFO: compiled from: CameraView+TakePhoto.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.mrousavy.camera.react.CameraView_TakePhotoKt", f = "CameraView+TakePhoto.kt", l = {19}, m = "takePhoto")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f29327q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f29328u;

        a(p352wc.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f29327q = obj;
            this.f29328u |= Integer.MIN_VALUE;
            return x.a(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @SuppressLint({"UnsafeOptInUsageError"})
    public static final Object a(o oVar, ReadableMap readableMap, p352wc.d<? super WritableMap> dVar) {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f29328u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f29328u = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objB = aVar.f29327q;
        Object objE = p367xc.b.e();
        int i11 = aVar.f29328u;
        if (i11 == 0) {
            p262qc.p.b(objB);
            Log.i("CameraView.takePhoto", "Taking photo... Options: " + readableMap.toHashMap());
            TakePhotoOptions.Companion companion = TakePhotoOptions.INSTANCE;
            Context context = oVar.getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            TakePhotoOptions takePhotoOptionsA = companion.a(context, readableMap);
            C1146j cameraSession = oVar.getCameraSession();
            aVar.f29328u = 1;
            objB = C1156u.b(cameraSession, takePhotoOptionsA, aVar);
            if (objB == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(objB);
        }
        Photo photo = (Photo) objB;
        Log.i("CameraView.takePhoto", "Successfully captured " + photo.getWidth() + " x " + photo.getHeight() + " photo!");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("path", photo.getPath());
        writableMapCreateMap.putInt(Snapshot.WIDTH, photo.getWidth());
        writableMapCreateMap.putInt(Snapshot.HEIGHT, photo.getHeight());
        writableMapCreateMap.putString("orientation", photo.getOrientation().getUnionValue());
        writableMapCreateMap.putBoolean("isRawPhoto", false);
        writableMapCreateMap.putBoolean("isMirrored", photo.getIsMirrored());
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        return writableMapCreateMap;
    }
}
