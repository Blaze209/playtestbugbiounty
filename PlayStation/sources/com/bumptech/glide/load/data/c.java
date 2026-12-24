package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final OutputStream f23331q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f23332u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p007a4.b f23333v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f23334w;

    public c(OutputStream outputStream, p007a4.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void b() throws IOException {
        int i10 = this.f23334w;
        if (i10 > 0) {
            this.f23331q.write(this.f23332u, 0, i10);
            this.f23334w = 0;
        }
    }

    private void c() throws IOException {
        if (this.f23334w == this.f23332u.length) {
            b();
        }
    }

    private void p() {
        byte[] bArr = this.f23332u;
        if (bArr != null) {
            this.f23333v.c(bArr);
            this.f23332u = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f23331q.close();
            p();
        } catch (Throwable th) {
            this.f23331q.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        b();
        this.f23331q.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f23332u;
        int i11 = this.f23334w;
        this.f23334w = i11 + 1;
        bArr[i11] = (byte) i10;
        c();
    }

    c(OutputStream outputStream, p007a4.b bVar, int i10) {
        this.f23331q = outputStream;
        this.f23333v = bVar;
        this.f23332u = (byte[]) bVar.e(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f23334w;
            if (i15 == 0 && i13 >= this.f23332u.length) {
                this.f23331q.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f23332u.length - i15);
            System.arraycopy(bArr, i14, this.f23332u, this.f23334w, iMin);
            this.f23334w += iMin;
            i12 += iMin;
            c();
        } while (i12 < i11);
    }
}
