package p235p0;

import p220o0.d;
import p220o0.e;
import p220o0.i;

/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f42228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f42229l;

    /* JADX INFO: compiled from: VerticalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42230a;

        static {
            int[] iArr = new int[m.b.values().length];
            f42230a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42230a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42230a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f42228k = fVar;
        this.f42229l = null;
        this.f42238h.f42200e = f.a.TOP;
        this.f42239i.f42200e = f.a.BOTTOM;
        fVar.f42200e = f.a.BASELINE;
        this.f42236f = 1;
    }

    @Override // p235p0.m, p235p0.d
    public void a(d dVar) {
        float f10;
        float fT;
        float fT2;
        int i10;
        int i11 = a.f42230a[this.f42240j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            e eVar = this.f42232b;
            n(dVar, eVar.f41339C, eVar.f41341E, 1);
            return;
        }
        g gVar = this.f42235e;
        if (gVar.f42198c && !gVar.f42205j && this.f42234d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f42232b;
            int i12 = eVar2.f41387m;
            if (i12 == 2) {
                e eVarG = eVar2.G();
                if (eVarG != null) {
                    g gVar2 = eVarG.f41373f.f42235e;
                    if (gVar2.f42205j) {
                        this.f42235e.d((int) ((gVar2.f42202g * this.f42232b.f41401t) + 0.5f));
                    }
                }
            } else if (i12 == 3 && eVar2.f41371e.f42235e.f42205j) {
                int iU = eVar2.u();
                if (iU != -1) {
                    if (iU == 0) {
                        e eVar3 = this.f42232b;
                        fT2 = eVar3.f41371e.f42235e.f42202g * eVar3.t();
                        i10 = (int) (fT2 + 0.5f);
                    } else if (iU != 1) {
                        i10 = 0;
                    } else {
                        e eVar4 = this.f42232b;
                        f10 = eVar4.f41371e.f42235e.f42202g;
                        fT = eVar4.t();
                    }
                    this.f42235e.d(i10);
                } else {
                    e eVar5 = this.f42232b;
                    f10 = eVar5.f41371e.f42235e.f42202g;
                    fT = eVar5.t();
                }
                fT2 = f10 / fT;
                i10 = (int) (fT2 + 0.5f);
                this.f42235e.d(i10);
            }
        }
        f fVar = this.f42238h;
        if (fVar.f42198c) {
            f fVar2 = this.f42239i;
            if (fVar2.f42198c) {
                if (fVar.f42205j && fVar2.f42205j && this.f42235e.f42205j) {
                    return;
                }
                if (!this.f42235e.f42205j && this.f42234d == e.b.MATCH_CONSTRAINT) {
                    e eVar6 = this.f42232b;
                    if (eVar6.f41385l == 0 && !eVar6.X()) {
                        f fVar3 = this.f42238h.f42207l.get(0);
                        f fVar4 = this.f42239i.f42207l.get(0);
                        int i13 = fVar3.f42202g;
                        f fVar5 = this.f42238h;
                        int i14 = i13 + fVar5.f42201f;
                        int i15 = fVar4.f42202g + this.f42239i.f42201f;
                        fVar5.d(i14);
                        this.f42239i.d(i15);
                        this.f42235e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f42235e.f42205j && this.f42234d == e.b.MATCH_CONSTRAINT && this.f42231a == 1 && this.f42238h.f42207l.size() > 0 && this.f42239i.f42207l.size() > 0) {
                    f fVar6 = this.f42238h.f42207l.get(0);
                    int i16 = (this.f42239i.f42207l.get(0).f42202g + this.f42239i.f42201f) - (fVar6.f42202g + this.f42238h.f42201f);
                    g gVar3 = this.f42235e;
                    int i17 = gVar3.f42217m;
                    if (i16 < i17) {
                        gVar3.d(i16);
                    } else {
                        gVar3.d(i17);
                    }
                }
                if (this.f42235e.f42205j && this.f42238h.f42207l.size() > 0 && this.f42239i.f42207l.size() > 0) {
                    f fVar7 = this.f42238h.f42207l.get(0);
                    f fVar8 = this.f42239i.f42207l.get(0);
                    int i18 = fVar7.f42202g + this.f42238h.f42201f;
                    int i19 = fVar8.f42202g + this.f42239i.f42201f;
                    float fK = this.f42232b.K();
                    if (fVar7 == fVar8) {
                        i18 = fVar7.f42202g;
                        i19 = fVar8.f42202g;
                        fK = 0.5f;
                    }
                    this.f42238h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f42235e.f42202g) * fK)));
                    this.f42239i.d(this.f42238h.f42202g + this.f42235e.f42202g);
                }
            }
        }
    }

    @Override // p235p0.m
    void d() {
        e eVarG;
        e eVarG2;
        e eVar = this.f42232b;
        if (eVar.f41363a) {
            this.f42235e.d(eVar.v());
        }
        if (!this.f42235e.f42205j) {
            this.f42234d = this.f42232b.M();
            if (this.f42232b.S()) {
                this.f42229l = new p235p0.a(this);
            }
            e.b bVar = this.f42234d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (eVarG2 = this.f42232b.G()) != null && eVarG2.M() == e.b.FIXED) {
                    int iV = (eVarG2.v() - this.f42232b.f41339C.c()) - this.f42232b.f41341E.c();
                    b(this.f42238h, eVarG2.f41373f.f42238h, this.f42232b.f41339C.c());
                    b(this.f42239i, eVarG2.f41373f.f42239i, -this.f42232b.f41341E.c());
                    this.f42235e.d(iV);
                    return;
                }
                if (this.f42234d == e.b.FIXED) {
                    this.f42235e.d(this.f42232b.v());
                }
            }
        } else if (this.f42234d == e.b.MATCH_PARENT && (eVarG = this.f42232b.G()) != null && eVarG.M() == e.b.FIXED) {
            b(this.f42238h, eVarG.f41373f.f42238h, this.f42232b.f41339C.c());
            b(this.f42239i, eVarG.f41373f.f42239i, -this.f42232b.f41341E.c());
            return;
        }
        g gVar = this.f42235e;
        boolean z10 = gVar.f42205j;
        if (z10) {
            e eVar2 = this.f42232b;
            if (eVar2.f41363a) {
                d[] dVarArr = eVar2.f41346J;
                d dVar = dVarArr[2];
                d dVar2 = dVar.f41321d;
                if (dVar2 != null && dVarArr[3].f41321d != null) {
                    if (eVar2.X()) {
                        this.f42238h.f42201f = this.f42232b.f41346J[2].c();
                        this.f42239i.f42201f = -this.f42232b.f41346J[3].c();
                    } else {
                        f fVarH = h(this.f42232b.f41346J[2]);
                        if (fVarH != null) {
                            b(this.f42238h, fVarH, this.f42232b.f41346J[2].c());
                        }
                        f fVarH2 = h(this.f42232b.f41346J[3]);
                        if (fVarH2 != null) {
                            b(this.f42239i, fVarH2, -this.f42232b.f41346J[3].c());
                        }
                        this.f42238h.f42197b = true;
                        this.f42239i.f42197b = true;
                    }
                    if (this.f42232b.S()) {
                        b(this.f42228k, this.f42238h, this.f42232b.n());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f42238h, fVarH3, this.f42232b.f41346J[2].c());
                        b(this.f42239i, this.f42238h, this.f42235e.f42202g);
                        if (this.f42232b.S()) {
                            b(this.f42228k, this.f42238h, this.f42232b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                d dVar3 = dVarArr[3];
                if (dVar3.f41321d != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f42239i, fVarH4, -this.f42232b.f41346J[3].c());
                        b(this.f42238h, this.f42239i, -this.f42235e.f42202g);
                    }
                    if (this.f42232b.S()) {
                        b(this.f42228k, this.f42238h, this.f42232b.n());
                        return;
                    }
                    return;
                }
                d dVar4 = dVarArr[4];
                if (dVar4.f41321d != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f42228k, fVarH5, 0);
                        b(this.f42238h, this.f42228k, -this.f42232b.n());
                        b(this.f42239i, this.f42238h, this.f42235e.f42202g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof i) || eVar2.G() == null || this.f42232b.m(d.b.CENTER).f41321d != null) {
                    return;
                }
                b(this.f42238h, this.f42232b.G().f41373f.f42238h, this.f42232b.R());
                b(this.f42239i, this.f42238h, this.f42235e.f42202g);
                if (this.f42232b.S()) {
                    b(this.f42228k, this.f42238h, this.f42232b.n());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f42234d != e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            e eVar3 = this.f42232b;
            int i10 = eVar3.f41387m;
            if (i10 == 2) {
                e eVarG3 = eVar3.G();
                if (eVarG3 != null) {
                    g gVar2 = eVarG3.f41373f.f42235e;
                    this.f42235e.f42207l.add(gVar2);
                    gVar2.f42206k.add(this.f42235e);
                    g gVar3 = this.f42235e;
                    gVar3.f42197b = true;
                    gVar3.f42206k.add(this.f42238h);
                    this.f42235e.f42206k.add(this.f42239i);
                }
            } else if (i10 == 3 && !eVar3.X()) {
                e eVar4 = this.f42232b;
                if (eVar4.f41385l != 3) {
                    g gVar4 = eVar4.f41371e.f42235e;
                    this.f42235e.f42207l.add(gVar4);
                    gVar4.f42206k.add(this.f42235e);
                    g gVar5 = this.f42235e;
                    gVar5.f42197b = true;
                    gVar5.f42206k.add(this.f42238h);
                    this.f42235e.f42206k.add(this.f42239i);
                }
            }
        }
        e eVar5 = this.f42232b;
        d[] dVarArr2 = eVar5.f41346J;
        d dVar5 = dVarArr2[2];
        d dVar6 = dVar5.f41321d;
        if (dVar6 != null && dVarArr2[3].f41321d != null) {
            if (eVar5.X()) {
                this.f42238h.f42201f = this.f42232b.f41346J[2].c();
                this.f42239i.f42201f = -this.f42232b.f41346J[3].c();
            } else {
                f fVarH6 = h(this.f42232b.f41346J[2]);
                f fVarH7 = h(this.f42232b.f41346J[3]);
                fVarH6.b(this);
                fVarH7.b(this);
                this.f42240j = m.b.CENTER;
            }
            if (this.f42232b.S()) {
                c(this.f42228k, this.f42238h, 1, this.f42229l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f42238h, fVarH8, this.f42232b.f41346J[2].c());
                c(this.f42239i, this.f42238h, 1, this.f42235e);
                if (this.f42232b.S()) {
                    c(this.f42228k, this.f42238h, 1, this.f42229l);
                }
                e.b bVar2 = this.f42234d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f42232b.t() > 0.0f) {
                    j jVar = this.f42232b.f41371e;
                    if (jVar.f42234d == bVar3) {
                        jVar.f42235e.f42206k.add(this.f42235e);
                        this.f42235e.f42207l.add(this.f42232b.f41371e.f42235e);
                        this.f42235e.f42196a = this;
                    }
                }
            }
        } else {
            d dVar7 = dVarArr2[3];
            if (dVar7.f41321d != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f42239i, fVarH9, -this.f42232b.f41346J[3].c());
                    c(this.f42238h, this.f42239i, -1, this.f42235e);
                    if (this.f42232b.S()) {
                        c(this.f42228k, this.f42238h, 1, this.f42229l);
                    }
                }
            } else {
                d dVar8 = dVarArr2[4];
                if (dVar8.f41321d != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f42228k, fVarH10, 0);
                        c(this.f42238h, this.f42228k, -1, this.f42229l);
                        c(this.f42239i, this.f42238h, 1, this.f42235e);
                    }
                } else if (!(eVar5 instanceof i) && eVar5.G() != null) {
                    b(this.f42238h, this.f42232b.G().f41373f.f42238h, this.f42232b.R());
                    c(this.f42239i, this.f42238h, 1, this.f42235e);
                    if (this.f42232b.S()) {
                        c(this.f42228k, this.f42238h, 1, this.f42229l);
                    }
                    e.b bVar4 = this.f42234d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f42232b.t() > 0.0f) {
                        j jVar2 = this.f42232b.f41371e;
                        if (jVar2.f42234d == bVar5) {
                            jVar2.f42235e.f42206k.add(this.f42235e);
                            this.f42235e.f42207l.add(this.f42232b.f41371e.f42235e);
                            this.f42235e.f42196a = this;
                        }
                    }
                }
            }
        }
        if (this.f42235e.f42207l.size() == 0) {
            this.f42235e.f42198c = true;
        }
    }

    @Override // p235p0.m
    public void e() {
        f fVar = this.f42238h;
        if (fVar.f42205j) {
            this.f42232b.G0(fVar.f42202g);
        }
    }

    @Override // p235p0.m
    void f() {
        this.f42233c = null;
        this.f42238h.c();
        this.f42239i.c();
        this.f42228k.c();
        this.f42235e.c();
        this.f42237g = false;
    }

    @Override // p235p0.m
    boolean m() {
        return this.f42234d != e.b.MATCH_CONSTRAINT || this.f42232b.f41387m == 0;
    }

    void q() {
        this.f42237g = false;
        this.f42238h.c();
        this.f42238h.f42205j = false;
        this.f42239i.c();
        this.f42239i.f42205j = false;
        this.f42228k.c();
        this.f42228k.f42205j = false;
        this.f42235e.f42205j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f42232b.r();
    }
}
