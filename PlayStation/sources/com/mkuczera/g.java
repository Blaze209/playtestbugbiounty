package com.mkuczera;

import android.os.Vibrator;

/* JADX INFO: compiled from: VibrateWithHapticConstant.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f29181a;

    public g(int i10) {
        this.f29181a = i10;
    }

    @Override // com.mkuczera.b
    public void a(Vibrator vibrator) {
        try {
            if (vibrator.hasVibrator()) {
                vibrator.vibrate(this.f29181a);
            }
        } catch (Exception unused) {
        }
    }
}
