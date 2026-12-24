package ze;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;

/* JADX INFO: compiled from: GzipSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0007R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0002\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u00060%j\u0002`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00102\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lze/q;", "Lze/L;", "source", "<init>", "(Lze/L;)V", "Lqc/E;", "c", "()V", "p", "Lze/e;", "buffer", "", "offset", "byteCount", "t", "(Lze/e;JJ)V", "", "name", "", "expected", "actual", "b", "(Ljava/lang/String;II)V", "sink", "x1", "(Lze/e;J)J", "Lze/M;", "h", "()Lze/M;", "close", "", "q", "B", "section", "Lze/F;", "u", "Lze/F;", "Ljava/util/zip/Inflater;", "Lokio/Inflater;", "v", "Ljava/util/zip/Inflater;", "inflater", "Lze/r;", "w", "Lze/r;", "inflaterSource", "Ljava/util/zip/CRC32;", "Lokio/internal/CRC32;", "x", "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class q implements L {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private byte section;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final buffer source;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Inflater inflater;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final r inflaterSource;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final CRC32 crc;

    public q(L source) {
        kotlin.jvm.internal.l.g(source, "source");
        buffer bufferVar = new buffer(source);
        this.source = bufferVar;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new r((InterfaceC3375g) bufferVar, inflater);
        this.crc = new CRC32();
    }

    private final void b(String name, int expected, int actual) throws IOException {
        if (actual == expected) {
            return;
        }
        throw new IOException(name + ": actual 0x" + Zd.l.k0(C3370b.l(actual), 8, '0') + " != expected 0x" + Zd.l.k0(C3370b.l(expected), 8, '0'));
    }

    private final void c() throws IOException {
        this.source.A1(10L);
        byte bM0 = this.source.bufferField.m0(3L);
        boolean z10 = ((bM0 >> 1) & 1) == 1;
        if (z10) {
            t(this.source.bufferField, 0L, 10L);
        }
        b("ID1ID2", 8075, this.source.readShort());
        this.source.skip(8L);
        if (((bM0 >> 2) & 1) == 1) {
            this.source.A1(2L);
            if (z10) {
                t(this.source.bufferField, 0L, 2L);
            }
            long jO1 = this.source.bufferField.o1() & 65535;
            this.source.A1(jO1);
            if (z10) {
                t(this.source.bufferField, 0L, jO1);
            }
            this.source.skip(jO1);
        }
        if (((bM0 >> 3) & 1) == 1) {
            long jB = this.source.b((byte) 0);
            if (jB == -1) {
                throw new EOFException();
            }
            if (z10) {
                t(this.source.bufferField, 0L, jB + 1);
            }
            this.source.skip(jB + 1);
        }
        if (((bM0 >> 4) & 1) == 1) {
            long jB2 = this.source.b((byte) 0);
            if (jB2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                t(this.source.bufferField, 0L, jB2 + 1);
            }
            this.source.skip(jB2 + 1);
        }
        if (z10) {
            b("FHCRC", this.source.o1(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }

    private final void p() throws IOException {
        b("CRC", this.source.c1(), (int) this.crc.getValue());
        b("ISIZE", this.source.c1(), (int) this.inflater.getBytesWritten());
    }

    private final void t(C3373e buffer, long offset, long byteCount) {
        G g10 = buffer.head;
        kotlin.jvm.internal.l.d(g10);
        while (true) {
            int i10 = g10.limit;
            int i11 = g10.pos;
            if (offset < i10 - i11) {
                break;
            }
            offset -= (long) (i10 - i11);
            g10 = g10.next;
            kotlin.jvm.internal.l.d(g10);
        }
        while (byteCount > 0) {
            int i12 = (int) (((long) g10.pos) + offset);
            int iMin = (int) Math.min(g10.limit - i12, byteCount);
            this.crc.update(g10.data, i12, iMin);
            byteCount -= (long) iMin;
            g10 = g10.next;
            kotlin.jvm.internal.l.d(g10);
            offset = 0;
        }
    }

    @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.inflaterSource.close();
    }

    @Override // ze.L
    /* JADX INFO: renamed from: h */
    public M getTimeout() {
        return this.source.getTimeout();
    }

    @Override // ze.L
    public long x1(C3373e sink, long byteCount) throws IOException {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (this.section == 0) {
            c();
            this.section = (byte) 1;
        }
        if (this.section == 1) {
            long size = sink.getSize();
            long jX1 = this.inflaterSource.x1(sink, byteCount);
            if (jX1 != -1) {
                t(sink, size, jX1);
                return jX1;
            }
            this.section = (byte) 2;
        }
        if (this.section == 2) {
            p();
            this.section = (byte) 3;
            if (!this.source.X()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
