package p220o0;

import java.util.ArrayList;

/* JADX INFO: compiled from: ChainHead.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f41296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f41297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f41298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f41299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f41300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f41301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f41302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f41303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f41304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f41305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f41306k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f41307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f41308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f41309n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f41310o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f41311p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f41312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f41313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f41314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f41315t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f41316u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f41317v;

    public c(e eVar, int i10, boolean z10) {
        this.f41296a = eVar;
        this.f41311p = i10;
        this.f41312q = z10;
    }

    private void b() {
        int i10 = this.f41311p * 2;
        e eVar = this.f41296a;
        this.f41310o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f41304i++;
            e[] eVarArr = eVar.f41400s0;
            int i11 = this.f41311p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.f41398r0[i11] = null;
            if (eVar.O() != 8) {
                this.f41307l++;
                e.b bVarS = eVar.s(this.f41311p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar) {
                    this.f41308m += eVar.A(this.f41311p);
                }
                int iC = this.f41308m + eVar.f41346J[i10].c();
                this.f41308m = iC;
                int i12 = i10 + 1;
                this.f41308m = iC + eVar.f41346J[i12].c();
                int iC2 = this.f41309n + eVar.f41346J[i10].c();
                this.f41309n = iC2;
                this.f41309n = iC2 + eVar.f41346J[i12].c();
                if (this.f41297b == null) {
                    this.f41297b = eVar;
                }
                this.f41299d = eVar;
                e.b[] bVarArr = eVar.f41349M;
                int i13 = this.f41311p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f41389n[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f41305j++;
                        float f10 = eVar.f41396q0[i13];
                        if (f10 > 0.0f) {
                            this.f41306k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f41313r = true;
                            } else {
                                this.f41314s = true;
                            }
                            if (this.f41303h == null) {
                                this.f41303h = new ArrayList<>();
                            }
                            this.f41303h.add(eVar);
                        }
                        if (this.f41301f == null) {
                            this.f41301f = eVar;
                        }
                        e eVar4 = this.f41302g;
                        if (eVar4 != null) {
                            eVar4.f41398r0[this.f41311p] = eVar;
                        }
                        this.f41302g = eVar;
                    }
                    if (this.f41311p == 0) {
                        if (eVar.f41385l != 0 || eVar.f41391o != 0 || eVar.f41393p != 0) {
                            this.f41310o = false;
                        }
                    } else if (eVar.f41387m != 0 || eVar.f41397r != 0 || eVar.f41399s != 0) {
                        this.f41310o = false;
                    }
                    if (eVar.f41353Q != 0.0f) {
                        this.f41310o = false;
                        this.f41316u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f41400s0[this.f41311p] = eVar;
            }
            d dVar = eVar.f41346J[i10 + 1].f41321d;
            if (dVar != null) {
                e eVar5 = dVar.f41319b;
                d dVar2 = eVar5.f41346J[i10].f41321d;
                if (dVar2 != null && dVar2.f41319b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f41297b;
        if (eVar6 != null) {
            this.f41308m -= eVar6.f41346J[i10].c();
        }
        e eVar7 = this.f41299d;
        if (eVar7 != null) {
            this.f41308m -= eVar7.f41346J[i10 + 1].c();
        }
        this.f41298c = eVar;
        if (this.f41311p == 0 && this.f41312q) {
            this.f41300e = eVar;
        } else {
            this.f41300e = this.f41296a;
        }
        this.f41315t = this.f41314s && this.f41313r;
    }

    private static boolean c(e eVar, int i10) {
        int i11;
        return eVar.O() != 8 && eVar.f41349M[i10] == e.b.MATCH_CONSTRAINT && ((i11 = eVar.f41389n[i10]) == 0 || i11 == 3);
    }

    public void a() {
        if (!this.f41317v) {
            b();
        }
        this.f41317v = true;
    }
}
