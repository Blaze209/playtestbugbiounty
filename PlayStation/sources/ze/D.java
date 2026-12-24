package ze;

import kotlin.Metadata;

/* JADX INFO: compiled from: PeekSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lze/D;", "Lze/L;", "Lze/g;", "upstream", "<init>", "(Lze/g;)V", "Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "Lze/M;", "h", "()Lze/M;", "Lqc/E;", "close", "()V", "q", "Lze/g;", "u", "Lze/e;", "buffer", "Lze/G;", "v", "Lze/G;", "expectedSegment", "", "w", "I", "expectedPos", "", "x", "Z", "closed", "y", "J", "pos", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class D implements L {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3375g upstream;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final C3373e buffer;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private G expectedSegment;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int expectedPos;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private long pos;

    public D(InterfaceC3375g upstream) {
        kotlin.jvm.internal.l.g(upstream, "upstream");
        this.upstream = upstream;
        C3373e c3373eE = upstream.e();
        this.buffer = c3373eE;
        G g10 = c3373eE.head;
        this.expectedSegment = g10;
        this.expectedPos = g10 != null ? g10.pos : -1;
    }

    @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
    }

    @Override // ze.L
    /* JADX INFO: renamed from: h */
    public M getTimeout() {
        return this.upstream.getTimeout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // ze.L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long x1(ze.C3373e r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L75
            boolean r3 = r8.closed
            if (r3 != 0) goto L6d
            ze.G r3 = r8.expectedSegment
            if (r3 == 0) goto L2b
            ze.e r4 = r8.buffer
            ze.G r4 = r4.head
            if (r3 != r4) goto L23
            int r3 = r8.expectedPos
            kotlin.jvm.internal.l.d(r4)
            int r4 = r4.pos
            if (r3 != r4) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            ze.g r0 = r8.upstream
            long r1 = r8.pos
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.Q0(r1)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            ze.G r0 = r8.expectedSegment
            if (r0 != 0) goto L51
            ze.e r0 = r8.buffer
            ze.G r0 = r0.head
            if (r0 == 0) goto L51
            r8.expectedSegment = r0
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.pos
            r8.expectedPos = r0
        L51:
            ze.e r0 = r8.buffer
            long r0 = r0.getSize()
            long r2 = r8.pos
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            ze.e r2 = r8.buffer
            long r4 = r8.pos
            r3 = r9
            r6 = r10
            r2.e0(r3, r4, r6)
            long r0 = r8.pos
            long r0 = r0 + r10
            r8.pos = r0
            return r10
        L6d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L75:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.D.x1(ze.e, long):long");
    }
}
