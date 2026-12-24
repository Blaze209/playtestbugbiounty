package p235p0;

import java.util.ArrayList;
import p205n0.d;
import p220o0.e;
import p220o0.f;
import p220o0.h;
import p220o0.i;
import p220o0.k;
import p220o0.l;

/* JADX INFO: compiled from: BasicMeasure.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<e> f42172a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f42173b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f42174c;

    /* JADX INFO: compiled from: BasicMeasure.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e.b f42175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e.b f42176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f42177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f42178d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f42179e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f42180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f42181g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f42182h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f42183i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f42184j;
    }

    /* JADX INFO: renamed from: p0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public interface InterfaceC0480b {
        void a();

        void b(e eVar, a aVar);
    }

    public b(f fVar) {
        this.f42174c = fVar;
    }

    private boolean a(InterfaceC0480b interfaceC0480b, e eVar, boolean z10) {
        this.f42173b.f42175a = eVar.y();
        this.f42173b.f42176b = eVar.M();
        this.f42173b.f42177c = eVar.P();
        this.f42173b.f42178d = eVar.v();
        a aVar = this.f42173b;
        aVar.f42183i = false;
        aVar.f42184j = z10;
        e.b bVar = aVar.f42175a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z11 = bVar == bVar2;
        boolean z12 = aVar.f42176b == bVar2;
        boolean z13 = z11 && eVar.f41353Q > 0.0f;
        boolean z14 = z12 && eVar.f41353Q > 0.0f;
        if (z13 && eVar.f41389n[0] == 4) {
            aVar.f42175a = e.b.FIXED;
        }
        if (z14 && eVar.f41389n[1] == 4) {
            aVar.f42176b = e.b.FIXED;
        }
        interfaceC0480b.b(eVar, aVar);
        eVar.E0(this.f42173b.f42179e);
        eVar.h0(this.f42173b.f42180f);
        eVar.g0(this.f42173b.f42182h);
        eVar.b0(this.f42173b.f42181g);
        a aVar2 = this.f42173b;
        aVar2.f42184j = false;
        return aVar2.f42183i;
    }

    private void b(f fVar) {
        int size = fVar.f41506w0.size();
        InterfaceC0480b interfaceC0480bU0 = fVar.U0();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = fVar.f41506w0.get(i10);
            if (!(eVar instanceof h) && (!eVar.f41371e.f42235e.f42205j || !eVar.f41373f.f42235e.f42205j)) {
                e.b bVarS = eVar.s(0);
                e.b bVarS2 = eVar.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar || eVar.f41385l == 1 || bVarS2 != bVar || eVar.f41387m == 1) {
                    a(interfaceC0480bU0, eVar, false);
                }
            }
        }
        interfaceC0480bU0.a();
    }

    private void c(f fVar, String str, int i10, int i11) {
        int iE = fVar.E();
        int iD = fVar.D();
        fVar.u0(0);
        fVar.t0(0);
        fVar.E0(i10);
        fVar.h0(i11);
        fVar.u0(iE);
        fVar.t0(iD);
        this.f42174c.K0();
    }

    /* JADX WARN: Code duplicated, block: B:140:0x020d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [p0.b] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v47, types: [int] */
    /* JADX WARN: Type inference failed for: r2v49 */
    public long d(f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean z10;
        boolean zS0;
        int i19;
        boolean z11;
        boolean z12;
        ?? r15;
        int i20;
        int i21;
        InterfaceC0480b interfaceC0480b;
        int i22;
        ?? r16;
        int i23;
        int i24;
        ?? r10;
        InterfaceC0480b interfaceC0480bU0 = fVar.U0();
        int size = fVar.f41506w0.size();
        int iP = fVar.P();
        int iV = fVar.v();
        boolean zB = k.b(i10, 128);
        ?? r11 = 1;
        boolean z13 = zB || k.b(i10, 64);
        if (z13) {
            for (int i25 = 0; i25 < size; i25++) {
                e eVar = fVar.f41506w0.get(i25);
                e.b bVarY = eVar.y();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                boolean z14 = (bVarY == bVar) && (eVar.M() == bVar) && eVar.t() > 0.0f;
                if ((eVar.V() && z14) || ((eVar.X() && z14) || (eVar instanceof l) || eVar.V() || eVar.X())) {
                    z13 = false;
                    break;
                }
            }
        }
        if (z13) {
            boolean z15 = d.f40437r;
        }
        int i26 = 2;
        if (z13 && ((i13 == 1073741824 && i15 == 1073741824) || zB)) {
            int iMin = Math.min(fVar.C(), i14);
            int iMin2 = Math.min(fVar.B(), i16);
            if (i13 == 1073741824 && fVar.P() != iMin) {
                fVar.E0(iMin);
                fVar.X0();
            }
            if (i15 == 1073741824 && fVar.v() != iMin2) {
                fVar.h0(iMin2);
                fVar.X0();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zS0 = fVar.R0(zB);
                i19 = 2;
                z10 = false;
            } else {
                zS0 = fVar.S0(zB);
                z10 = false;
                if (i13 == 1073741824) {
                    zS0 &= fVar.T0(zB, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    zS0 &= fVar.T0(zB, 1);
                    i19++;
                }
            }
            if (zS0) {
                fVar.I0(i13 == 1073741824 ? true : z10, i15 == 1073741824 ? true : z10);
            }
        } else {
            z10 = false;
            zS0 = false;
            i19 = 0;
        }
        if (zS0 && i19 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(fVar);
        }
        int iV0 = fVar.V0();
        int size2 = this.f42172a.size();
        if (size > 0) {
            c(fVar, "First pass", iP, iV);
        }
        if (size2 > 0) {
            e.b bVarY2 = fVar.y();
            e.b bVar2 = e.b.WRAP_CONTENT;
            boolean z16 = bVarY2 == bVar2 ? true : z10;
            boolean z17 = fVar.M() == bVar2 ? true : z10;
            int iMax = Math.max(fVar.P(), this.f42174c.E());
            int iMax2 = Math.max(fVar.v(), this.f42174c.D());
            boolean z18 = z10;
            ?? r17 = z18;
            ?? r14 = z18;
            while (r14 < size2) {
                e eVar2 = this.f42172a.get(r14);
                if (eVar2 instanceof l) {
                    int iP2 = eVar2.P();
                    int iV2 = eVar2.v();
                    int i27 = (r17 == true ? 1 : 0) | (a(interfaceC0480bU0, eVar2, r11) ? 1 : 0);
                    int iP3 = eVar2.P();
                    int iV3 = eVar2.v();
                    if (iP3 != iP2) {
                        eVar2.E0(iP3);
                        if (z16 && eVar2.I() > iMax) {
                            iMax = Math.max(iMax, eVar2.I() + eVar2.m(o0.d.b.RIGHT).c());
                        }
                        i24 = 1;
                    } else {
                        i24 = i27;
                    }
                    if (iV3 != iV2) {
                        eVar2.h0(iV3);
                        if (z17 && eVar2.p() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.p() + eVar2.m(o0.d.b.BOTTOM).c());
                        }
                        i24 = 1;
                    }
                    r17 = i24 | (((l) eVar2).V0() ? 1 : 0);
                    r10 = 1;
                } else {
                    r10 = r11;
                }
                int i28 = r14 + r10;
                r11 = r10;
                i26 = 2;
                iV0 = iV0;
                r14 = i28;
                r17 = r17;
            }
            int i29 = iV0;
            int i30 = i26;
            int i31 = 0;
            ?? r18 = r17;
            while (i31 < i30) {
                int i32 = 0;
                while (i32 < size2) {
                    e eVar3 = this.f42172a.get(i32);
                    if (!(eVar3 instanceof i) || (eVar3 instanceof l)) {
                        r15 = r18;
                        r15 = r18;
                        if ((eVar3 instanceof h) || eVar3.O() == 8 || ((eVar3.f41371e.f42235e.f42205j && eVar3.f41373f.f42235e.f42205j) || (eVar3 instanceof l))) {
                            r15 = r18;
                            i20 = size2;
                            interfaceC0480b = interfaceC0480bU0;
                            i21 = i31;
                            r16 = r15;
                        } else {
                            int iP4 = eVar3.P();
                            int iV4 = eVar3.v();
                            i20 = size2;
                            int iN = eVar3.n();
                            i21 = i31;
                            int i33 = (r15 == true ? 1 : 0) | (a(interfaceC0480bU0, eVar3, true) ? 1 : 0);
                            int iP5 = eVar3.P();
                            interfaceC0480b = interfaceC0480bU0;
                            int iV5 = eVar3.v();
                            if (iP5 != iP4) {
                                eVar3.E0(iP5);
                                if (z16 && eVar3.I() > iMax) {
                                    iMax = Math.max(iMax, eVar3.I() + eVar3.m(o0.d.b.RIGHT).c());
                                }
                                i22 = 1;
                            } else {
                                i22 = i33;
                            }
                            if (iV5 != iV4) {
                                eVar3.h0(iV5);
                                if (z17 && eVar3.p() > iMax2) {
                                    iMax2 = Math.max(iMax2, eVar3.p() + eVar3.m(o0.d.b.BOTTOM).c());
                                }
                                i22 = 1;
                            }
                            if (!eVar3.S() || iN == eVar3.n()) {
                                r16 = i22;
                            } else {
                                i23 = 1;
                                r16 = 1;
                            }
                        }
                        i23 = 1;
                    } else {
                        r15 = r18;
                        i20 = size2;
                        interfaceC0480b = interfaceC0480bU0;
                        i21 = i31;
                        r16 = r15;
                        i23 = 1;
                    }
                    i32 += i23;
                    size2 = i20;
                    interfaceC0480bU0 = interfaceC0480b;
                    i31 = i21;
                    r15 = r16;
                }
                r15 = r18;
                int i34 = size2;
                InterfaceC0480b interfaceC0480b2 = interfaceC0480bU0;
                int i35 = i31;
                if (r15 != 0) {
                    c(fVar, "intermediate pass", iP, iV);
                    r15 = 0;
                }
                i31 = i35 + 1;
                size2 = i34;
                interfaceC0480bU0 = interfaceC0480b2;
                i30 = 2;
                r18 = r15;
            }
            if (r18 != 0) {
                c(fVar, "2nd pass", iP, iV);
                if (fVar.P() < iMax) {
                    fVar.E0(iMax);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (fVar.v() < iMax2) {
                    fVar.h0(iMax2);
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (z12) {
                    c(fVar, "3rd pass", iP, iV);
                }
            }
            iV0 = i29;
        }
        fVar.g1(iV0);
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    public void e(f fVar) {
        this.f42172a.clear();
        int size = fVar.f41506w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = fVar.f41506w0.get(i10);
            e.b bVarY = eVar.y();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (bVarY != bVar) {
                e.b bVarY2 = eVar.y();
                e.b bVar2 = e.b.MATCH_PARENT;
                if (bVarY2 == bVar2 || eVar.M() == bVar || eVar.M() == bVar2) {
                    this.f42172a.add(eVar);
                }
            } else {
                this.f42172a.add(eVar);
            }
        }
        fVar.X0();
    }
}
