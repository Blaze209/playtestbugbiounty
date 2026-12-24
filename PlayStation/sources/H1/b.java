package H1;

import G1.C0707h;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.O;
import G1.r;
import G1.u;
import Z0.C1276u;
import java.io.EOFException;
import java.util.Arrays;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: AmrExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0715p {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f3459r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f3462u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f3473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f3474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private O f3475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private J f3476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f3457p = new u() { // from class: H1.a
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return b.o();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f3458q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f3460s = S.C0("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f3461t = S.C0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f3459r = iArr;
        f3462u = iArr[8];
    }

    public b() {
        this(0);
    }

    private void e() {
        C1774a.j(this.f3475m);
        S.l(this.f3474l);
    }

    private static int f(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private J j(long j10, boolean z10) {
        return new C0707h(j10, this.f3470h, f(this.f3471i, 20000L), this.f3471i, z10);
    }

    private int k(int i10) throws Z0.J {
        if (m(i10)) {
            return this.f3465c ? f3459r[i10] : f3458q[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        sb2.append(this.f3465c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw Z0.J.a(sb2.toString(), null);
    }

    private boolean l(int i10) {
        return !this.f3465c && (i10 < 12 || i10 > 14);
    }

    private boolean m(int i10) {
        return i10 >= 0 && i10 <= 15 && (n(i10) || l(i10));
    }

    private boolean n(int i10) {
        return this.f3465c && (i10 < 10 || i10 > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] o() {
        return new InterfaceC0715p[]{new b()};
    }

    private void p() {
        if (this.f3477o) {
            return;
        }
        this.f3477o = true;
        boolean z10 = this.f3465c;
        this.f3475m.f(new C1276u.b().o0(z10 ? "audio/amr-wb" : "audio/3gpp").f0(f3462u).N(1).p0(z10 ? 16000 : 8000).K());
    }

    private void q(long j10, int i10) {
        int i11;
        if (this.f3469g) {
            return;
        }
        int i12 = this.f3464b;
        if ((i12 & 1) == 0 || j10 == -1 || !((i11 = this.f3471i) == -1 || i11 == this.f3467e)) {
            J.b bVar = new J.b(-9223372036854775807L);
            this.f3476n = bVar;
            this.f3474l.o(bVar);
            this.f3469g = true;
            return;
        }
        if (this.f3472j >= 20 || i10 == -1) {
            J j11 = j(j10, (i12 & 2) != 0);
            this.f3476n = j11;
            this.f3474l.o(j11);
            this.f3469g = true;
        }
    }

    private static boolean r(InterfaceC0716q interfaceC0716q, byte[] bArr) {
        interfaceC0716q.i();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC0716q.n(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int s(InterfaceC0716q interfaceC0716q) throws Z0.J {
        interfaceC0716q.i();
        interfaceC0716q.n(this.f3463a, 0, 1);
        byte b10 = this.f3463a[0];
        if ((b10 & 131) <= 0) {
            return k((b10 >> 3) & 15);
        }
        throw Z0.J.a("Invalid padding bits for frame header " + ((int) b10), null);
    }

    private boolean t(InterfaceC0716q interfaceC0716q) {
        byte[] bArr = f3460s;
        if (r(interfaceC0716q, bArr)) {
            this.f3465c = false;
            interfaceC0716q.j(bArr.length);
            return true;
        }
        byte[] bArr2 = f3461t;
        if (!r(interfaceC0716q, bArr2)) {
            return false;
        }
        this.f3465c = true;
        interfaceC0716q.j(bArr2.length);
        return true;
    }

    private int u(InterfaceC0716q interfaceC0716q) throws Z0.J {
        if (this.f3468f == 0) {
            try {
                int iS = s(interfaceC0716q);
                this.f3467e = iS;
                this.f3468f = iS;
                if (this.f3471i == -1) {
                    this.f3470h = interfaceC0716q.getPosition();
                    this.f3471i = this.f3467e;
                }
                if (this.f3471i == this.f3467e) {
                    this.f3472j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iD = this.f3475m.d(interfaceC0716q, this.f3468f, true);
        if (iD == -1) {
            return -1;
        }
        int i10 = this.f3468f - iD;
        this.f3468f = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f3475m.a(this.f3473k + this.f3466d, 1, this.f3467e, 0, null);
        this.f3466d += 20000;
        return 0;
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        this.f3474l = rVar;
        this.f3475m = rVar.e(0, 1);
        rVar.g();
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f3466d = 0L;
        this.f3467e = 0;
        this.f3468f = 0;
        if (j10 != 0) {
            J j12 = this.f3476n;
            if (j12 instanceof C0707h) {
                this.f3473k = ((C0707h) j12).c(j10);
                return;
            }
        }
        this.f3473k = 0L;
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) throws Z0.J {
        e();
        if (interfaceC0716q.getPosition() == 0 && !t(interfaceC0716q)) {
            throw Z0.J.a("Could not find AMR header.", null);
        }
        p();
        int iU = u(interfaceC0716q);
        q(interfaceC0716q.getLength(), iU);
        return iU;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return t(interfaceC0716q);
    }

    public b(int i10) {
        this.f3464b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f3463a = new byte[1];
        this.f3471i = -1;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
