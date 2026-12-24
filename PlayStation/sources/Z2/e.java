package Z2;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import ze.C3373e;
import ze.L;
import ze.M;

/* JADX INFO: compiled from: ByteBufferFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljava/nio/ByteBuffer;", "Lze/L;", "a", "(Ljava/nio/ByteBuffer;)Lze/L;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {
    public static final L a(ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    /* JADX INFO: compiled from: ByteBufferFetcher.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Z2/e$a", "Lze/L;", "Lqc/E;", "close", "()V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lze/M;", "h", "()Lze/M;", "Ljava/nio/ByteBuffer;", "kotlin.jvm.PlatformType", "q", "Ljava/nio/ByteBuffer;", "buffer", "", "u", "I", "len", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements L {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final ByteBuffer buffer;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final int len;

        a(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            this.buffer = byteBufferSlice;
            this.len = byteBufferSlice.capacity();
        }

        @Override // ze.L
        public M h() {
            return M.f50823e;
        }

        @Override // ze.L
        public long x1(C3373e sink, long byteCount) {
            if (this.buffer.position() == this.len) {
                return -1L;
            }
            this.buffer.limit(Lc.g.h((int) (((long) this.buffer.position()) + byteCount), this.len));
            return sink.write(this.buffer);
        }

        @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
