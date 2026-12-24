package com.mrousavy.camera.react;

import V9.AbstractC1139c;
import V9.C1158w;
import V9.e0;
import X9.Video;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p262qc.E;

/* JADX INFO: compiled from: CameraView+RecordVideo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\n\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/mrousavy/camera/react/o;", "LX9/p;", "options", "Lcom/facebook/react/bridge/Callback;", "onRecordCallback", "Lqc/E;", "f", "(Lcom/mrousavy/camera/react/o;LX9/p;Lcom/facebook/react/bridge/Callback;)V", "d", "(Lcom/mrousavy/camera/react/o;)V", "e", "i", "c", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w {
    public static final void c(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        C1158w.b(oVar.getCameraSession());
    }

    public static final void d(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        C1158w.c(oVar.getCameraSession());
    }

    public static final void e(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        C1158w.d(oVar.getCameraSession());
    }

    public static final void f(o oVar, X9.p options, final Callback onRecordCallback) throws e0 {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        kotlin.jvm.internal.l.g(options, "options");
        kotlin.jvm.internal.l.g(onRecordCallback, "onRecordCallback");
        if (oVar.getAudio() && androidx.core.content.b.a(oVar.getContext(), "android.permission.RECORD_AUDIO") != 0) {
            throw new e0();
        }
        C1158w.e(oVar.getCameraSession(), oVar.getAudio(), options, new Function1() { // from class: com.mrousavy.camera.react.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w.g(onRecordCallback, (Video) obj);
            }
        }, new Function1() { // from class: com.mrousavy.camera.react.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w.h(onRecordCallback, (AbstractC1139c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E g(Callback callback, Video video) {
        kotlin.jvm.internal.l.g(video, "video");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("path", video.getPath());
        writableMapCreateMap.putDouble("duration", video.getDurationMs() / 1000.0d);
        writableMapCreateMap.putInt(Snapshot.WIDTH, video.getSize().getWidth());
        writableMapCreateMap.putInt(Snapshot.HEIGHT, video.getSize().getHeight());
        callback.invoke(writableMapCreateMap, null);
        return E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E h(Callback callback, AbstractC1139c error) {
        kotlin.jvm.internal.l.g(error, "error");
        callback.invoke(null, p013aa.a.c(error.a(), error.getMessage(), null, null, 12, null));
        return E.f45250a;
    }

    public static final void i(o oVar) {
        kotlin.jvm.internal.l.g(oVar, "<this>");
        C1158w.g(oVar.getCameraSession());
    }
}
