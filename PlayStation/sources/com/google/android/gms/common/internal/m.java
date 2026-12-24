package com.google.android.gms.common.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f26792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26793b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f26794c;

    public m(a aVar, Object obj) {
        this.f26794c = aVar;
        this.f26792a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f26792a;
                if (this.f26793b) {
                    Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f26793b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f26792a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f26794c.f26736K) {
            this.f26794c.f26736K.remove(this);
        }
    }
}
