package p235p0;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p220o0.d;
import p220o0.f;
import p220o0.h;
import p220o0.j;

/* JADX INFO: compiled from: DependencyGraph.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f42187a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f42190d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f42188b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f42189c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<m> f42191e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<k> f42192f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0480b f42193g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f42194h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<k> f42195i = new ArrayList<>();

    public e(f fVar) {
        this.f42187a = fVar;
        this.f42190d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList<k> arrayList, k kVar) {
        m mVar = fVar.f42199d;
        if (mVar.f42233c == null) {
            f fVar3 = this.f42187a;
            if (mVar == fVar3.f41371e || mVar == fVar3.f41373f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(mVar, i11);
                arrayList.add(kVar);
            }
            mVar.f42233c = kVar;
            kVar.a(mVar);
            for (d dVar : mVar.f42238h.f42206k) {
                if (dVar instanceof f) {
                    a((f) dVar, i10, 0, fVar2, arrayList, kVar);
                }
            }
            for (d dVar2 : mVar.f42239i.f42206k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i10, 1, fVar2, arrayList, kVar);
                }
            }
            if (i10 == 1 && (mVar instanceof l)) {
                for (d dVar3 : ((l) mVar).f42228k.f42206k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i10, 2, fVar2, arrayList, kVar);
                    }
                }
            }
            for (f fVar4 : mVar.f42238h.f42207l) {
                if (fVar4 == fVar2) {
                    kVar.f42222b = true;
                }
                a(fVar4, i10, 0, fVar2, arrayList, kVar);
            }
            for (f fVar5 : mVar.f42239i.f42207l) {
                if (fVar5 == fVar2) {
                    kVar.f42222b = true;
                }
                a(fVar5, i10, 1, fVar2, arrayList, kVar);
            }
            if (i10 == 1 && (mVar instanceof l)) {
                Iterator<f> it = ((l) mVar).f42228k.f42207l.iterator();
                while (it.hasNext()) {
                    a(it.next(), i10, 2, fVar2, arrayList, kVar);
                }
            }
        }
    }

    private boolean b(f fVar) {
        int iP;
        o0.e.b bVar;
        int iV;
        o0.e.b bVar2;
        o0.e.b[] bVarArr;
        o0.e.b bVar3;
        o0.e.b bVar4;
        o0.e.b bVar5;
        o0.e.b bVar6;
        for (p220o0.e eVar : fVar.f41506w0) {
            o0.e.b[] bVarArr2 = eVar.f41349M;
            o0.e.b bVar7 = bVarArr2[0];
            o0.e.b bVar8 = bVarArr2[1];
            if (eVar.O() == 8) {
                eVar.f41363a = true;
            } else {
                if (eVar.f41395q < 1.0f && bVar7 == o0.e.b.MATCH_CONSTRAINT) {
                    eVar.f41385l = 2;
                }
                if (eVar.f41401t < 1.0f && bVar8 == o0.e.b.MATCH_CONSTRAINT) {
                    eVar.f41387m = 2;
                }
                if (eVar.t() > 0.0f) {
                    o0.e.b bVar9 = o0.e.b.MATCH_CONSTRAINT;
                    if (bVar7 == bVar9 && (bVar8 == o0.e.b.WRAP_CONTENT || bVar8 == o0.e.b.FIXED)) {
                        eVar.f41385l = 3;
                    } else if (bVar8 == bVar9 && (bVar7 == o0.e.b.WRAP_CONTENT || bVar7 == o0.e.b.FIXED)) {
                        eVar.f41387m = 3;
                    } else if (bVar7 == bVar9 && bVar8 == bVar9) {
                        if (eVar.f41385l == 0) {
                            eVar.f41385l = 3;
                        }
                        if (eVar.f41387m == 0) {
                            eVar.f41387m = 3;
                        }
                    }
                }
                o0.e.b bVar10 = o0.e.b.MATCH_CONSTRAINT;
                if (bVar7 == bVar10 && eVar.f41385l == 1 && (eVar.f41338B.f41321d == null || eVar.f41340D.f41321d == null)) {
                    bVar7 = o0.e.b.WRAP_CONTENT;
                }
                o0.e.b bVar11 = bVar7;
                if (bVar8 == bVar10 && eVar.f41387m == 1 && (eVar.f41339C.f41321d == null || eVar.f41341E.f41321d == null)) {
                    bVar8 = o0.e.b.WRAP_CONTENT;
                }
                o0.e.b bVar12 = bVar8;
                j jVar = eVar.f41371e;
                jVar.f42234d = bVar11;
                int i10 = eVar.f41385l;
                jVar.f42231a = i10;
                l lVar = eVar.f41373f;
                lVar.f42234d = bVar12;
                int i11 = eVar.f41387m;
                lVar.f42231a = i11;
                o0.e.b bVar13 = o0.e.b.MATCH_PARENT;
                if ((bVar11 == bVar13 || bVar11 == o0.e.b.FIXED || bVar11 == o0.e.b.WRAP_CONTENT) && (bVar12 == bVar13 || bVar12 == o0.e.b.FIXED || bVar12 == o0.e.b.WRAP_CONTENT)) {
                    int iP2 = eVar.P();
                    if (bVar11 == bVar13) {
                        iP = (fVar.P() - eVar.f41338B.f41322e) - eVar.f41340D.f41322e;
                        bVar = o0.e.b.FIXED;
                    } else {
                        iP = iP2;
                        bVar = bVar11;
                    }
                    int iV2 = eVar.v();
                    if (bVar12 == bVar13) {
                        iV = (fVar.v() - eVar.f41339C.f41322e) - eVar.f41341E.f41322e;
                        bVar2 = o0.e.b.FIXED;
                    } else {
                        iV = iV2;
                        bVar2 = bVar12;
                    }
                    l(eVar, bVar, iP, bVar2, iV);
                    eVar.f41371e.f42235e.d(eVar.P());
                    eVar.f41373f.f42235e.d(eVar.v());
                    eVar.f41363a = true;
                } else {
                    if (bVar11 == bVar10 && (bVar12 == (bVar6 = o0.e.b.WRAP_CONTENT) || bVar12 == o0.e.b.FIXED)) {
                        if (i10 == 3) {
                            if (bVar12 == bVar6) {
                                l(eVar, bVar6, 0, bVar6, 0);
                            }
                            int iV3 = eVar.v();
                            int i12 = (int) ((iV3 * eVar.f41353Q) + 0.5f);
                            o0.e.b bVar14 = o0.e.b.FIXED;
                            l(eVar, bVar14, i12, bVar14, iV3);
                            eVar.f41371e.f42235e.d(eVar.P());
                            eVar.f41373f.f42235e.d(eVar.v());
                            eVar.f41363a = true;
                        } else if (i10 == 1) {
                            l(eVar, bVar6, 0, bVar12, 0);
                            eVar.f41371e.f42235e.f42217m = eVar.P();
                        } else if (i10 == 2) {
                            o0.e.b bVar15 = fVar.f41349M[0];
                            o0.e.b bVar16 = o0.e.b.FIXED;
                            if (bVar15 == bVar16 || bVar15 == bVar13) {
                                l(eVar, bVar16, (int) ((eVar.f41395q * fVar.P()) + 0.5f), bVar12, eVar.v());
                                eVar.f41371e.f42235e.d(eVar.P());
                                eVar.f41373f.f42235e.d(eVar.v());
                                eVar.f41363a = true;
                            }
                        } else {
                            d[] dVarArr = eVar.f41346J;
                            if (dVarArr[0].f41321d == null || dVarArr[1].f41321d == null) {
                                l(eVar, bVar6, 0, bVar12, 0);
                                eVar.f41371e.f42235e.d(eVar.P());
                                eVar.f41373f.f42235e.d(eVar.v());
                                eVar.f41363a = true;
                            }
                        }
                    }
                    if (bVar12 == bVar10 && (bVar11 == (bVar5 = o0.e.b.WRAP_CONTENT) || bVar11 == o0.e.b.FIXED)) {
                        if (i11 == 3) {
                            if (bVar11 == bVar5) {
                                l(eVar, bVar5, 0, bVar5, 0);
                            }
                            int iP3 = eVar.P();
                            float f10 = eVar.f41353Q;
                            if (eVar.u() == -1) {
                                f10 = 1.0f / f10;
                            }
                            o0.e.b bVar17 = o0.e.b.FIXED;
                            l(eVar, bVar17, iP3, bVar17, (int) ((iP3 * f10) + 0.5f));
                            eVar.f41371e.f42235e.d(eVar.P());
                            eVar.f41373f.f42235e.d(eVar.v());
                            eVar.f41363a = true;
                        } else if (i11 == 1) {
                            l(eVar, bVar11, 0, bVar5, 0);
                            eVar.f41373f.f42235e.f42217m = eVar.v();
                        } else if (i11 == 2) {
                            o0.e.b bVar18 = fVar.f41349M[1];
                            o0.e.b bVar19 = o0.e.b.FIXED;
                            if (bVar18 == bVar19 || bVar18 == bVar13) {
                                l(eVar, bVar11, eVar.P(), bVar19, (int) ((eVar.f41401t * fVar.v()) + 0.5f));
                                eVar.f41371e.f42235e.d(eVar.P());
                                eVar.f41373f.f42235e.d(eVar.v());
                                eVar.f41363a = true;
                            }
                        } else {
                            d[] dVarArr2 = eVar.f41346J;
                            if (dVarArr2[2].f41321d == null || dVarArr2[3].f41321d == null) {
                                l(eVar, bVar5, 0, bVar12, 0);
                                eVar.f41371e.f42235e.d(eVar.P());
                                eVar.f41373f.f42235e.d(eVar.v());
                                eVar.f41363a = true;
                            }
                        }
                    }
                    if (bVar11 == bVar10 && bVar12 == bVar10) {
                        if (i10 == 1 || i11 == 1) {
                            o0.e.b bVar20 = o0.e.b.WRAP_CONTENT;
                            l(eVar, bVar20, 0, bVar20, 0);
                            eVar.f41371e.f42235e.f42217m = eVar.P();
                            eVar.f41373f.f42235e.f42217m = eVar.v();
                        } else if (i11 == 2 && i10 == 2 && ((bVar3 = (bVarArr = fVar.f41349M)[0]) == (bVar4 = o0.e.b.FIXED) || bVar3 == bVar4)) {
                            o0.e.b bVar21 = bVarArr[1];
                            if (bVar21 == bVar4 || bVar21 == bVar4) {
                                l(eVar, bVar4, (int) ((eVar.f41395q * fVar.P()) + 0.5f), bVar4, (int) ((eVar.f41401t * fVar.v()) + 0.5f));
                                eVar.f41371e.f42235e.d(eVar.P());
                                eVar.f41373f.f42235e.d(eVar.v());
                                eVar.f41363a = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private int e(f fVar, int i10) {
        int size = this.f42195i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, this.f42195i.get(i11).b(fVar, i10));
        }
        return (int) jMax;
    }

    private void i(m mVar, int i10, ArrayList<k> arrayList) {
        for (d dVar : mVar.f42238h.f42206k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, mVar.f42239i, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f42238h, i10, 0, mVar.f42239i, arrayList, null);
            }
        }
        for (d dVar2 : mVar.f42239i.f42206k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, mVar.f42238h, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f42239i, i10, 1, mVar.f42238h, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (d dVar3 : ((l) mVar).f42228k.f42206k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i10, 2, null, arrayList, null);
                }
            }
        }
    }

    private void l(p220o0.e eVar, o0.e.b bVar, int i10, o0.e.b bVar2, int i11) {
        b.a aVar = this.f42194h;
        aVar.f42175a = bVar;
        aVar.f42176b = bVar2;
        aVar.f42177c = i10;
        aVar.f42178d = i11;
        this.f42193g.b(eVar, aVar);
        eVar.E0(this.f42194h.f42179e);
        eVar.h0(this.f42194h.f42180f);
        eVar.g0(this.f42194h.f42182h);
        eVar.b0(this.f42194h.f42181g);
    }

    public void c() {
        d(this.f42191e);
        this.f42195i.clear();
        k.f42220h = 0;
        i(this.f42187a.f41371e, 0, this.f42195i);
        i(this.f42187a.f41373f, 1, this.f42195i);
        this.f42188b = false;
    }

    public void d(ArrayList<m> arrayList) {
        arrayList.clear();
        this.f42190d.f41371e.f();
        this.f42190d.f41373f.f();
        arrayList.add(this.f42190d.f41371e);
        arrayList.add(this.f42190d.f41373f);
        HashSet hashSet = null;
        for (p220o0.e eVar : this.f42190d.f41506w0) {
            if (eVar instanceof h) {
                arrayList.add(new h(eVar));
            } else {
                if (eVar.V()) {
                    if (eVar.f41367c == null) {
                        eVar.f41367c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f41367c);
                } else {
                    arrayList.add(eVar.f41371e);
                }
                if (eVar.X()) {
                    if (eVar.f41369d == null) {
                        eVar.f41369d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f41369d);
                } else {
                    arrayList.add(eVar.f41373f);
                }
                if (eVar instanceof j) {
                    arrayList.add(new i(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<m> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (m mVar : arrayList) {
            if (mVar.f42232b != this.f42190d) {
                mVar.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f42188b || this.f42189c) {
            for (p220o0.e eVar : this.f42187a.f41506w0) {
                eVar.f41363a = false;
                eVar.f41371e.r();
                eVar.f41373f.q();
            }
            f fVar = this.f42187a;
            fVar.f41363a = false;
            fVar.f41371e.r();
            this.f42187a.f41373f.q();
            this.f42189c = false;
        }
        if (b(this.f42190d)) {
            return false;
        }
        this.f42187a.F0(0);
        this.f42187a.G0(0);
        o0.e.b bVarS = this.f42187a.s(0);
        o0.e.b bVarS2 = this.f42187a.s(1);
        if (this.f42188b) {
            c();
        }
        int iQ = this.f42187a.Q();
        int iR = this.f42187a.R();
        this.f42187a.f41371e.f42238h.d(iQ);
        this.f42187a.f41373f.f42238h.d(iR);
        m();
        o0.e.b bVar = o0.e.b.WRAP_CONTENT;
        if (bVarS == bVar || bVarS2 == bVar) {
            if (z10) {
                Iterator<m> it = this.f42191e.iterator();
                while (it.hasNext()) {
                    if (!it.next().m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarS == o0.e.b.WRAP_CONTENT) {
                this.f42187a.l0(o0.e.b.FIXED);
                f fVar2 = this.f42187a;
                fVar2.E0(e(fVar2, 0));
                f fVar3 = this.f42187a;
                fVar3.f41371e.f42235e.d(fVar3.P());
            }
            if (z10 && bVarS2 == o0.e.b.WRAP_CONTENT) {
                this.f42187a.A0(o0.e.b.FIXED);
                f fVar4 = this.f42187a;
                fVar4.h0(e(fVar4, 1));
                f fVar5 = this.f42187a;
                fVar5.f41373f.f42235e.d(fVar5.v());
            }
        }
        f fVar6 = this.f42187a;
        o0.e.b bVar2 = fVar6.f41349M[0];
        o0.e.b bVar3 = o0.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == o0.e.b.MATCH_PARENT) {
            int iP = fVar6.P() + iQ;
            this.f42187a.f41371e.f42239i.d(iP);
            this.f42187a.f41371e.f42235e.d(iP - iQ);
            m();
            f fVar7 = this.f42187a;
            o0.e.b bVar4 = fVar7.f41349M[1];
            if (bVar4 == bVar3 || bVar4 == o0.e.b.MATCH_PARENT) {
                int iV = fVar7.v() + iR;
                this.f42187a.f41373f.f42239i.d(iV);
                this.f42187a.f41373f.f42235e.d(iV - iR);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        for (m mVar : this.f42191e) {
            if (mVar.f42232b != this.f42187a || mVar.f42237g) {
                mVar.e();
            }
        }
        for (m mVar2 : this.f42191e) {
            if (z11 || mVar2.f42232b != this.f42187a) {
                if (!mVar2.f42238h.f42205j || ((!mVar2.f42239i.f42205j && !(mVar2 instanceof h)) || (!mVar2.f42235e.f42205j && !(mVar2 instanceof c) && !(mVar2 instanceof h)))) {
                    this.f42187a.l0(bVarS);
                    this.f42187a.A0(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f42187a.l0(bVarS);
        this.f42187a.A0(bVarS2);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f42188b) {
            for (p220o0.e eVar : this.f42187a.f41506w0) {
                eVar.f41363a = false;
                j jVar = eVar.f41371e;
                jVar.f42235e.f42205j = false;
                jVar.f42237g = false;
                jVar.r();
                l lVar = eVar.f41373f;
                lVar.f42235e.f42205j = false;
                lVar.f42237g = false;
                lVar.q();
            }
            f fVar = this.f42187a;
            fVar.f41363a = false;
            j jVar2 = fVar.f41371e;
            jVar2.f42235e.f42205j = false;
            jVar2.f42237g = false;
            jVar2.r();
            l lVar2 = this.f42187a.f41373f;
            lVar2.f42235e.f42205j = false;
            lVar2.f42237g = false;
            lVar2.q();
            c();
        }
        if (b(this.f42190d)) {
            return false;
        }
        this.f42187a.F0(0);
        this.f42187a.G0(0);
        this.f42187a.f41371e.f42238h.d(0);
        this.f42187a.f41373f.f42238h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z10, int i10) {
        boolean z11;
        o0.e.b bVar;
        boolean z12 = false;
        o0.e.b bVarS = this.f42187a.s(0);
        o0.e.b bVarS2 = this.f42187a.s(1);
        int iQ = this.f42187a.Q();
        int iR = this.f42187a.R();
        if (z10 && (bVarS == (bVar = o0.e.b.WRAP_CONTENT) || bVarS2 == bVar)) {
            for (m mVar : this.f42191e) {
                if (mVar.f42236f == i10 && !mVar.m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarS == o0.e.b.WRAP_CONTENT) {
                    this.f42187a.l0(o0.e.b.FIXED);
                    f fVar = this.f42187a;
                    fVar.E0(e(fVar, 0));
                    f fVar2 = this.f42187a;
                    fVar2.f41371e.f42235e.d(fVar2.P());
                }
            } else if (z10 && bVarS2 == o0.e.b.WRAP_CONTENT) {
                this.f42187a.A0(o0.e.b.FIXED);
                f fVar3 = this.f42187a;
                fVar3.h0(e(fVar3, 1));
                f fVar4 = this.f42187a;
                fVar4.f41373f.f42235e.d(fVar4.v());
            }
        }
        if (i10 == 0) {
            f fVar5 = this.f42187a;
            o0.e.b bVar2 = fVar5.f41349M[0];
            if (bVar2 == o0.e.b.FIXED || bVar2 == o0.e.b.MATCH_PARENT) {
                int iP = fVar5.P() + iQ;
                this.f42187a.f41371e.f42239i.d(iP);
                this.f42187a.f41371e.f42235e.d(iP - iQ);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            f fVar6 = this.f42187a;
            o0.e.b bVar3 = fVar6.f41349M[1];
            if (bVar3 == o0.e.b.FIXED || bVar3 == o0.e.b.MATCH_PARENT) {
                int iV = fVar6.v() + iR;
                this.f42187a.f41373f.f42239i.d(iV);
                this.f42187a.f41373f.f42235e.d(iV - iR);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m();
        for (m mVar2 : this.f42191e) {
            if (mVar2.f42236f == i10 && (mVar2.f42232b != this.f42187a || mVar2.f42237g)) {
                mVar2.e();
            }
        }
        for (m mVar3 : this.f42191e) {
            if (mVar3.f42236f == i10 && (z11 || mVar3.f42232b != this.f42187a)) {
                if (!mVar3.f42238h.f42205j || !mVar3.f42239i.f42205j || (!(mVar3 instanceof c) && !mVar3.f42235e.f42205j)) {
                    this.f42187a.l0(bVarS);
                    this.f42187a.A0(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f42187a.l0(bVarS);
        this.f42187a.A0(bVarS2);
        return z12;
    }

    public void j() {
        this.f42188b = true;
    }

    public void k() {
        this.f42189c = true;
    }

    public void m() {
        g gVar;
        for (p220o0.e eVar : this.f42187a.f41506w0) {
            if (!eVar.f41363a) {
                o0.e.b[] bVarArr = eVar.f41349M;
                boolean z10 = false;
                o0.e.b bVar = bVarArr[0];
                o0.e.b bVar2 = bVarArr[1];
                int i10 = eVar.f41385l;
                int i11 = eVar.f41387m;
                o0.e.b bVar3 = o0.e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == o0.e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == o0.e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                g gVar2 = eVar.f41371e.f42235e;
                boolean z12 = gVar2.f42205j;
                g gVar3 = eVar.f41373f.f42235e;
                boolean z13 = gVar3.f42205j;
                if (z12 && z13) {
                    o0.e.b bVar4 = o0.e.b.FIXED;
                    l(eVar, bVar4, gVar2.f42202g, bVar4, gVar3.f42202g);
                    eVar.f41363a = true;
                } else if (z12 && z10) {
                    l(eVar, o0.e.b.FIXED, gVar2.f42202g, bVar3, gVar3.f42202g);
                    if (bVar2 == o0.e.b.MATCH_CONSTRAINT) {
                        eVar.f41373f.f42235e.f42217m = eVar.v();
                    } else {
                        eVar.f41373f.f42235e.d(eVar.v());
                        eVar.f41363a = true;
                    }
                } else if (z13 && z11) {
                    l(eVar, bVar3, gVar2.f42202g, o0.e.b.FIXED, gVar3.f42202g);
                    if (bVar == o0.e.b.MATCH_CONSTRAINT) {
                        eVar.f41371e.f42235e.f42217m = eVar.P();
                    } else {
                        eVar.f41371e.f42235e.d(eVar.P());
                        eVar.f41363a = true;
                    }
                }
                if (eVar.f41363a && (gVar = eVar.f41373f.f42229l) != null) {
                    gVar.d(eVar.n());
                }
            }
        }
    }

    public void n(b.InterfaceC0480b interfaceC0480b) {
        this.f42193g = interfaceC0480b;
    }
}
