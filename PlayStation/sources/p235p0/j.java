package p235p0;

import p220o0.d;
import p220o0.e;
import p220o0.i;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f42218k = new int[2];

    /* JADX INFO: compiled from: HorizontalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42219a;

        static {
            int[] iArr = new int[m.b.values().length];
            f42219a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42219a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42219a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(e eVar) {
        super(eVar);
        this.f42238h.f42200e = f.a.LEFT;
        this.f42239i.f42200e = f.a.RIGHT;
        this.f42236f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02df  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ee  */
    @Override // p235p0.m, p235p0.d
    public void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float fT;
        float fT2;
        int i11;
        int i12 = a.f42219a[this.f42240j.ordinal()];
        if (i12 == 1) {
            p(dVar);
        } else if (i12 == 2) {
            o(dVar);
        } else if (i12 == 3) {
            e eVar = this.f42232b;
            n(dVar, eVar.f41338B, eVar.f41340D, 0);
            return;
        }
        if (!this.f42235e.f42205j && this.f42234d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f42232b;
            int i13 = eVar2.f41385l;
            if (i13 == 2) {
                e eVarG = eVar2.G();
                if (eVarG != null) {
                    g gVar = eVarG.f41371e.f42235e;
                    if (gVar.f42205j) {
                        this.f42235e.d((int) ((gVar.f42202g * this.f42232b.f41395q) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = eVar2.f41387m;
                if (i14 == 0 || i14 == 3) {
                    l lVar = eVar2.f41373f;
                    f fVar = lVar.f42238h;
                    f fVar2 = lVar.f42239i;
                    boolean z10 = eVar2.f41338B.f41321d != null;
                    boolean z11 = eVar2.f41339C.f41321d != null;
                    boolean z12 = eVar2.f41340D.f41321d != null;
                    boolean z13 = eVar2.f41341E.f41321d != null;
                    int iU = eVar2.u();
                    if (z10 && z11 && z12 && z13) {
                        float fT3 = this.f42232b.t();
                        if (fVar.f42205j && fVar2.f42205j) {
                            f fVar3 = this.f42238h;
                            if (fVar3.f42198c && this.f42239i.f42198c) {
                                q(f42218k, fVar3.f42207l.get(0).f42202g + this.f42238h.f42201f, this.f42239i.f42207l.get(0).f42202g - this.f42239i.f42201f, fVar.f42202g + fVar.f42201f, fVar2.f42202g - fVar2.f42201f, fT3, iU);
                                this.f42235e.d(f42218k[0]);
                                this.f42232b.f41373f.f42235e.d(f42218k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f42238h;
                        if (fVar4.f42205j) {
                            f fVar5 = this.f42239i;
                            if (fVar5.f42205j) {
                                if (!fVar.f42198c || !fVar2.f42198c) {
                                    return;
                                }
                                q(f42218k, fVar4.f42202g + fVar4.f42201f, fVar5.f42202g - fVar5.f42201f, fVar.f42207l.get(0).f42202g + fVar.f42201f, fVar2.f42207l.get(0).f42202g - fVar2.f42201f, fT3, iU);
                                this.f42235e.d(f42218k[0]);
                                this.f42232b.f41373f.f42235e.d(f42218k[1]);
                            }
                        }
                        f fVar6 = this.f42238h;
                        if (!fVar6.f42198c || !this.f42239i.f42198c || !fVar.f42198c || !fVar2.f42198c) {
                            return;
                        }
                        q(f42218k, fVar6.f42207l.get(0).f42202g + this.f42238h.f42201f, this.f42239i.f42207l.get(0).f42202g - this.f42239i.f42201f, fVar.f42207l.get(0).f42202g + fVar.f42201f, fVar2.f42207l.get(0).f42202g - fVar2.f42201f, fT3, iU);
                        this.f42235e.d(f42218k[0]);
                        this.f42232b.f41373f.f42235e.d(f42218k[1]);
                    } else if (z10 && z12) {
                        if (!this.f42238h.f42198c || !this.f42239i.f42198c) {
                            return;
                        }
                        float fT4 = this.f42232b.t();
                        int i15 = this.f42238h.f42207l.get(0).f42202g + this.f42238h.f42201f;
                        int i16 = this.f42239i.f42207l.get(0).f42202g - this.f42239i.f42201f;
                        if (iU == -1 || iU == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fT4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fT4) + 0.5f);
                            }
                            this.f42235e.d(iG3);
                            this.f42232b.f41373f.f42235e.d(iG4);
                        } else if (iU == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fT4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fT4) + 0.5f);
                            }
                            this.f42235e.d(iG5);
                            this.f42232b.f41373f.f42235e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f42198c || !fVar2.f42198c) {
                            return;
                        }
                        float fT5 = this.f42232b.t();
                        int i19 = fVar.f42207l.get(0).f42202g + fVar.f42201f;
                        int i20 = fVar2.f42207l.get(0).f42202g - fVar2.f42201f;
                        if (iU == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f42235e.d(iG2);
                            this.f42232b.f41373f.f42235e.d(iG);
                        } else if (iU == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fT5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fT5) + 0.5f);
                            }
                            this.f42235e.d(iG8);
                            this.f42232b.f41373f.f42235e.d(iG7);
                        } else if (iU == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f42235e.d(iG2);
                            this.f42232b.f41373f.f42235e.d(iG);
                        }
                    }
                } else {
                    int iU2 = eVar2.u();
                    if (iU2 != -1) {
                        if (iU2 == 0) {
                            e eVar3 = this.f42232b;
                            fT2 = eVar3.f41373f.f42235e.f42202g / eVar3.t();
                            i11 = (int) (fT2 + 0.5f);
                        } else if (iU2 != 1) {
                            i11 = 0;
                        } else {
                            e eVar4 = this.f42232b;
                            f10 = eVar4.f41373f.f42235e.f42202g;
                            fT = eVar4.t();
                        }
                        this.f42235e.d(i11);
                    } else {
                        e eVar5 = this.f42232b;
                        f10 = eVar5.f41373f.f42235e.f42202g;
                        fT = eVar5.t();
                    }
                    fT2 = f10 * fT;
                    i11 = (int) (fT2 + 0.5f);
                    this.f42235e.d(i11);
                }
            }
        }
        f fVar7 = this.f42238h;
        if (fVar7.f42198c) {
            f fVar8 = this.f42239i;
            if (fVar8.f42198c) {
                if (fVar7.f42205j && fVar8.f42205j && this.f42235e.f42205j) {
                    return;
                }
                if (!this.f42235e.f42205j && this.f42234d == e.b.MATCH_CONSTRAINT) {
                    e eVar6 = this.f42232b;
                    if (eVar6.f41385l == 0 && !eVar6.V()) {
                        f fVar9 = this.f42238h.f42207l.get(0);
                        f fVar10 = this.f42239i.f42207l.get(0);
                        int i22 = fVar9.f42202g;
                        f fVar11 = this.f42238h;
                        int i23 = i22 + fVar11.f42201f;
                        int i24 = fVar10.f42202g + this.f42239i.f42201f;
                        fVar11.d(i23);
                        this.f42239i.d(i24);
                        this.f42235e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f42235e.f42205j && this.f42234d == e.b.MATCH_CONSTRAINT && this.f42231a == 1 && this.f42238h.f42207l.size() > 0 && this.f42239i.f42207l.size() > 0) {
                    int iMin = Math.min((this.f42239i.f42207l.get(0).f42202g + this.f42239i.f42201f) - (this.f42238h.f42207l.get(0).f42202g + this.f42238h.f42201f), this.f42235e.f42217m);
                    e eVar7 = this.f42232b;
                    int i25 = eVar7.f41393p;
                    int iMax = Math.max(eVar7.f41391o, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f42235e.d(iMax);
                }
                if (this.f42235e.f42205j) {
                    f fVar12 = this.f42238h.f42207l.get(0);
                    f fVar13 = this.f42239i.f42207l.get(0);
                    int i26 = fVar12.f42202g + this.f42238h.f42201f;
                    int i27 = fVar13.f42202g + this.f42239i.f42201f;
                    float fW = this.f42232b.w();
                    if (fVar12 == fVar13) {
                        i26 = fVar12.f42202g;
                        i27 = fVar13.f42202g;
                        fW = 0.5f;
                    }
                    this.f42238h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f42235e.f42202g) * fW)));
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
            this.f42235e.d(eVar.P());
        }
        if (this.f42235e.f42205j) {
            e.b bVar = this.f42234d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((eVarG = this.f42232b.G()) != null && eVarG.y() == e.b.FIXED) || eVarG.y() == bVar2)) {
                b(this.f42238h, eVarG.f41371e.f42238h, this.f42232b.f41338B.c());
                b(this.f42239i, eVarG.f41371e.f42239i, -this.f42232b.f41340D.c());
                return;
            }
        } else {
            e.b bVarY = this.f42232b.y();
            this.f42234d = bVarY;
            if (bVarY != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (bVarY == bVar3 && (((eVarG2 = this.f42232b.G()) != null && eVarG2.y() == e.b.FIXED) || eVarG2.y() == bVar3)) {
                    int iP = (eVarG2.P() - this.f42232b.f41338B.c()) - this.f42232b.f41340D.c();
                    b(this.f42238h, eVarG2.f41371e.f42238h, this.f42232b.f41338B.c());
                    b(this.f42239i, eVarG2.f41371e.f42239i, -this.f42232b.f41340D.c());
                    this.f42235e.d(iP);
                    return;
                }
                if (this.f42234d == e.b.FIXED) {
                    this.f42235e.d(this.f42232b.P());
                }
            }
        }
        g gVar = this.f42235e;
        if (gVar.f42205j) {
            e eVar2 = this.f42232b;
            if (eVar2.f41363a) {
                d[] dVarArr = eVar2.f41346J;
                d dVar = dVarArr[0];
                d dVar2 = dVar.f41321d;
                if (dVar2 != null && dVarArr[1].f41321d != null) {
                    if (eVar2.V()) {
                        this.f42238h.f42201f = this.f42232b.f41346J[0].c();
                        this.f42239i.f42201f = -this.f42232b.f41346J[1].c();
                        return;
                    }
                    f fVarH = h(this.f42232b.f41346J[0]);
                    if (fVarH != null) {
                        b(this.f42238h, fVarH, this.f42232b.f41346J[0].c());
                    }
                    f fVarH2 = h(this.f42232b.f41346J[1]);
                    if (fVarH2 != null) {
                        b(this.f42239i, fVarH2, -this.f42232b.f41346J[1].c());
                    }
                    this.f42238h.f42197b = true;
                    this.f42239i.f42197b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f42238h, fVarH3, this.f42232b.f41346J[0].c());
                        b(this.f42239i, this.f42238h, this.f42235e.f42202g);
                        return;
                    }
                    return;
                }
                d dVar3 = dVarArr[1];
                if (dVar3.f41321d != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f42239i, fVarH4, -this.f42232b.f41346J[1].c());
                        b(this.f42238h, this.f42239i, -this.f42235e.f42202g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof i) || eVar2.G() == null || this.f42232b.m(d.b.CENTER).f41321d != null) {
                    return;
                }
                b(this.f42238h, this.f42232b.G().f41371e.f42238h, this.f42232b.Q());
                b(this.f42239i, this.f42238h, this.f42235e.f42202g);
                return;
            }
        }
        if (this.f42234d == e.b.MATCH_CONSTRAINT) {
            e eVar3 = this.f42232b;
            int i10 = eVar3.f41385l;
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
            } else if (i10 == 3) {
                if (eVar3.f41387m == 3) {
                    this.f42238h.f42196a = this;
                    this.f42239i.f42196a = this;
                    l lVar = eVar3.f41373f;
                    lVar.f42238h.f42196a = this;
                    lVar.f42239i.f42196a = this;
                    gVar.f42196a = this;
                    if (eVar3.X()) {
                        this.f42235e.f42207l.add(this.f42232b.f41373f.f42235e);
                        this.f42232b.f41373f.f42235e.f42206k.add(this.f42235e);
                        l lVar2 = this.f42232b.f41373f;
                        lVar2.f42235e.f42196a = this;
                        this.f42235e.f42207l.add(lVar2.f42238h);
                        this.f42235e.f42207l.add(this.f42232b.f41373f.f42239i);
                        this.f42232b.f41373f.f42238h.f42206k.add(this.f42235e);
                        this.f42232b.f41373f.f42239i.f42206k.add(this.f42235e);
                    } else if (this.f42232b.V()) {
                        this.f42232b.f41373f.f42235e.f42207l.add(this.f42235e);
                        this.f42235e.f42206k.add(this.f42232b.f41373f.f42235e);
                    } else {
                        this.f42232b.f41373f.f42235e.f42207l.add(this.f42235e);
                    }
                } else {
                    g gVar4 = eVar3.f41373f.f42235e;
                    gVar.f42207l.add(gVar4);
                    gVar4.f42206k.add(this.f42235e);
                    this.f42232b.f41373f.f42238h.f42206k.add(this.f42235e);
                    this.f42232b.f41373f.f42239i.f42206k.add(this.f42235e);
                    g gVar5 = this.f42235e;
                    gVar5.f42197b = true;
                    gVar5.f42206k.add(this.f42238h);
                    this.f42235e.f42206k.add(this.f42239i);
                    this.f42238h.f42207l.add(this.f42235e);
                    this.f42239i.f42207l.add(this.f42235e);
                }
            }
        }
        e eVar4 = this.f42232b;
        d[] dVarArr2 = eVar4.f41346J;
        d dVar4 = dVarArr2[0];
        d dVar5 = dVar4.f41321d;
        if (dVar5 != null && dVarArr2[1].f41321d != null) {
            if (eVar4.V()) {
                this.f42238h.f42201f = this.f42232b.f41346J[0].c();
                this.f42239i.f42201f = -this.f42232b.f41346J[1].c();
                return;
            }
            f fVarH5 = h(this.f42232b.f41346J[0]);
            f fVarH6 = h(this.f42232b.f41346J[1]);
            fVarH5.b(this);
            fVarH6.b(this);
            this.f42240j = m.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f42238h, fVarH7, this.f42232b.f41346J[0].c());
                c(this.f42239i, this.f42238h, 1, this.f42235e);
                return;
            }
            return;
        }
        d dVar6 = dVarArr2[1];
        if (dVar6.f41321d != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f42239i, fVarH8, -this.f42232b.f41346J[1].c());
                c(this.f42238h, this.f42239i, -1, this.f42235e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof i) || eVar4.G() == null) {
            return;
        }
        b(this.f42238h, this.f42232b.G().f41371e.f42238h, this.f42232b.Q());
        c(this.f42239i, this.f42238h, 1, this.f42235e);
    }

    @Override // p235p0.m
    public void e() {
        f fVar = this.f42238h;
        if (fVar.f42205j) {
            this.f42232b.F0(fVar.f42202g);
        }
    }

    @Override // p235p0.m
    void f() {
        this.f42233c = null;
        this.f42238h.c();
        this.f42239i.c();
        this.f42235e.c();
        this.f42237g = false;
    }

    @Override // p235p0.m
    boolean m() {
        return this.f42234d != e.b.MATCH_CONSTRAINT || this.f42232b.f41385l == 0;
    }

    void r() {
        this.f42237g = false;
        this.f42238h.c();
        this.f42238h.f42205j = false;
        this.f42239i.c();
        this.f42239i.f42205j = false;
        this.f42235e.f42205j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f42232b.r();
    }
}
