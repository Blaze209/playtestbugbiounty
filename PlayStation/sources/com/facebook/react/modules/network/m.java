package com.facebook.react.modules.network;

import java.io.IOException;
import java.io.OutputStream;
import ke.C;
import ke.x;
import ze.InterfaceC3374f;
import ze.J;
import ze.w;

/* JADX INFO: compiled from: ProgressRequestBody.java */
/* JADX INFO: loaded from: classes2.dex */
class m extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f24906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f24907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f24908d = 0;

    public m(C c10, l lVar) {
        this.f24906b = c10;
        this.f24907c = lVar;
    }

    private J k(InterfaceC3374f interfaceC3374f) {
        return w.h(new a(interfaceC3374f.D1()));
    }

    @Override // ke.C
    public long a() {
        if (this.f24908d == 0) {
            this.f24908d = this.f24906b.a();
        }
        return this.f24908d;
    }

    @Override // ke.C
    /* JADX INFO: renamed from: b */
    public x getF38200b() {
        return this.f24906b.getF38200b();
    }

    @Override // ke.C
    public void i(InterfaceC3374f interfaceC3374f) {
        InterfaceC3374f interfaceC3374fC = w.c(k(interfaceC3374f));
        a();
        this.f24906b.i(interfaceC3374fC);
        interfaceC3374fC.flush();
    }

    /* JADX INFO: compiled from: ProgressRequestBody.java */
    class a extends b {
        a(OutputStream outputStream) {
            super(outputStream);
        }

        private void c() {
            long jB = b();
            long jA = m.this.a();
            m.this.f24907c.a(jB, jA, jB == jA);
        }

        @Override // com.facebook.react.modules.network.b, java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            super.write(bArr, i10, i11);
            c();
        }

        @Override // com.facebook.react.modules.network.b, java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i10) throws IOException {
            super.write(i10);
            c();
        }
    }
}
