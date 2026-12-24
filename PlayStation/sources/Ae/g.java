package Ae;

import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import ze.AbstractC3383o;
import ze.C3373e;
import ze.L;

/* JADX INFO: compiled from: FixedLengthSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"LAe/g;", "Lze/o;", "Lze/L;", "delegate", "", "size", "", "truncate", "<init>", "(Lze/L;JZ)V", "Lze/e;", "newSize", "Lqc/E;", "c", "(Lze/e;J)V", "sink", "byteCount", "x1", "(Lze/e;J)J", "u", "J", "v", "Z", "w", "bytesReceived", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g extends AbstractC3383o {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean truncate;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private long bytesReceived;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(L delegate, long j10, boolean z10) {
        super(delegate);
        l.g(delegate, "delegate");
        this.size = j10;
        this.truncate = z10;
    }

    private final void c(C3373e c3373e, long j10) throws EOFException {
        C3373e c3373e2 = new C3373e();
        c3373e2.v1(c3373e);
        c3373e.F0(c3373e2, j10);
        c3373e2.I();
    }

    @Override // ze.AbstractC3383o, ze.L
    public long x1(C3373e sink, long byteCount) throws IOException {
        l.g(sink, "sink");
        long j10 = this.bytesReceived;
        long j11 = this.size;
        if (j10 > j11) {
            byteCount = 0;
        } else if (this.truncate) {
            long j12 = j11 - j10;
            if (j12 == 0) {
                return -1L;
            }
            byteCount = Math.min(byteCount, j12);
        }
        long jX1 = super.x1(sink, byteCount);
        if (jX1 != -1) {
            this.bytesReceived += jX1;
        }
        long j13 = this.bytesReceived;
        long j14 = this.size;
        if ((j13 >= j14 || jX1 != -1) && j13 <= j14) {
            return jX1;
        }
        if (jX1 > 0 && j13 > j14) {
            c(sink, sink.getSize() - (this.bytesReceived - this.size));
        }
        throw new IOException("expected " + this.size + " bytes but got " + this.bytesReceived);
    }
}
