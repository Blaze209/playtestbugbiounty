package com.google.android.gms.common.api.internal;

import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class T extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L7.f f26567c;

    public T(L7.f fVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f26567c = fVar;
    }

    @Override // L7.g
    public final <A extends L7.a.b, T extends AbstractC2017d<? extends L7.m, A>> T a(T t10) {
        return (T) this.f26567c.o(t10);
    }

    @Override // L7.g
    public final Looper c() {
        return this.f26567c.u();
    }
}
