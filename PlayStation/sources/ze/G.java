package ze;

import java.util.Arrays;
import kotlin.Metadata;
import p277rc.C3175i;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0018B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006#"}, d2 = {"Lze/G;", "", "<init>", "()V", "", "data", "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", "d", "()Lze/G;", "f", "b", "segment", "c", "(Lze/G;)Lze/G;", "byteCount", "e", "(I)Lze/G;", "Lqc/E;", "a", "sink", "g", "(Lze/G;I)V", "[B", "I", "Z", "Lze/G;", "next", "prev", "h", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final byte[] data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int pos;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int limit;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean shared;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean owner;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public G next;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public G prev;

    public G() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void a() {
        int i10;
        G g10 = this.prev;
        if (g10 == this) {
            throw new IllegalStateException("cannot compact");
        }
        kotlin.jvm.internal.l.d(g10);
        if (g10.owner) {
            int i11 = this.limit - this.pos;
            G g11 = this.prev;
            kotlin.jvm.internal.l.d(g11);
            int i12 = 8192 - g11.limit;
            G g12 = this.prev;
            kotlin.jvm.internal.l.d(g12);
            if (g12.shared) {
                i10 = 0;
            } else {
                G g13 = this.prev;
                kotlin.jvm.internal.l.d(g13);
                i10 = g13.pos;
            }
            if (i11 > i12 + i10) {
                return;
            }
            G g14 = this.prev;
            kotlin.jvm.internal.l.d(g14);
            g(g14, i11);
            b();
            H.b(this);
        }
    }

    public final G b() {
        G g10 = this.next;
        if (g10 == this) {
            g10 = null;
        }
        G g11 = this.prev;
        kotlin.jvm.internal.l.d(g11);
        g11.next = this.next;
        G g12 = this.next;
        kotlin.jvm.internal.l.d(g12);
        g12.prev = this.prev;
        this.next = null;
        this.prev = null;
        return g10;
    }

    public final G c(G segment) {
        kotlin.jvm.internal.l.g(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        G g10 = this.next;
        kotlin.jvm.internal.l.d(g10);
        g10.prev = segment;
        this.next = segment;
        return segment;
    }

    public final G d() {
        this.shared = true;
        return new G(this.data, this.pos, this.limit, true, false);
    }

    public final G e(int byteCount) {
        G gC;
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (byteCount >= 1024) {
            gC = d();
        } else {
            gC = H.c();
            byte[] bArr = this.data;
            byte[] bArr2 = gC.data;
            int i10 = this.pos;
            C3175i.j(bArr, bArr2, 0, i10, i10 + byteCount, 2, null);
        }
        gC.limit = gC.pos + byteCount;
        this.pos += byteCount;
        G g10 = this.prev;
        kotlin.jvm.internal.l.d(g10);
        g10.c(gC);
        return gC;
    }

    public final G f() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
        return new G(bArrCopyOf, this.pos, this.limit, false, true);
    }

    public final void g(G sink, int byteCount) {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i10 = sink.limit;
        if (i10 + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i11 = sink.pos;
            if ((i10 + byteCount) - i11 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            C3175i.j(bArr, bArr, 0, i11, i10, 2, null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i12 = sink.limit;
        int i13 = this.pos;
        C3175i.f(bArr2, bArr3, i12, i13, i13 + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }

    public G(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        kotlin.jvm.internal.l.g(data, "data");
        this.data = data;
        this.pos = i10;
        this.limit = i11;
        this.shared = z10;
        this.owner = z11;
    }
}
