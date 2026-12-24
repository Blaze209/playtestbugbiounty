package p044c8;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InputStream f22659q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private T0 f22660u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final byte[] f22661v = new byte[8];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final V0 f22662w = V0.a();

    public U0(InputStream inputStream) {
        this.f22659q = inputStream;
    }

    private final long S() throws IOException {
        if (this.f22660u.a() < 24) {
            long jA = this.f22660u.a();
            this.f22660u = null;
            return jA;
        }
        if (this.f22660u.a() == 24) {
            int i10 = this.f22659q.read();
            if (i10 == -1) {
                throw new EOFException();
            }
            this.f22660u = null;
            return ((long) i10) & 255;
        }
        if (this.f22660u.a() == 25) {
            e0(this.f22661v, 2);
            byte[] bArr = this.f22661v;
            return ((((long) bArr[0]) & 255) << 8) | (((long) bArr[1]) & 255);
        }
        if (this.f22660u.a() == 26) {
            e0(this.f22661v, 4);
            byte[] bArr2 = this.f22661v;
            long j10 = bArr2[0];
            long j11 = bArr2[1];
            return (((long) bArr2[3]) & 255) | ((j11 & 255) << 16) | ((j10 & 255) << 24) | ((bArr2[2] & 255) << 8);
        }
        if (this.f22660u.a() != 27) {
            throw new IOException(String.format("invalid additional information %s for major type %s", Byte.valueOf(this.f22660u.a()), Integer.valueOf(this.f22660u.c())));
        }
        e0(this.f22661v, 8);
        byte[] bArr3 = this.f22661v;
        long j12 = bArr3[0];
        long j13 = bArr3[1];
        long j14 = bArr3[2];
        long j15 = bArr3[3];
        long j16 = bArr3[4];
        long j17 = bArr3[5];
        long j18 = j14 & 255;
        long j19 = (j13 & 255) << 48;
        return (((long) bArr3[7]) & 255) | ((((long) bArr3[6]) & 255) << 8) | j19 | ((j12 & 255) << 56) | (j18 << 40) | ((j15 & 255) << 32) | ((j16 & 255) << 24) | ((j17 & 255) << 16);
    }

    private final void T() throws IOException {
        t();
        if (this.f22660u.a() == 31) {
            throw new IllegalStateException(String.format("expected definite length but found %s", Byte.valueOf(this.f22660u.a())));
        }
    }

    private final void b0(byte b10) throws IOException {
        t();
        if (this.f22660u.b() != b10) {
            throw new IllegalStateException(String.format("expected major type %s but found %s", Integer.valueOf((b10 >> 5) & 7), Integer.valueOf(this.f22660u.c())));
        }
    }

    private final void e0(byte[] bArr, int i10) throws IOException {
        int i11 = 0;
        while (i11 != i10) {
            int i12 = this.f22659q.read(bArr, i11, i10 - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
        this.f22660u = null;
    }

    private final byte[] i0() throws IOException {
        T();
        long jS = S();
        if (jS < 0 || jS > 2147483647L) {
            throw new UnsupportedOperationException(String.format("the maximum supported byte/text string length is %s bytes", Integer.MAX_VALUE));
        }
        if (this.f22659q.available() < jS) {
            throw new EOFException();
        }
        int i10 = (int) jS;
        byte[] bArr = new byte[i10];
        e0(bArr, i10);
        return bArr;
    }

    public final String A() throws IOException {
        b0((byte) 96);
        return new String(i0(), StandardCharsets.UTF_8);
    }

    public final boolean D() throws IOException {
        b0((byte) -32);
        if (this.f22660u.a() > 24) {
            throw new IllegalStateException("expected simple value");
        }
        int iS = (int) S();
        if (iS == 20) {
            return false;
        }
        if (iS == 21) {
            return true;
        }
        throw new IllegalStateException(String.format("expected FALSE or TRUE", new Object[0]));
    }

    public final byte[] I() throws IOException {
        b0((byte) 64);
        return i0();
    }

    public final long b() throws IOException {
        b0((byte) -128);
        T();
        long jS = S();
        if (jS < 0) {
            throw new UnsupportedOperationException(String.format("the maximum supported array length is %s", Long.MAX_VALUE));
        }
        if (jS > 0) {
            this.f22662w.g(jS);
        }
        return jS;
    }

    public final long c() throws IOException {
        boolean z10;
        t();
        if (this.f22660u.b() == 0) {
            z10 = true;
        } else {
            if (this.f22660u.b() != 32) {
                throw new IllegalStateException(String.format("expected major type 0 or 1 but found %s", Integer.valueOf(this.f22660u.c())));
            }
            z10 = false;
        }
        long jS = S();
        if (jS >= 0) {
            return z10 ? jS : ~jS;
        }
        throw new UnsupportedOperationException(String.format("the maximum supported unsigned/negative integer is %s", Long.MAX_VALUE));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f22659q.close();
        this.f22662w.b();
    }

    public final long p() throws IOException {
        b0((byte) -96);
        T();
        long jS = S();
        if (jS < 0 || jS > 4611686018427387903L) {
            throw new UnsupportedOperationException("the maximum supported map length is 4611686018427387903L");
        }
        if (jS > 0) {
            this.f22662w.g(jS + jS);
        }
        return jS;
    }

    public final T0 t() throws IOException {
        if (this.f22660u == null) {
            int i10 = this.f22659q.read();
            if (i10 == -1) {
                this.f22662w.b();
                return null;
            }
            T0 t10 = new T0(i10);
            this.f22660u = t10;
            byte b10 = t10.b();
            if (b10 == -128 || b10 == -96 || b10 == -64) {
                this.f22662w.d();
                this.f22662w.f();
            } else {
                if (b10 != -32) {
                    if (b10 != 0 && b10 != 32) {
                        if (b10 == 64) {
                            this.f22662w.e(-1L);
                        } else {
                            if (b10 != 96) {
                                throw new IllegalStateException(String.format("invalid major type: %s", Integer.valueOf(this.f22660u.c())));
                            }
                            this.f22662w.e(-2L);
                        }
                    }
                    this.f22662w.f();
                } else if (this.f22660u.a() == 31) {
                    this.f22662w.c();
                }
                this.f22662w.d();
                this.f22662w.f();
            }
        }
        return this.f22660u;
    }
}
