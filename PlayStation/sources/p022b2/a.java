package p022b2;

import G1.C0717s;
import G1.InterfaceC0716q;
import G1.J;
import G1.K;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: DefaultOggSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f21803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f21805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f21806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f21807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f21808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f21809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f21810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f21811l;

    /* JADX INFO: compiled from: DefaultOggSeeker.java */
    private final class b implements J {
        private b() {
        }

        @Override // G1.J
        public boolean f() {
            return true;
        }

        @Override // G1.J
        public J.a j(long j10) {
            return new J.a(new K(j10, S.t((a.this.f21801b + BigInteger.valueOf(a.this.f21803d.c(j10)).multiply(BigInteger.valueOf(a.this.f21802c - a.this.f21801b)).divide(BigInteger.valueOf(a.this.f21805f)).longValue()) - 30000, a.this.f21801b, a.this.f21802c - 1)));
        }

        @Override // G1.J
        public long l() {
            return a.this.f21803d.b(a.this.f21805f);
        }
    }

    public a(i iVar, long j10, long j11, long j12, long j13, boolean z10) {
        C1774a.a(j10 >= 0 && j11 > j10);
        this.f21803d = iVar;
        this.f21801b = j10;
        this.f21802c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f21805f = j13;
            this.f21804e = 4;
        } else {
            this.f21804e = 0;
        }
        this.f21800a = new f();
    }

    private long i(InterfaceC0716q interfaceC0716q) throws IOException {
        if (this.f21808i == this.f21809j) {
            return -1L;
        }
        long position = interfaceC0716q.getPosition();
        if (!this.f21800a.d(interfaceC0716q, this.f21809j)) {
            long j10 = this.f21808i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f21800a.a(interfaceC0716q, false);
        interfaceC0716q.i();
        long j11 = this.f21807h;
        f fVar = this.f21800a;
        long j12 = fVar.f21830c;
        long j13 = j11 - j12;
        int i10 = fVar.f21835h + fVar.f21836i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f21809j = position;
            this.f21811l = j12;
        } else {
            this.f21808i = interfaceC0716q.getPosition() + ((long) i10);
            this.f21810k = this.f21800a.f21830c;
        }
        long j14 = this.f21809j;
        long j15 = this.f21808i;
        if (j14 - j15 < 100000) {
            this.f21809j = j15;
            return j15;
        }
        long position2 = interfaceC0716q.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f21809j;
        long j17 = this.f21808i;
        return S.t(position2 + ((j13 * (j16 - j17)) / (this.f21811l - this.f21810k)), j17, j16 - 1);
    }

    private void k(InterfaceC0716q interfaceC0716q) throws Z0.J {
        while (true) {
            this.f21800a.c(interfaceC0716q);
            this.f21800a.a(interfaceC0716q, false);
            f fVar = this.f21800a;
            if (fVar.f21830c > this.f21807h) {
                interfaceC0716q.i();
                return;
            } else {
                interfaceC0716q.j(fVar.f21835h + fVar.f21836i);
                this.f21808i = interfaceC0716q.getPosition();
                this.f21810k = this.f21800a.f21830c;
            }
        }
    }

    @Override // p022b2.g
    public long a(InterfaceC0716q interfaceC0716q) throws IOException {
        int i10 = this.f21804e;
        if (i10 == 0) {
            long position = interfaceC0716q.getPosition();
            this.f21806g = position;
            this.f21804e = 1;
            long j10 = this.f21802c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jI = i(interfaceC0716q);
                if (jI != -1) {
                    return jI;
                }
                this.f21804e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(interfaceC0716q);
            this.f21804e = 4;
            return -(this.f21810k + 2);
        }
        this.f21805f = j(interfaceC0716q);
        this.f21804e = 4;
        return this.f21806g;
    }

    @Override // p022b2.g
    public void c(long j10) {
        this.f21807h = S.t(j10, 0L, this.f21805f - 1);
        this.f21804e = 2;
        this.f21808i = this.f21801b;
        this.f21809j = this.f21802c;
        this.f21810k = 0L;
        this.f21811l = this.f21805f;
    }

    @Override // p022b2.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f21805f != 0) {
            return new b();
        }
        return null;
    }

    long j(InterfaceC0716q interfaceC0716q) throws Z0.J, EOFException {
        this.f21800a.b();
        if (!this.f21800a.c(interfaceC0716q)) {
            throw new EOFException();
        }
        this.f21800a.a(interfaceC0716q, false);
        f fVar = this.f21800a;
        interfaceC0716q.j(fVar.f21835h + fVar.f21836i);
        long j10 = this.f21800a.f21830c;
        while (true) {
            f fVar2 = this.f21800a;
            if ((fVar2.f21829b & 4) == 4 || !fVar2.c(interfaceC0716q) || interfaceC0716q.getPosition() >= this.f21802c || !this.f21800a.a(interfaceC0716q, true)) {
                break;
            }
            f fVar3 = this.f21800a;
            if (!C0717s.e(interfaceC0716q, fVar3.f21835h + fVar3.f21836i)) {
                break;
            }
            j10 = this.f21800a.f21830c;
        }
        return j10;
    }
}
