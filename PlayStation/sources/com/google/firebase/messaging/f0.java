package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TopicsStore.java */
/* JADX INFO: loaded from: classes2.dex */
final class f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<f0> f28799d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f28800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f28801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f28802c;

    private f0(SharedPreferences sharedPreferences, Executor executor) {
        this.f28802c = executor;
        this.f28800a = sharedPreferences;
    }

    public static synchronized f0 b(Context context, Executor executor) {
        f0 f0Var;
        try {
            WeakReference<f0> weakReference = f28799d;
            f0Var = weakReference != null ? weakReference.get() : null;
            if (f0Var == null) {
                f0Var = new f0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                f0Var.d();
                f28799d = new WeakReference<>(f0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f0Var;
    }

    private synchronized void d() {
        this.f28801b = b0.d(this.f28800a, "topic_operation_queue", ",", this.f28802c);
    }

    synchronized boolean a(e0 e0Var) {
        return this.f28801b.b(e0Var.e());
    }

    synchronized e0 c() {
        return e0.a(this.f28801b.f());
    }

    synchronized boolean e(e0 e0Var) {
        return this.f28801b.g(e0Var.e());
    }
}
