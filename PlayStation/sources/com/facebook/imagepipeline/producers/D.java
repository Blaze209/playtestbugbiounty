package com.facebook.imagepipeline.producers;

import android.net.Uri;

/* JADX INFO: compiled from: FetchState.java */
/* JADX INFO: loaded from: classes2.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1882n<O5.j> f23798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f23799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f23800c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J5.b f23802e;

    public D(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        this.f23798a = interfaceC1882n;
        this.f23799b = f0Var;
    }

    public InterfaceC1882n<O5.j> a() {
        return this.f23798a;
    }

    public f0 b() {
        return this.f23799b;
    }

    public long c() {
        return this.f23800c;
    }

    public h0 d() {
        return this.f23799b.j0();
    }

    public int e() {
        return this.f23801d;
    }

    public J5.b f() {
        return this.f23802e;
    }

    public Uri g() {
        return this.f23799b.p().v();
    }

    public void h(long j10) {
        this.f23800c = j10;
    }

    public void i(int i10) {
        this.f23801d = i10;
    }

    public void j(J5.b bVar) {
        this.f23802e = bVar;
    }
}
