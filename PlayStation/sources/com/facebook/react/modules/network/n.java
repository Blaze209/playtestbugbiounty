package com.facebook.react.modules.network;

import ke.E;
import ke.x;
import ze.AbstractC3383o;
import ze.C3373e;
import ze.InterfaceC3375g;
import ze.L;
import ze.w;

/* JADX INFO: compiled from: ProgressResponseBody.java */
/* JADX INFO: loaded from: classes2.dex */
public class n extends E {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final E f24910u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final l f24911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InterfaceC3375g f24912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f24913x = 0;

    /* JADX INFO: compiled from: ProgressResponseBody.java */
    class a extends AbstractC3383o {
        a(L l10) {
            super(l10);
        }

        @Override // ze.AbstractC3383o, ze.L
        public long x1(C3373e c3373e, long j10) {
            long jX1 = super.x1(c3373e, j10);
            n.this.f24913x += jX1 != -1 ? jX1 : 0L;
            n.this.f24911v.a(n.this.f24913x, n.this.f24910u.getContentLength(), jX1 == -1);
            return jX1;
        }
    }

    public n(E e10, l lVar) {
        this.f24910u = e10;
        this.f24911v = lVar;
    }

    private L i0(L l10) {
        return new a(l10);
    }

    @Override // ke.E
    /* JADX INFO: renamed from: A */
    public x getF38232u() {
        return this.f24910u.getF38232u();
    }

    public long j0() {
        return this.f24913x;
    }

    @Override // ke.E
    /* JADX INFO: renamed from: t */
    public long getContentLength() {
        return this.f24910u.getContentLength();
    }

    @Override // ke.E
    /* JADX INFO: renamed from: z1 */
    public InterfaceC3375g getBodySource() {
        if (this.f24912w == null) {
            this.f24912w = w.d(i0(this.f24910u.getBodySource()));
        }
        return this.f24912w;
    }
}
