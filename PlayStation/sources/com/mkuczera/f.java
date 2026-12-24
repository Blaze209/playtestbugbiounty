package com.mkuczera;

import android.os.Vibrator;

/* JADX INFO: compiled from: VibrateWithDuration.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long[] f29180a;

    public f(long[] jArr) {
        this.f29180a = jArr;
    }

    @Override // com.mkuczera.b
    public void a(Vibrator vibrator) {
        try {
            if (vibrator.hasVibrator()) {
                vibrator.vibrate(this.f29180a, -1);
            }
        } catch (Exception unused) {
        }
    }
}
