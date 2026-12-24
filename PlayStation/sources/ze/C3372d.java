package ze;

import java.io.EOFException;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, d2 = {"Lze/d;", "Lze/J;", "<init>", "()V", "Lze/e;", "source", "", "byteCount", "Lqc/E;", "F0", "(Lze/e;J)V", "flush", "Lze/M;", "h", "()Lze/M;", "close", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class C3372d implements J {
    @Override // ze.J
    public void F0(C3373e source, long byteCount) throws EOFException {
        kotlin.jvm.internal.l.g(source, "source");
        source.skip(byteCount);
    }

    @Override // ze.J
    public M h() {
        return M.f50823e;
    }

    @Override // ze.J, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // ze.J, java.io.Flushable
    public void flush() {
    }
}
