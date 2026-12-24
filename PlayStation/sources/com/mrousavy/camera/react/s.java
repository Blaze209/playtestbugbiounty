package com.mrousavy.camera.react;

import V9.AbstractC1139c;
import V9.CodeScannerFrame;
import V9.u0;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.List;
import kotlin.Metadata;
import p262qc.C3138a;

/* JADX INFO: compiled from: CameraView+Events.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0019\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u0019\u0010\u0014\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0016\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0003\u001a\u0019\u0010\u0019\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010 \u001a\u00020\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!\u001a\u001f\u0010$\u001a\u00020\u0001*\u00020\u00002\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/mrousavy/camera/react/o;", "Lqc/E;", "e", "(Lcom/mrousavy/camera/react/o;)V", "k", "l", "h", "i", "LX9/r;", "type", "j", "(Lcom/mrousavy/camera/react/o;LX9/r;)V", "LX9/i;", "outputOrientation", "f", "(Lcom/mrousavy/camera/react/o;LX9/i;)V", "previewOrientation", "g", "", "error", "d", "(Lcom/mrousavy/camera/react/o;Ljava/lang/Throwable;)V", "m", "", "averageFps", "b", "(Lcom/mrousavy/camera/react/o;D)V", "", "LM9/a;", "barcodes", "LV9/x;", "scannerFrame", "c", "(Lcom/mrousavy/camera/react/o;Ljava/util/List;LV9/x;)V", "Lcom/facebook/react/uimanager/events/d;", "event", "n", "(Lcom/mrousavy/camera/react/o;Lcom/facebook/react/uimanager/events/d;)V", "Lcom/facebook/react/bridge/WritableMap;", "a", "(Ljava/lang/Throwable;)Lcom/facebook/react/bridge/WritableMap;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s {
    private static final WritableMap a(Throwable th) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", th.getMessage());
        writableMapCreateMap.putString("stacktrace", C3138a.b(th));
        Throwable cause = th.getCause();
        if (cause != null) {
            writableMapCreateMap.putMap("cause", a(cause));
        }
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        return writableMapCreateMap;
    }

    public static final void b(o oVar, double d10) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        Log.i("CameraView", "invokeOnAverageFpsChanged(" + d10 + ")");
        int iF = J0.f(oVar);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("averageFps", d10);
        int id2 = oVar.getId();
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        n(oVar, new a(iF, id2, writableMapCreateMap));
    }

    public static final void c(o oVar, List<? extends M9.a> barcodes, CodeScannerFrame scannerFrame) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        kotlin.jvm.internal.l.g(barcodes, "barcodes");
        kotlin.jvm.internal.l.g(scannerFrame, "scannerFrame");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (M9.a aVar : barcodes) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("type", X9.d.INSTANCE.a(aVar.c()).getUnionValue());
            writableMapCreateMap.putString("value", aVar.d());
            Rect rectA = aVar.a();
            if (rectA != null) {
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putInt("x", rectA.left);
                writableMapCreateMap2.putInt("y", rectA.top);
                writableMapCreateMap2.putInt(Snapshot.WIDTH, rectA.right - rectA.left);
                writableMapCreateMap2.putInt(Snapshot.HEIGHT, rectA.bottom - rectA.top);
                writableMapCreateMap.putMap("frame", writableMapCreateMap2);
            }
            Point[] pointArrB = aVar.b();
            if (pointArrB != null) {
                WritableArray writableArrayCreateArray2 = Arguments.createArray();
                for (Point point : pointArrB) {
                    WritableMap writableMapCreateMap3 = Arguments.createMap();
                    writableMapCreateMap3.putInt("x", point.x);
                    writableMapCreateMap3.putInt("y", point.y);
                    writableArrayCreateArray2.pushMap(writableMapCreateMap3);
                }
                writableMapCreateMap.putArray("corners", writableArrayCreateArray2);
            }
            writableArrayCreateArray.pushMap(writableMapCreateMap);
        }
        WritableMap writableMapCreateMap4 = Arguments.createMap();
        writableMapCreateMap4.putArray("codes", writableArrayCreateArray);
        WritableMap writableMapCreateMap5 = Arguments.createMap();
        writableMapCreateMap5.putInt(Snapshot.WIDTH, scannerFrame.getWidth());
        writableMapCreateMap5.putInt(Snapshot.HEIGHT, scannerFrame.getHeight());
        writableMapCreateMap4.putMap("frame", writableMapCreateMap5);
        int iF = J0.f(oVar);
        int id2 = oVar.getId();
        kotlin.jvm.internal.l.d(writableMapCreateMap4);
        n(oVar, new b(iF, id2, writableMapCreateMap4));
    }

    public static final void d(o oVar, Throwable error) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        kotlin.jvm.internal.l.g(error, "error");
        Log.e("CameraView", "invokeOnError(...):");
        error.printStackTrace();
        AbstractC1139c u0Var = error instanceof AbstractC1139c ? (AbstractC1139c) error : new u0(error);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("code", u0Var.a());
        writableMapCreateMap.putString("message", u0Var.getMessage());
        Throwable cause = u0Var.getCause();
        if (cause != null) {
            writableMapCreateMap.putMap("cause", a(cause));
        }
        int iF = J0.f(oVar);
        int id2 = oVar.getId();
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        n(oVar, new c(iF, id2, writableMapCreateMap));
    }

    public static final void e(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        Log.i("CameraView", "invokeOnInitialized()");
        n(oVar, new d(J0.f(oVar), oVar.getId()));
    }

    public static final void f(o oVar, X9.i outputOrientation) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        kotlin.jvm.internal.l.g(outputOrientation, "outputOrientation");
        Log.i("CameraView", "invokeOnOutputOrientationChanged(" + outputOrientation + ")");
        int iF = J0.f(oVar);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("outputOrientation", outputOrientation.getUnionValue());
        int id2 = oVar.getId();
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        n(oVar, new e(iF, id2, writableMapCreateMap));
    }

    public static final void g(o oVar, X9.i previewOrientation) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        kotlin.jvm.internal.l.g(previewOrientation, "previewOrientation");
        Log.i("CameraView", "invokeOnPreviewOrientationChanged(" + previewOrientation + ")");
        int iF = J0.f(oVar);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("previewOrientation", previewOrientation.getUnionValue());
        int id2 = oVar.getId();
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        n(oVar, new g(iF, id2, writableMapCreateMap));
    }

    public static final void h(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        Log.i("CameraView", "invokeOnPreviewStarted()");
        n(oVar, new h(J0.f(oVar), oVar.getId()));
    }

    public static final void i(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        Log.i("CameraView", "invokeOnPreviewStopped()");
        n(oVar, new i(J0.f(oVar), oVar.getId()));
    }

    public static final void j(o oVar, X9.r type) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        kotlin.jvm.internal.l.g(type, "type");
        Log.i("CameraView", "invokeOnShutter(" + type + ")");
        int iF = J0.f(oVar);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("type", type.getUnionValue());
        int id2 = oVar.getId();
        kotlin.jvm.internal.l.d(writableMapCreateMap);
        n(oVar, new j(iF, id2, writableMapCreateMap));
    }

    public static final void k(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        Log.i("CameraView", "invokeOnStarted()");
        n(oVar, new k(J0.f(oVar), oVar.getId()));
    }

    public static final void l(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        Log.i("CameraView", "invokeOnStopped()");
        n(oVar, new l(J0.f(oVar), oVar.getId()));
    }

    public static final void m(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        n(oVar, new r(J0.f(oVar), oVar.getId()));
    }

    private static final void n(o oVar, com.facebook.react.uimanager.events.d<?> dVar) {
        Context context = oVar.getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = J0.c((ReactContext) context, oVar.getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(dVar);
        }
    }
}
