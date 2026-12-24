package com.facebook.imagepipeline.memory;

import L4.k;
import R5.E;
import R5.F;
import R5.z;

/* JADX INFO: compiled from: FlexByteArrayPool.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P4.h<byte[]> f23756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f23757b;

    /* JADX INFO: compiled from: FlexByteArrayPool.java */
    class a implements P4.h<byte[]> {
        a() {
        }

        @Override // P4.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr) {
            d.this.b(bArr);
        }
    }

    /* JADX INFO: compiled from: FlexByteArrayPool.java */
    static class b extends e {
        public b(O4.d dVar, E e10, F f10) {
            super(dVar, e10, f10);
        }

        @Override // com.facebook.imagepipeline.memory.a
        com.facebook.imagepipeline.memory.b<byte[]> y(int i10) {
            return new h(q(i10), this.f23741c.f7760g, 0);
        }
    }

    public d(O4.d dVar, E e10) {
        k.b(Boolean.valueOf(e10.f7760g > 0));
        this.f23757b = new b(dVar, e10, z.h());
        this.f23756a = new a();
    }

    public P4.a<byte[]> a(int i10) {
        return P4.a.Y0(this.f23757b.get(i10), this.f23756a);
    }

    public void b(byte[] bArr) {
        this.f23757b.a(bArr);
    }
}
