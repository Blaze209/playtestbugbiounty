package ze;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.F, reason: from toString */
/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\n\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\t\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u0002002\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000200H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002002\u0006\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u00102J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020;H\u0016¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\u001eH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001eH\u0016¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010CJ\u000f\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bE\u0010CJ\u000f\u0010F\u001a\u00020\nH\u0016¢\u0006\u0004\bF\u0010CJ\u0017\u0010G\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010\u0013J\u0017\u0010H\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u0016H\u0016¢\u0006\u0004\bH\u0010IJ'\u0010L\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\n2\u0006\u0010K\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u0019H\u0016¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u0019H\u0016¢\u0006\u0004\bT\u0010PJ\u001f\u0010U\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010RJ\u001f\u0010W\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u0019H\u0016¢\u0006\u0004\bW\u0010XJ/\u0010Z\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u00192\u0006\u0010Y\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\u001eH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u000eH\u0016¢\u0006\u0004\ba\u0010\u0010J\u000f\u0010b\u001a\u00020\u0011H\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u000200H\u0016¢\u0006\u0004\bg\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010jR\u0016\u0010n\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001b\u0010q\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\bp\u0010c\u001a\u0004\bo\u0010\b¨\u0006r"}, d2 = {"Lze/F;", "Lze/g;", "Lze/L;", "source", "<init>", "(Lze/L;)V", "Lze/e;", "B", "()Lze/e;", "sink", "", "byteCount", "x1", "(Lze/e;J)J", "", "X", "()Z", "Lqc/E;", "A1", "(J)V", "Q0", "(J)Z", "", "readByte", "()B", "Lze/h;", "C", "(J)Lze/h;", "Lze/A;", "options", "", "p1", "(Lze/A;)I", "", "W", "()[B", "e1", "(J)[B", "readFully", "([B)V", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "N", "(Lze/e;J)V", "Lze/J;", "R0", "(Lze/J;)J", "", "u", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "E0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "a1", "()Ljava/lang/String;", "limit", "l0", "", "readShort", "()S", "o1", "readInt", "()I", "c1", "readLong", "()J", "r1", "h0", "F1", "skip", "b", "(B)J", "fromIndex", "toIndex", "f0", "(BJJ)J", "bytes", "R", "(Lze/h;)J", "c", "(Lze/h;J)J", "targetBytes", "c0", "p", "offset", "W0", "(JLze/h;)Z", "bytesOffset", "t", "(JLze/h;II)Z", "peek", "()Lze/g;", "Ljava/io/InputStream;", "H1", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "Lze/M;", "h", "()Lze/M;", "toString", "q", "Lze/L;", "Lze/e;", "bufferField", "v", "Z", "closed", "e", "getBuffer$annotations", "buffer", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class buffer implements InterfaceC3375g {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final L source;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final C3373e bufferField;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public boolean closed;

    public buffer(L source) {
        kotlin.jvm.internal.l.g(source, "source");
        this.source = source;
        this.bufferField = new C3373e();
    }

    @Override // ze.InterfaceC3375g
    public void A1(long byteCount) throws EOFException {
        if (!Q0(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // ze.InterfaceC3375g
    /* JADX INFO: renamed from: B, reason: from getter */
    public C3373e getBufferField() {
        return this.bufferField;
    }

    @Override // ze.InterfaceC3375g
    public C3376h C(long byteCount) throws EOFException {
        A1(byteCount);
        return this.bufferField.C(byteCount);
    }

    @Override // ze.InterfaceC3375g
    public String E0(Charset charset) {
        kotlin.jvm.internal.l.g(charset, "charset");
        this.bufferField.v1(this.source);
        return this.bufferField.E0(charset);
    }

    @Override // ze.InterfaceC3375g
    public long F1() throws EOFException {
        A1(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!Q0(i11)) {
                break;
            }
            byte bM0 = this.bufferField.m0(i10);
            if ((bM0 < 48 || bM0 > 57) && ((bM0 < 97 || bM0 > 102) && (bM0 < 65 || bM0 > 70))) {
                if (i10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bM0, Zd.a.a(16));
                kotlin.jvm.internal.l.f(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i10 = i11;
        }
        return this.bufferField.F1();
    }

    @Override // ze.InterfaceC3375g
    public InputStream H1() {
        return new a();
    }

    @Override // ze.InterfaceC3375g
    public void N(C3373e sink, long byteCount) throws EOFException {
        kotlin.jvm.internal.l.g(sink, "sink");
        try {
            A1(byteCount);
            this.bufferField.N(sink, byteCount);
        } catch (EOFException e10) {
            sink.v1(this.bufferField);
            throw e10;
        }
    }

    @Override // ze.InterfaceC3375g
    public boolean Q0(long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (this.bufferField.getSize() < byteCount) {
            if (this.source.x1(this.bufferField, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // ze.InterfaceC3375g
    public long R(C3376h bytes) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        return c(bytes, 0L);
    }

    @Override // ze.InterfaceC3375g
    public long R0(J sink) {
        kotlin.jvm.internal.l.g(sink, "sink");
        long j10 = 0;
        while (this.source.x1(this.bufferField, 8192L) != -1) {
            long jT = this.bufferField.T();
            if (jT > 0) {
                j10 += jT;
                sink.F0(this.bufferField, jT);
            }
        }
        if (this.bufferField.getSize() <= 0) {
            return j10;
        }
        long size = j10 + this.bufferField.getSize();
        C3373e c3373e = this.bufferField;
        sink.F0(c3373e, c3373e.getSize());
        return size;
    }

    @Override // ze.InterfaceC3375g
    public byte[] W() {
        this.bufferField.v1(this.source);
        return this.bufferField.W();
    }

    @Override // ze.InterfaceC3375g
    public boolean W0(long offset, C3376h bytes) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        return t(offset, bytes, 0, bytes.I());
    }

    @Override // ze.InterfaceC3375g
    public boolean X() {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.bufferField.X() && this.source.x1(this.bufferField, 8192L) == -1;
    }

    @Override // ze.InterfaceC3375g
    public String a1() {
        return l0(Long.MAX_VALUE);
    }

    public long b(byte b10) {
        return f0(b10, 0L, Long.MAX_VALUE);
    }

    public long c(C3376h bytes, long fromIndex) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jV0 = this.bufferField.v0(bytes, fromIndex);
            if (jV0 != -1) {
                return jV0;
            }
            long size = this.bufferField.getSize();
            if (this.source.x1(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, (size - ((long) bytes.I())) + 1);
        }
    }

    @Override // ze.InterfaceC3375g
    public long c0(C3376h targetBytes) {
        kotlin.jvm.internal.l.g(targetBytes, "targetBytes");
        return p(targetBytes, 0L);
    }

    @Override // ze.InterfaceC3375g
    public int c1() throws EOFException {
        A1(4L);
        return this.bufferField.c1();
    }

    @Override // ze.L, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.I();
    }

    @Override // ze.InterfaceC3375g
    public C3373e e() {
        return this.bufferField;
    }

    @Override // ze.InterfaceC3375g
    public byte[] e1(long byteCount) throws EOFException {
        A1(byteCount);
        return this.bufferField.e1(byteCount);
    }

    @Override // ze.InterfaceC3375g
    public long f0(byte b10, long fromIndex, long toIndex) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        while (fromIndex < toIndex) {
            long jF0 = this.bufferField.f0(b10, fromIndex, toIndex);
            if (jF0 != -1) {
                return jF0;
            }
            long size = this.bufferField.getSize();
            if (size >= toIndex || this.source.x1(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
        return -1L;
    }

    @Override // ze.L
    /* JADX INFO: renamed from: h */
    public M getTimeout() {
        return this.source.getTimeout();
    }

    @Override // ze.InterfaceC3375g
    public long h0() throws EOFException {
        A1(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!Q0(j11)) {
                break;
            }
            byte bM0 = this.bufferField.m0(j10);
            if ((bM0 < 48 || bM0 > 57) && !(j10 == 0 && bM0 == 45)) {
                if (j10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bM0, Zd.a.a(16));
                kotlin.jvm.internal.l.f(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            j10 = j11;
        }
        return this.bufferField.h0();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // ze.InterfaceC3375g
    public String l0(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j10 = limit == Long.MAX_VALUE ? Long.MAX_VALUE : limit + 1;
        long jF0 = f0((byte) 10, 0L, j10);
        if (jF0 != -1) {
            return Ae.a.d(this.bufferField, jF0);
        }
        if (j10 < Long.MAX_VALUE && Q0(j10) && this.bufferField.m0(j10 - 1) == 13 && Q0(1 + j10) && this.bufferField.m0(j10) == 10) {
            return Ae.a.d(this.bufferField, j10);
        }
        C3373e c3373e = new C3373e();
        C3373e c3373e2 = this.bufferField;
        c3373e2.e0(c3373e, 0L, Math.min(32, c3373e2.getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.bufferField.getSize(), limit) + " content=" + c3373e.b1().p() + (char) 8230);
    }

    @Override // ze.InterfaceC3375g
    public short o1() throws EOFException {
        A1(2L);
        return this.bufferField.o1();
    }

    public long p(C3376h targetBytes, long fromIndex) {
        kotlin.jvm.internal.l.g(targetBytes, "targetBytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jB0 = this.bufferField.B0(targetBytes, fromIndex);
            if (jB0 != -1) {
                return jB0;
            }
            long size = this.bufferField.getSize();
            if (this.source.x1(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
    }

    @Override // ze.InterfaceC3375g
    public int p1(A options) throws EOFException {
        kotlin.jvm.internal.l.g(options, "options");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        do {
            int iE = Ae.a.e(this.bufferField, options, true);
            if (iE != -2) {
                if (iE == -1) {
                    break;
                }
                this.bufferField.skip(options.getByteStrings()[iE].I());
                return iE;
            }
        } while (this.source.x1(this.bufferField, 8192L) != -1);
        return -1;
    }

    @Override // ze.InterfaceC3375g
    public InterfaceC3375g peek() {
        return w.d(new D(this));
    }

    @Override // ze.InterfaceC3375g
    public long r1() throws EOFException {
        A1(8L);
        return this.bufferField.r1();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (this.bufferField.getSize() == 0 && this.source.x1(this.bufferField, 8192L) == -1) {
            return -1;
        }
        return this.bufferField.read(sink);
    }

    @Override // ze.InterfaceC3375g
    public byte readByte() throws EOFException {
        A1(1L);
        return this.bufferField.readByte();
    }

    @Override // ze.InterfaceC3375g
    public void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.l.g(sink, "sink");
        try {
            A1(sink.length);
            this.bufferField.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.bufferField.getSize() > 0) {
                C3373e c3373e = this.bufferField;
                int iT0 = c3373e.T0(sink, i10, (int) c3373e.getSize());
                if (iT0 == -1) {
                    throw new AssertionError();
                }
                i10 += iT0;
            }
            throw e10;
        }
    }

    @Override // ze.InterfaceC3375g
    public int readInt() throws EOFException {
        A1(4L);
        return this.bufferField.readInt();
    }

    @Override // ze.InterfaceC3375g
    public long readLong() throws EOFException {
        A1(8L);
        return this.bufferField.readLong();
    }

    @Override // ze.InterfaceC3375g
    public short readShort() throws EOFException {
        A1(2L);
        return this.bufferField.readShort();
    }

    @Override // ze.InterfaceC3375g
    public void skip(long byteCount) throws EOFException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (byteCount > 0) {
            if (this.bufferField.getSize() == 0 && this.source.x1(this.bufferField, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.bufferField.getSize());
            this.bufferField.skip(jMin);
            byteCount -= jMin;
        }
    }

    public boolean t(long offset, C3376h bytes, int bytesOffset, int byteCount) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || bytes.I() - bytesOffset < byteCount) {
            return false;
        }
        for (int i10 = 0; i10 < byteCount; i10++) {
            long j10 = ((long) i10) + offset;
            if (!Q0(1 + j10) || this.bufferField.m0(j10) != bytes.k(bytesOffset + i10)) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "buffer(" + this.source + ')';
    }

    @Override // ze.InterfaceC3375g
    public String u(long byteCount) throws EOFException {
        A1(byteCount);
        return this.bufferField.u(byteCount);
    }

    @Override // ze.L
    public long x1(C3373e sink, long byteCount) {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.bufferField.getSize() == 0) {
            if (byteCount == 0) {
                return 0L;
            }
            if (this.source.x1(this.bufferField, 8192L) == -1) {
                return -1L;
            }
        }
        return this.bufferField.x1(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    /* JADX INFO: renamed from: ze.F$a */
    /* JADX INFO: compiled from: RealBufferedSource.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"ze/F$a", "Ljava/io/InputStream;", "", "read", "()I", "", "data", "offset", "byteCount", "([BII)I", "available", "Lqc/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            return (int) Math.min(bufferVar.bufferField.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            buffer.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            if (bufferVar.bufferField.getSize() == 0) {
                buffer bufferVar2 = buffer.this;
                if (bufferVar2.source.x1(bufferVar2.bufferField, 8192L) == -1) {
                    return -1;
                }
            }
            return buffer.this.bufferField.readByte() & 255;
        }

        public String toString() {
            return buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int offset, int byteCount) throws IOException {
            kotlin.jvm.internal.l.g(data, "data");
            if (!buffer.this.closed) {
                C3370b.b(data.length, offset, byteCount);
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.x1(bufferVar.bufferField, 8192L) == -1) {
                        return -1;
                    }
                }
                return buffer.this.bufferField.T0(data, offset, byteCount);
            }
            throw new IOException("closed");
        }
    }
}
