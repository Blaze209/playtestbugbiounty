package com.github.penfeizhou.animation.io;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferReader.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Reader {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final ByteBuffer f26335q;

    public a(ByteBuffer byteBuffer) {
        this.f26335q = byteBuffer;
        byteBuffer.position(0);
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public int available() {
        return this.f26335q.limit() - this.f26335q.position();
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public byte peek() {
        return this.f26335q.get();
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public int position() {
        return this.f26335q.position();
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public int read(byte[] bArr, int i10, int i11) {
        this.f26335q.get(bArr, i10, i11);
        return i11;
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public void reset() {
        this.f26335q.position(0);
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public long skip(long j10) {
        ByteBuffer byteBuffer = this.f26335q;
        byteBuffer.position((int) (((long) byteBuffer.position()) + j10));
        return j10;
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public InputStream toInputStream() {
        return new ByteArrayInputStream(this.f26335q.array());
    }

    @Override // com.github.penfeizhou.animation.io.Reader
    public void close() {
    }
}
