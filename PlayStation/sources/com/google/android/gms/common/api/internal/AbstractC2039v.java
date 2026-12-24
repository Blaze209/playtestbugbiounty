package com.google.android.gms.common.api.internal;

import L7.a.b;
import p213n8.C3023m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2039v<A extends L7.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2028j.a f26673a;

    protected AbstractC2039v(C2028j.a<L> aVar) {
        this.f26673a = aVar;
    }

    public C2028j.a<L> a() {
        return this.f26673a;
    }

    protected abstract void b(A a10, C3023m<Boolean> c3023m);
}
