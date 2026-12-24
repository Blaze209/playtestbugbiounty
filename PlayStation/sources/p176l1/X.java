package p176l1;

import java.nio.ByteBuffer;
import p004a1.b;
import p004a1.d;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: SilenceSkippingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public final class X extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f38874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final short f38875j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f38876k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f38877l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f38878m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38879n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f38880o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f38881p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f38882q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f38883r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f38884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f38885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f38886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f38887v;

    public X() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    private void A(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        C1774a.a(this.f38886u >= i10);
        if (i11 == 2) {
            int i12 = this.f38885t;
            int i13 = this.f38886u;
            int i14 = i12 + i13;
            byte[] bArr = this.f38884s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, (i12 + i13) - i10, this.f38887v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f38887v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f38887v, 0, i15);
                    System.arraycopy(this.f38884s, 0, this.f38887v, i15, length);
                }
            }
        } else {
            int i16 = this.f38885t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f38884s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f38887v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f38887v, 0, length2);
                System.arraycopy(this.f38884s, 0, this.f38887v, length2, i10 - length2);
            }
        }
        C1774a.b(i10 % this.f38879n == 0, "sizeToOutput is not aligned to frame size: " + i10);
        C1774a.h(this.f38885t < this.f38884s.length);
        y(this.f38887v, i10, i11);
    }

    private void B(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f38884s.length));
        int iS = s(byteBuffer);
        if (iS == byteBuffer.position()) {
            this.f38881p = 1;
        } else {
            byteBuffer.limit(Math.min(iS, byteBuffer.capacity()));
            x(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void C(byte[] bArr, int i10, int i11) {
        if (i11 >= 32767) {
            bArr[i10] = -1;
            bArr[i10 + 1] = 127;
        } else if (i11 <= -32768) {
            bArr[i10] = 0;
            bArr[i10 + 1] = -128;
        } else {
            bArr[i10] = (byte) (i11 & 255);
            bArr[i10 + 1] = (byte) (i11 >> 8);
        }
    }

    private void E(ByteBuffer byteBuffer) {
        int length;
        int i10;
        C1774a.h(this.f38885t < this.f38884s.length);
        int iLimit = byteBuffer.limit();
        int iT = t(byteBuffer);
        int iPosition = iT - byteBuffer.position();
        int i11 = this.f38885t;
        int i12 = this.f38886u;
        int i13 = i11 + i12;
        byte[] bArr = this.f38884s;
        if (i13 < bArr.length) {
            length = bArr.length - (i12 + i11);
            i10 = i11 + i12;
        } else {
            int length2 = i12 - (bArr.length - i11);
            length = i11 - length2;
            i10 = length2;
        }
        boolean z10 = iT < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f38884s, i10, iMin);
        int i14 = this.f38886u + iMin;
        this.f38886u = i14;
        C1774a.h(i14 <= this.f38884s.length);
        boolean z11 = z10 && iPosition < length;
        z(z11);
        if (z11) {
            this.f38881p = 0;
            this.f38883r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int F(byte b10, byte b11) {
        return (b10 << 8) | (b11 & 255);
    }

    private int m(float f10) {
        return n((int) f10);
    }

    private int n(int i10) {
        int i11 = this.f38879n;
        return (i10 / i11) * i11;
    }

    private int o(int i10, int i11) {
        int i12 = this.f38876k;
        return i12 + ((((100 - i12) * (i10 * 1000)) / i11) / 1000);
    }

    private int p(int i10, int i11) {
        return (((this.f38876k - 100) * ((i10 * 1000) / i11)) / 1000) + 100;
    }

    private int q(int i10) {
        int iR = ((r(this.f38878m) - this.f38883r) * this.f38879n) - (this.f38884s.length / 2);
        C1774a.h(iR >= 0);
        return m(Math.min((i10 * this.f38874i) + 0.5f, iR));
    }

    private int r(long j10) {
        return (int) ((j10 * ((long) this.f13019b.f13014a)) / 1000000);
    }

    private int s(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (v(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i10 = this.f38879n;
                return ((iLimit / i10) * i10) + i10;
            }
        }
        return byteBuffer.position();
    }

    private int t(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (v(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i10 = this.f38879n;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    private boolean v(byte b10, byte b11) {
        return Math.abs(F(b10, b11)) > this.f38875j;
    }

    private void w(byte[] bArr, int i10, int i11) {
        if (i11 == 3) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12 += 2) {
            C(bArr, i12, (F(bArr[i12 + 1], bArr[i12]) * (i11 == 0 ? p(i12, i10 - 1) : i11 == 2 ? o(i12, i10 - 1) : this.f38876k)) / 100);
        }
    }

    private void x(ByteBuffer byteBuffer) {
        l(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void y(byte[] bArr, int i10, int i11) {
        C1774a.b(i10 % this.f38879n == 0, "byteOutput size is not aligned to frame size " + i10);
        w(bArr, i10, i11);
        l(i10).put(bArr, 0, i10).flip();
    }

    private void z(boolean z10) {
        int length;
        int iQ;
        int i10 = this.f38886u;
        byte[] bArr = this.f38884s;
        if (i10 == bArr.length || z10) {
            if (this.f38883r == 0) {
                if (z10) {
                    A(i10, 3);
                    length = i10;
                } else {
                    C1774a.h(i10 >= bArr.length / 2);
                    length = this.f38884s.length / 2;
                    A(length, 0);
                }
                iQ = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iQ2 = q(length2) + (this.f38884s.length / 2);
                A(iQ2, 2);
                iQ = iQ2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iQ = q(length);
                A(iQ, 1);
            }
            C1774a.i(length % this.f38879n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            C1774a.h(i10 >= iQ);
            this.f38886u -= length;
            int i11 = this.f38885t + length;
            this.f38885t = i11;
            this.f38885t = i11 % this.f38884s.length;
            int i12 = this.f38883r;
            int i13 = this.f38879n;
            this.f38883r = i12 + (iQ / i13);
            this.f38882q += (long) ((length - iQ) / i13);
        }
    }

    public void D(boolean z10) {
        this.f38880o = z10;
    }

    @Override // p004a1.d
    protected b.a b(b.a aVar) throws b.C0179b {
        if (aVar.f13016c == 2) {
            return aVar.f13014a == -1 ? b.a.f13013e : aVar;
        }
        throw new b.C0179b(aVar);
    }

    @Override // p004a1.d, p004a1.b
    public boolean c() {
        return super.c() && this.f38880o;
    }

    @Override // p004a1.b
    public void e(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i10 = this.f38881p;
            if (i10 == 0) {
                B(byteBuffer);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                E(byteBuffer);
            }
        }
    }

    @Override // p004a1.d
    public void i() {
        if (c()) {
            this.f38879n = this.f13019b.f13015b * 2;
            int iN = n(r(this.f38877l) / 2) * 2;
            if (this.f38884s.length != iN) {
                this.f38884s = new byte[iN];
                this.f38887v = new byte[iN];
            }
        }
        this.f38881p = 0;
        this.f38882q = 0L;
        this.f38883r = 0;
        this.f38885t = 0;
        this.f38886u = 0;
    }

    @Override // p004a1.d
    public void j() {
        if (this.f38886u > 0) {
            z(true);
            this.f38883r = 0;
        }
    }

    @Override // p004a1.d
    public void k() {
        this.f38880o = false;
        byte[] bArr = S.f22452f;
        this.f38884s = bArr;
        this.f38887v = bArr;
    }

    public long u() {
        return this.f38882q;
    }

    public X(long j10, float f10, long j11, int i10, short s10) {
        boolean z10 = false;
        this.f38883r = 0;
        this.f38885t = 0;
        this.f38886u = 0;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        C1774a.a(z10);
        this.f38877l = j10;
        this.f38874i = f10;
        this.f38878m = j11;
        this.f38876k = i10;
        this.f38875j = s10;
        byte[] bArr = S.f22452f;
        this.f38884s = bArr;
        this.f38887v = bArr;
    }
}
