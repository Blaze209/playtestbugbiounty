package com.github.penfeizhou.animation.io;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: ByteBufferWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ByteBuffer f26336a;

    public b() {
        d(10240);
    }

    public int a() {
        return this.f26336a.position();
    }

    public void b(byte b10) {
        this.f26336a.put(b10);
    }

    public void c(byte[] bArr) {
        this.f26336a.put(bArr);
    }

    public void d(int i10) {
        ByteBuffer byteBuffer = this.f26336a;
        if (byteBuffer == null || i10 > byteBuffer.capacity()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
            this.f26336a = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.f26336a.clear();
    }

    public void e(int i10) {
        this.f26336a.position(i10 + a());
    }

    public byte[] f() {
        return this.f26336a.array();
    }

    @Override // com.github.penfeizhou.animation.io.e
    public void close() {
    }
}
