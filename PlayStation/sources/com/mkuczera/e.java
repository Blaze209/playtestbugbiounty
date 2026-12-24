package com.mkuczera;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* JADX INFO: compiled from: VibrateWithCreatePredefined.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f29179a;

    e(int i10) {
        this.f29179a = i10;
    }

    @Override // com.mkuczera.b
    public void a(Vibrator vibrator) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            if (vibrator.hasVibrator()) {
                vibrator.vibrate(VibrationEffect.createPredefined(this.f29179a));
            }
        } catch (Exception unused) {
        }
    }
}
