package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: androidx.work.impl.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultRunnableScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class C1703d implements G2.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f21344a = androidx.core.os.g.a(Looper.getMainLooper());

    @Override // G2.q
    public void a(long j10, Runnable runnable) {
        this.f21344a.postDelayed(runnable, j10);
    }

    @Override // G2.q
    public void b(Runnable runnable) {
        this.f21344a.removeCallbacks(runnable);
    }
}
