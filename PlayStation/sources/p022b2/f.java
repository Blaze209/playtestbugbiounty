package p022b2;

import G1.C0717s;
import G1.InterfaceC0716q;
import Z0.J;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: OggPageHeader.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f21837j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C f21838k = new C(255);

    f() {
    }

    public boolean a(InterfaceC0716q interfaceC0716q, boolean z10) throws J {
        b();
        this.f21838k.Q(27);
        if (!C0717s.b(interfaceC0716q, this.f21838k.e(), 0, 27, z10) || this.f21838k.J() != 1332176723) {
            return false;
        }
        int iH = this.f21838k.H();
        this.f21828a = iH;
        if (iH != 0) {
            if (z10) {
                return false;
            }
            throw J.d("unsupported bit stream revision");
        }
        this.f21829b = this.f21838k.H();
        this.f21830c = this.f21838k.v();
        this.f21831d = this.f21838k.x();
        this.f21832e = this.f21838k.x();
        this.f21833f = this.f21838k.x();
        int iH2 = this.f21838k.H();
        this.f21834g = iH2;
        this.f21835h = iH2 + 27;
        this.f21838k.Q(iH2);
        if (!C0717s.b(interfaceC0716q, this.f21838k.e(), 0, this.f21834g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f21834g; i10++) {
            this.f21837j[i10] = this.f21838k.H();
            this.f21836i += this.f21837j[i10];
        }
        return true;
    }

    public void b() {
        this.f21828a = 0;
        this.f21829b = 0;
        this.f21830c = 0L;
        this.f21831d = 0L;
        this.f21832e = 0L;
        this.f21833f = 0L;
        this.f21834g = 0;
        this.f21835h = 0;
        this.f21836i = 0;
    }

    public boolean c(InterfaceC0716q interfaceC0716q) {
        return d(interfaceC0716q, -1L);
    }

    public boolean d(InterfaceC0716q interfaceC0716q, long j10) {
        C1774a.a(interfaceC0716q.getPosition() == interfaceC0716q.e());
        this.f21838k.Q(4);
        while (true) {
            if ((j10 != -1 && interfaceC0716q.getPosition() + 4 >= j10) || !C0717s.b(interfaceC0716q, this.f21838k.e(), 0, 4, true)) {
                break;
            }
            this.f21838k.U(0);
            if (this.f21838k.J() == 1332176723) {
                interfaceC0716q.i();
                return true;
            }
            interfaceC0716q.j(1);
        }
        do {
            if (j10 != -1 && interfaceC0716q.getPosition() >= j10) {
                break;
            }
        } while (interfaceC0716q.b(1) != -1);
        return false;
    }
}
