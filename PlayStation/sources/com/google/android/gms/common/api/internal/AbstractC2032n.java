package com.google.android.gms.common.api.internal;

import L7.a.b;
import p213n8.C3023m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2032n<A extends L7.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2028j f26644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.c[] f26645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26647d;

    protected AbstractC2032n(C2028j<L> c2028j, com.google.android.gms.common.c[] cVarArr, boolean z10, int i10) {
        this.f26644a = c2028j;
        this.f26645b = cVarArr;
        this.f26646c = z10;
        this.f26647d = i10;
    }

    public void a() {
        this.f26644a.a();
    }

    public C2028j.a<L> b() {
        return this.f26644a.b();
    }

    public com.google.android.gms.common.c[] c() {
        return this.f26645b;
    }

    protected abstract void d(A a10, C3023m<Void> c3023m);

    public final int e() {
        return this.f26647d;
    }

    public final boolean f() {
        return this.f26646c;
    }
}
