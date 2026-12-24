package p192m2;

import G1.InterfaceC0716q;
import p037c1.C;
import p037c1.I;
import p037c1.S;

/* JADX INFO: compiled from: TsDurationReader.java */
/* JADX INFO: loaded from: classes.dex */
final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39828a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f39831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f39833f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f39829b = new I(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f39834g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f39835h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f39836i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f39830c = new C();

    H(int i10) {
        this.f39828a = i10;
    }

    private int a(InterfaceC0716q interfaceC0716q) {
        this.f39830c.R(S.f22452f);
        this.f39831d = true;
        interfaceC0716q.i();
        return 0;
    }

    private int f(InterfaceC0716q interfaceC0716q, G1.I i10, int i11) {
        int iMin = (int) Math.min(this.f39828a, interfaceC0716q.getLength());
        long j10 = 0;
        if (interfaceC0716q.getPosition() != j10) {
            i10.f2722a = j10;
            return 1;
        }
        this.f39830c.Q(iMin);
        interfaceC0716q.i();
        interfaceC0716q.n(this.f39830c.e(), 0, iMin);
        this.f39834g = g(this.f39830c, i11);
        this.f39832e = true;
        return 0;
    }

    private long g(C c10, int i10) {
        int iG = c10.g();
        for (int iF = c10.f(); iF < iG; iF++) {
            if (c10.e()[iF] == 71) {
                long jC = L.c(c10, iF, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(InterfaceC0716q interfaceC0716q, G1.I i10, int i11) {
        long length = interfaceC0716q.getLength();
        int iMin = (int) Math.min(this.f39828a, length);
        long j10 = length - ((long) iMin);
        if (interfaceC0716q.getPosition() != j10) {
            i10.f2722a = j10;
            return 1;
        }
        this.f39830c.Q(iMin);
        interfaceC0716q.i();
        interfaceC0716q.n(this.f39830c.e(), 0, iMin);
        this.f39835h = i(this.f39830c, i11);
        this.f39833f = true;
        return 0;
    }

    private long i(C c10, int i10) {
        int iF = c10.f();
        int iG = c10.g();
        for (int i11 = iG - 188; i11 >= iF; i11--) {
            if (L.b(c10.e(), iF, iG, i11)) {
                long jC = L.c(c10, i11, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f39836i;
    }

    public I c() {
        return this.f39829b;
    }

    public boolean d() {
        return this.f39831d;
    }

    public int e(InterfaceC0716q interfaceC0716q, G1.I i10, int i11) {
        if (i11 <= 0) {
            return a(interfaceC0716q);
        }
        if (!this.f39833f) {
            return h(interfaceC0716q, i10, i11);
        }
        if (this.f39835h == -9223372036854775807L) {
            return a(interfaceC0716q);
        }
        if (!this.f39832e) {
            return f(interfaceC0716q, i10, i11);
        }
        long j10 = this.f39834g;
        if (j10 == -9223372036854775807L) {
            return a(interfaceC0716q);
        }
        this.f39836i = this.f39829b.c(this.f39835h) - this.f39829b.b(j10);
        return a(interfaceC0716q);
    }
}
