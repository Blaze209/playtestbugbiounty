package R5;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: MemoryPooledByteBufferFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"LR5/y;", "LO4/i;", "Lcom/facebook/imagepipeline/memory/f;", "pool", "LO4/l;", "pooledByteStreams", "<init>", "(Lcom/facebook/imagepipeline/memory/f;LO4/l;)V", "Ljava/io/InputStream;", "inputStream", "LR5/x;", "g", "(Ljava/io/InputStream;)LR5/x;", "", "bytes", "i", "([B)LR5/x;", "", "initialCapacity", "h", "(Ljava/io/InputStream;I)LR5/x;", "Lcom/facebook/imagepipeline/memory/g;", "outputStream", "f", "(Ljava/io/InputStream;Lcom/facebook/imagepipeline/memory/g;)LR5/x;", "j", "()Lcom/facebook/imagepipeline/memory/g;", "k", "(I)Lcom/facebook/imagepipeline/memory/g;", "a", "Lcom/facebook/imagepipeline/memory/f;", "b", "LO4/l;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y implements O4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.facebook.imagepipeline.memory.f pool;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final O4.l pooledByteStreams;

    public y(com.facebook.imagepipeline.memory.f pool, O4.l pooledByteStreams) {
        kotlin.jvm.internal.l.g(pool, "pool");
        kotlin.jvm.internal.l.g(pooledByteStreams, "pooledByteStreams");
        this.pool = pool;
        this.pooledByteStreams = pooledByteStreams;
    }

    public final x f(InputStream inputStream, com.facebook.imagepipeline.memory.g outputStream) {
        kotlin.jvm.internal.l.g(inputStream, "inputStream");
        kotlin.jvm.internal.l.g(outputStream, "outputStream");
        this.pooledByteStreams.a(inputStream, outputStream);
        return outputStream.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // O4.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public x c(InputStream inputStream) throws X {
        kotlin.jvm.internal.l.g(inputStream, "inputStream");
        com.facebook.imagepipeline.memory.g gVar = new com.facebook.imagepipeline.memory.g(this.pool, 0, 2, null);
        try {
            return f(inputStream, gVar);
        } finally {
            gVar.close();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // O4.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public x d(InputStream inputStream, int initialCapacity) throws X {
        kotlin.jvm.internal.l.g(inputStream, "inputStream");
        com.facebook.imagepipeline.memory.g gVar = new com.facebook.imagepipeline.memory.g(this.pool, initialCapacity);
        try {
            return f(inputStream, gVar);
        } finally {
            gVar.close();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // O4.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public x b(byte[] bytes) throws X {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        com.facebook.imagepipeline.memory.g gVar = new com.facebook.imagepipeline.memory.g(this.pool, bytes.length);
        try {
            try {
                gVar.write(bytes, 0, bytes.length);
                x xVarB = gVar.b();
                gVar.close();
                return xVarB;
            } catch (IOException e10) {
                throw L4.p.a(e10);
            }
        } catch (Throwable th) {
            gVar.close();
            throw th;
        }
    }

    @Override // O4.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public com.facebook.imagepipeline.memory.g a() {
        return new com.facebook.imagepipeline.memory.g(this.pool, 0, 2, null);
    }

    @Override // O4.i
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.facebook.imagepipeline.memory.g e(int initialCapacity) {
        return new com.facebook.imagepipeline.memory.g(this.pool, initialCapacity);
    }
}
