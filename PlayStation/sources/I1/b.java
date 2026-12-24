package I1;

import G1.G;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.O;
import T8.e0;
import Z0.C1276u;
import Z0.I;
import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import p037c1.C;
import p037c1.C1774a;
import p054d2.r;
import p054d2.t;

/* JADX INFO: compiled from: AviExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f3582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f3583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f3585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private G1.r f3587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private I1.c f3588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e[] f3590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f3591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f3592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f3594m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f3595n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3596o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3597p;

    /* JADX INFO: renamed from: I1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AviExtractor.java */
    private class C0053b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f3598a;

        public C0053b(long j10) {
            this.f3598a = j10;
        }

        @Override // G1.J
        public boolean f() {
            return true;
        }

        @Override // G1.J
        public J.a j(long j10) {
            J.a aVarI = b.this.f3590i[0].i(j10);
            for (int i10 = 1; i10 < b.this.f3590i.length; i10++) {
                J.a aVarI2 = b.this.f3590i[i10].i(j10);
                if (aVarI2.f2723a.f2729b < aVarI.f2723a.f2729b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // G1.J
        public long l() {
            return this.f3598a;
        }
    }

    /* JADX INFO: compiled from: AviExtractor.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3602c;

        private c() {
        }

        public void a(C c10) {
            this.f3600a = c10.u();
            this.f3601b = c10.u();
            this.f3602c = 0;
        }

        public void b(C c10) throws Z0.J {
            a(c10);
            if (this.f3600a == 1414744396) {
                this.f3602c = c10.u();
                return;
            }
            throw Z0.J.a("LIST expected, found: " + this.f3600a, null);
        }
    }

    public b(int i10, r.a aVar) {
        this.f3585d = aVar;
        this.f3584c = (i10 & 1) == 0;
        this.f3582a = new C(12);
        this.f3583b = new c();
        this.f3587f = new G();
        this.f3590i = new e[0];
        this.f3594m = -1L;
        this.f3595n = -1L;
        this.f3593l = -1;
        this.f3589h = -9223372036854775807L;
    }

    private static void e(InterfaceC0716q interfaceC0716q) {
        if ((interfaceC0716q.getPosition() & 1) == 1) {
            interfaceC0716q.j(1);
        }
    }

    private e f(int i10) {
        for (e eVar : this.f3590i) {
            if (eVar.j(i10)) {
                return eVar;
            }
        }
        return null;
    }

    private void j(C c10) throws Z0.J {
        f fVarC = f.c(1819436136, c10);
        if (fVarC.getType() != 1819436136) {
            throw Z0.J.a("Unexpected header list type " + fVarC.getType(), null);
        }
        I1.c cVar = (I1.c) fVarC.b(I1.c.class);
        if (cVar == null) {
            throw Z0.J.a("AviHeader not found", null);
        }
        this.f3588g = cVar;
        this.f3589h = ((long) cVar.f3605c) * ((long) cVar.f3603a);
        ArrayList arrayList = new ArrayList();
        e0<I1.a> it = fVarC.f3625a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            I1.a next = it.next();
            if (next.getType() == 1819440243) {
                int i11 = i10 + 1;
                e eVarM = m((f) next, i10);
                if (eVarM != null) {
                    arrayList.add(eVarM);
                }
                i10 = i11;
            }
        }
        this.f3590i = (e[]) arrayList.toArray(new e[0]);
        this.f3587f.g();
    }

    private void k(C c10) {
        long jL = l(c10);
        while (c10.a() >= 16) {
            int iU = c10.u();
            int iU2 = c10.u();
            long jU = ((long) c10.u()) + jL;
            c10.u();
            e eVarF = f(iU);
            if (eVarF != null) {
                if ((iU2 & 16) == 16) {
                    eVarF.b(jU);
                }
                eVarF.k();
            }
        }
        for (e eVar : this.f3590i) {
            eVar.c();
        }
        this.f3597p = true;
        this.f3587f.o(new C0053b(this.f3589h));
    }

    private long l(C c10) {
        if (c10.a() < 16) {
            return 0L;
        }
        int iF = c10.f();
        c10.V(8);
        long jU = c10.u();
        long j10 = this.f3594m;
        long j11 = jU <= j10 ? j10 + 8 : 0L;
        c10.U(iF);
        return j11;
    }

    private e m(f fVar, int i10) {
        d dVar = (d) fVar.b(d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            p037c1.r.i("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (gVar == null) {
            p037c1.r.i("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = dVar.a();
        C1276u c1276u = gVar.f3627a;
        C1276u.b bVarA = c1276u.a();
        bVarA.Z(i10);
        int i11 = dVar.f3612f;
        if (i11 != 0) {
            bVarA.f0(i11);
        }
        h hVar = (h) fVar.b(h.class);
        if (hVar != null) {
            bVarA.c0(hVar.f3628a);
        }
        int iK = I.k(c1276u.f12337n);
        if (iK != 1 && iK != 2) {
            return null;
        }
        O oE = this.f3587f.e(i10, iK);
        oE.f(bVarA.K());
        e eVar = new e(i10, iK, jA, dVar.f3611e, oE);
        this.f3589h = jA;
        return eVar;
    }

    private int n(InterfaceC0716q interfaceC0716q) {
        if (interfaceC0716q.getPosition() >= this.f3595n) {
            return -1;
        }
        e eVar = this.f3592k;
        if (eVar == null) {
            e(interfaceC0716q);
            interfaceC0716q.n(this.f3582a.e(), 0, 12);
            this.f3582a.U(0);
            int iU = this.f3582a.u();
            if (iU == 1414744396) {
                this.f3582a.U(8);
                interfaceC0716q.j(this.f3582a.u() != 1769369453 ? 8 : 12);
                interfaceC0716q.i();
                return 0;
            }
            int iU2 = this.f3582a.u();
            if (iU == 1263424842) {
                this.f3591j = interfaceC0716q.getPosition() + ((long) iU2) + 8;
                return 0;
            }
            interfaceC0716q.j(8);
            interfaceC0716q.i();
            e eVarF = f(iU);
            if (eVarF == null) {
                this.f3591j = interfaceC0716q.getPosition() + ((long) iU2);
                return 0;
            }
            eVarF.n(iU2);
            this.f3592k = eVarF;
        } else if (eVar.m(interfaceC0716q)) {
            this.f3592k = null;
        }
        return 0;
    }

    private boolean o(InterfaceC0716q interfaceC0716q, G1.I i10) {
        boolean z10;
        if (this.f3591j != -1) {
            long position = interfaceC0716q.getPosition();
            long j10 = this.f3591j;
            if (j10 < position || j10 > 262144 + position) {
                i10.f2722a = j10;
                z10 = true;
            } else {
                interfaceC0716q.j((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f3591j = -1L;
        return z10;
    }

    @Override // G1.InterfaceC0715p
    public void b(G1.r rVar) {
        this.f3586e = 0;
        if (this.f3584c) {
            rVar = new t(rVar, this.f3585d);
        }
        this.f3587f = rVar;
        this.f3591j = -1L;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f3591j = -1L;
        this.f3592k = null;
        for (e eVar : this.f3590i) {
            eVar.o(j10);
        }
        if (j10 != 0) {
            this.f3586e = 6;
        } else if (this.f3590i.length == 0) {
            this.f3586e = 0;
        } else {
            this.f3586e = 3;
        }
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, G1.I i10) throws Z0.J {
        if (o(interfaceC0716q, i10)) {
            return 1;
        }
        switch (this.f3586e) {
            case 0:
                if (!h(interfaceC0716q)) {
                    throw Z0.J.a("AVI Header List not found", null);
                }
                interfaceC0716q.j(12);
                this.f3586e = 1;
                return 0;
            case 1:
                interfaceC0716q.readFully(this.f3582a.e(), 0, 12);
                this.f3582a.U(0);
                this.f3583b.b(this.f3582a);
                c cVar = this.f3583b;
                if (cVar.f3602c == 1819436136) {
                    this.f3593l = cVar.f3601b;
                    this.f3586e = 2;
                    return 0;
                }
                throw Z0.J.a("hdrl expected, found: " + this.f3583b.f3602c, null);
            case 2:
                int i11 = this.f3593l - 4;
                C c10 = new C(i11);
                interfaceC0716q.readFully(c10.e(), 0, i11);
                j(c10);
                this.f3586e = 3;
                return 0;
            case 3:
                if (this.f3594m != -1) {
                    long position = interfaceC0716q.getPosition();
                    long j10 = this.f3594m;
                    if (position != j10) {
                        this.f3591j = j10;
                        return 0;
                    }
                }
                interfaceC0716q.n(this.f3582a.e(), 0, 12);
                interfaceC0716q.i();
                this.f3582a.U(0);
                this.f3583b.a(this.f3582a);
                int iU = this.f3582a.u();
                int i12 = this.f3583b.f3600a;
                if (i12 == 1179011410) {
                    interfaceC0716q.j(12);
                    return 0;
                }
                if (i12 != 1414744396 || iU != 1769369453) {
                    this.f3591j = interfaceC0716q.getPosition() + ((long) this.f3583b.f3601b) + 8;
                    return 0;
                }
                long position2 = interfaceC0716q.getPosition();
                this.f3594m = position2;
                this.f3595n = position2 + ((long) this.f3583b.f3601b) + 8;
                if (!this.f3597p) {
                    if (((I1.c) C1774a.f(this.f3588g)).a()) {
                        this.f3586e = 4;
                        this.f3591j = this.f3595n;
                        return 0;
                    }
                    this.f3587f.o(new J.b(this.f3589h));
                    this.f3597p = true;
                }
                this.f3591j = interfaceC0716q.getPosition() + 12;
                this.f3586e = 6;
                return 0;
            case 4:
                interfaceC0716q.readFully(this.f3582a.e(), 0, 8);
                this.f3582a.U(0);
                int iU2 = this.f3582a.u();
                int iU3 = this.f3582a.u();
                if (iU2 == 829973609) {
                    this.f3586e = 5;
                    this.f3596o = iU3;
                } else {
                    this.f3591j = interfaceC0716q.getPosition() + ((long) iU3);
                }
                return 0;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                C c11 = new C(this.f3596o);
                interfaceC0716q.readFully(c11.e(), 0, this.f3596o);
                k(c11);
                this.f3586e = 6;
                this.f3591j = this.f3594m;
                return 0;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return n(interfaceC0716q);
            default:
                throw new AssertionError();
        }
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.n(this.f3582a.e(), 0, 12);
        this.f3582a.U(0);
        if (this.f3582a.u() != 1179011410) {
            return false;
        }
        this.f3582a.V(4);
        return this.f3582a.u() == 541677121;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
