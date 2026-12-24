package p192m2;

import G1.InterfaceC0716q;
import p037c1.C;
import p037c1.I;
import p037c1.S;

/* JADX INFO: compiled from: PsDurationReader.java */
/* JADX INFO: loaded from: classes.dex */
final class A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f39791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39792e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f39788a = new I(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f39793f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f39794g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f39795h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f39789b = new C();

    A() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(InterfaceC0716q interfaceC0716q) {
        this.f39789b.R(S.f22452f);
        this.f39790c = true;
        interfaceC0716q.i();
        return 0;
    }

    private int f(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    private int h(InterfaceC0716q interfaceC0716q, G1.I i10) {
        int iMin = (int) Math.min(20000L, interfaceC0716q.getLength());
        long j10 = 0;
        if (interfaceC0716q.getPosition() != j10) {
            i10.f2722a = j10;
            return 1;
        }
        this.f39789b.Q(iMin);
        interfaceC0716q.i();
        interfaceC0716q.n(this.f39789b.e(), 0, iMin);
        this.f39793f = i(this.f39789b);
        this.f39791d = true;
        return 0;
    }

    private long i(C c10) {
        int iG = c10.g();
        for (int iF = c10.f(); iF < iG - 3; iF++) {
            if (f(c10.e(), iF) == 442) {
                c10.U(iF + 4);
                long jL = l(c10);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(InterfaceC0716q interfaceC0716q, G1.I i10) {
        long length = interfaceC0716q.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (interfaceC0716q.getPosition() != j10) {
            i10.f2722a = j10;
            return 1;
        }
        this.f39789b.Q(iMin);
        interfaceC0716q.i();
        interfaceC0716q.n(this.f39789b.e(), 0, iMin);
        this.f39794g = k(this.f39789b);
        this.f39792e = true;
        return 0;
    }

    private long k(C c10) {
        int iF = c10.f();
        for (int iG = c10.g() - 4; iG >= iF; iG--) {
            if (f(c10.e(), iG) == 442) {
                c10.U(iG + 4);
                long jL = l(c10);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(C c10) {
        int iF = c10.f();
        if (c10.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c10.l(bArr, 0, 9);
        c10.U(iF);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.f39795h;
    }

    public I d() {
        return this.f39788a;
    }

    public boolean e() {
        return this.f39790c;
    }

    public int g(InterfaceC0716q interfaceC0716q, G1.I i10) {
        if (!this.f39792e) {
            return j(interfaceC0716q, i10);
        }
        if (this.f39794g == -9223372036854775807L) {
            return b(interfaceC0716q);
        }
        if (!this.f39791d) {
            return h(interfaceC0716q, i10);
        }
        long j10 = this.f39793f;
        if (j10 == -9223372036854775807L) {
            return b(interfaceC0716q);
        }
        this.f39795h = this.f39788a.c(this.f39794g) - this.f39788a.b(j10);
        return b(interfaceC0716q);
    }
}
