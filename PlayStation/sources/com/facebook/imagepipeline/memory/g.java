package com.facebook.imagepipeline.memory;

import O4.k;
import R5.v;
import R5.x;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MemoryPooledByteBufferOutputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/facebook/imagepipeline/memory/g;", "LO4/k;", "Lcom/facebook/imagepipeline/memory/f;", "pool", "", "initialCapacity", "<init>", "(Lcom/facebook/imagepipeline/memory/f;I)V", "Lqc/E;", "c", "()V", "LR5/x;", "t", "()LR5/x;", "size", "()I", "oneByte", "write", "(I)V", "", "buffer", "offset", "count", "([BII)V", "close", "newLength", "p", "q", "Lcom/facebook/imagepipeline/memory/f;", "LP4/a;", "LR5/v;", "u", "LP4/a;", "bufRef", "v", "I", "a", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends k {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f pool;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private P4.a<v> bufRef;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int count;

    /* JADX INFO: compiled from: MemoryPooledByteBufferOutputStream.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/imagepipeline/memory/g$a;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends RuntimeException {
        public a() {
            super("OutputStream no longer valid");
        }
    }

    public /* synthetic */ g(f fVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i11 & 2) != 0 ? fVar.E() : i10);
    }

    private final void c() {
        if (!P4.a.L0(this.bufRef)) {
            throw new a();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // O4.k, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws X {
        P4.a.i0(this.bufRef);
        this.bufRef = null;
        this.count = -1;
        super.close();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    public final void p(int newLength) throws X {
        c();
        P4.a<v> aVar = this.bufRef;
        if (aVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        l.d(aVar);
        if (newLength <= aVar.m0().a()) {
            return;
        }
        v vVar = this.pool.get(newLength);
        l.f(vVar, "get(...)");
        v vVar2 = vVar;
        P4.a<v> aVar2 = this.bufRef;
        if (aVar2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        l.d(aVar2);
        aVar2.m0().p(0, vVar2, 0, this.count);
        P4.a<v> aVar3 = this.bufRef;
        l.d(aVar3);
        aVar3.close();
        this.bufRef = P4.a.Y0(vVar2, this.pool);
    }

    @Override // O4.k
    /* JADX INFO: renamed from: size, reason: from getter */
    public int getCount() {
        return this.count;
    }

    @Override // O4.k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public x b() {
        c();
        P4.a<v> aVar = this.bufRef;
        if (aVar != null) {
            return new x(aVar, this.count);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // java.io.OutputStream
    public void write(int oneByte) throws IOException {
        write(new byte[]{(byte) oneByte});
    }

    public g(f pool, int i10) {
        l.g(pool, "pool");
        if (i10 > 0) {
            this.pool = pool;
            this.count = 0;
            this.bufRef = P4.a.Y0(pool.get(i10), pool);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // java.io.OutputStream
    public void write(byte[] buffer, int offset, int count) throws X {
        l.g(buffer, "buffer");
        if (offset >= 0 && count >= 0 && offset + count <= buffer.length) {
            c();
            p(this.count + count);
            P4.a<v> aVar = this.bufRef;
            if (aVar != null) {
                aVar.m0().c(this.count, buffer, offset, count);
                this.count += count;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new ArrayIndexOutOfBoundsException("length=" + buffer.length + "; regionStart=" + offset + "; regionLength=" + count);
    }
}
