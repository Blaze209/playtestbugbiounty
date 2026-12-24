package p339w;

import A.Z;
import android.hardware.camera2.CaptureRequest;
import p234p.a;
import p354x.E;

/* JADX INFO: compiled from: Camera2Interop.java */
/* JADX INFO: loaded from: classes.dex */
public final class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    E<T> f47937a;

    public i(E<T> e10) {
        this.f47937a = e10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <ValueT> i<T> a(CaptureRequest.Key<ValueT> key, ValueT valuet) {
        this.f47937a.b().D(a.b0(key), Z.c.ALWAYS_OVERRIDE, valuet);
        return this;
    }
}
