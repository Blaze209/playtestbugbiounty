package com.mrousavy.camera.frameprocessors;

import V9.C1145i;
import androidx.annotation.Keep;
import com.facebook.jni.HybridData;

/* JADX INFO: loaded from: classes2.dex */
public class VisionCameraScheduler {

    @Keep
    @p042c6.a
    private final HybridData mHybridData = initHybrid();

    private native HybridData initHybrid();

    @p042c6.a
    private void scheduleTrigger() {
        C1145i.INSTANCE.c().getHandler().post(new Runnable() { // from class: com.mrousavy.camera.frameprocessors.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f29193q.trigger();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void trigger();
}
