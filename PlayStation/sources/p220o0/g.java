package p220o0;

import java.util.ArrayList;
import p205n0.d;

/* JADX INFO: compiled from: Flow.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends l {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private e[] f41463i1;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f41440L0 = -1;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f41441M0 = -1;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f41442N0 = -1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f41443O0 = -1;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f41444P0 = -1;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f41445Q0 = -1;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private float f41446R0 = 0.5f;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private float f41447S0 = 0.5f;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private float f41448T0 = 0.5f;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private float f41449U0 = 0.5f;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private float f41450V0 = 0.5f;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private float f41451W0 = 0.5f;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private int f41452X0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private int f41453Y0 = 0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private int f41454Z0 = 2;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f41455a1 = 2;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f41456b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f41457c1 = -1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f41458d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private ArrayList<a> f41459e1 = new ArrayList<>();

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private e[] f41460f1 = null;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private e[] f41461g1 = null;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int[] f41462h1 = null;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private int f41464j1 = 0;

    /* JADX INFO: compiled from: Flow.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f41465a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f41468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f41469e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f41470f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f41471g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f41472h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f41473i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f41474j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f41475k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f41481q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f41466b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f41467c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f41476l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f41477m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f41478n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f41479o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f41480p = 0;

        public a(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11) {
            this.f41472h = 0;
            this.f41473i = 0;
            this.f41474j = 0;
            this.f41475k = 0;
            this.f41481q = 0;
            this.f41465a = i10;
            this.f41468d = dVar;
            this.f41469e = dVar2;
            this.f41470f = dVar3;
            this.f41471g = dVar4;
            this.f41472h = g.this.P0();
            this.f41473i = g.this.R0();
            this.f41474j = g.this.Q0();
            this.f41475k = g.this.O0();
            this.f41481q = i11;
        }

        private void h() {
            this.f41476l = 0;
            this.f41477m = 0;
            this.f41466b = null;
            this.f41467c = 0;
            int i10 = this.f41479o;
            for (int i11 = 0; i11 < i10 && this.f41478n + i11 < g.this.f41464j1; i11++) {
                e eVar = g.this.f41463i1[this.f41478n + i11];
                if (this.f41465a == 0) {
                    int iP = eVar.P();
                    int i12 = g.this.f41452X0;
                    if (eVar.O() == 8) {
                        i12 = 0;
                    }
                    this.f41476l += iP + i12;
                    int iA1 = g.this.A1(eVar, this.f41481q);
                    if (this.f41466b == null || this.f41467c < iA1) {
                        this.f41466b = eVar;
                        this.f41467c = iA1;
                        this.f41477m = iA1;
                    }
                } else {
                    int iB1 = g.this.B1(eVar, this.f41481q);
                    int iA2 = g.this.A1(eVar, this.f41481q);
                    int i13 = g.this.f41453Y0;
                    if (eVar.O() == 8) {
                        i13 = 0;
                    }
                    this.f41477m += iA2 + i13;
                    if (this.f41466b == null || this.f41467c < iB1) {
                        this.f41466b = eVar;
                        this.f41467c = iB1;
                        this.f41476l = iB1;
                    }
                }
            }
        }

        public void b(e eVar) {
            if (this.f41465a == 0) {
                int iB1 = g.this.B1(eVar, this.f41481q);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    this.f41480p++;
                    iB1 = 0;
                }
                this.f41476l += iB1 + (eVar.O() != 8 ? g.this.f41452X0 : 0);
                int iA1 = g.this.A1(eVar, this.f41481q);
                if (this.f41466b == null || this.f41467c < iA1) {
                    this.f41466b = eVar;
                    this.f41467c = iA1;
                    this.f41477m = iA1;
                }
            } else {
                int iB2 = g.this.B1(eVar, this.f41481q);
                int iA2 = g.this.A1(eVar, this.f41481q);
                if (eVar.M() == e.b.MATCH_CONSTRAINT) {
                    this.f41480p++;
                    iA2 = 0;
                }
                this.f41477m += iA2 + (eVar.O() != 8 ? g.this.f41453Y0 : 0);
                if (this.f41466b == null || this.f41467c < iB2) {
                    this.f41466b = eVar;
                    this.f41467c = iB2;
                    this.f41476l = iB2;
                }
            }
            this.f41479o++;
        }

        public void c() {
            this.f41467c = 0;
            this.f41466b = null;
            this.f41476l = 0;
            this.f41477m = 0;
            this.f41478n = 0;
            this.f41479o = 0;
            this.f41480p = 0;
        }

        public void d(boolean z10, int i10, boolean z11) {
            e eVar;
            char c10;
            int i11 = this.f41479o;
            for (int i12 = 0; i12 < i11 && this.f41478n + i12 < g.this.f41464j1; i12++) {
                e eVar2 = g.this.f41463i1[this.f41478n + i12];
                if (eVar2 != null) {
                    eVar2.Z();
                }
            }
            if (i11 == 0 || this.f41466b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i13 = -1;
            int i14 = -1;
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = z10 ? (i11 - 1) - i15 : i15;
                if (this.f41478n + i16 >= g.this.f41464j1) {
                    break;
                }
                if (g.this.f41463i1[this.f41478n + i16].O() == 0) {
                    if (i13 == -1) {
                        i13 = i15;
                    }
                    i14 = i15;
                }
            }
            e eVar3 = null;
            if (this.f41465a != 0) {
                e eVar4 = this.f41466b;
                eVar4.j0(g.this.f41440L0);
                int i17 = this.f41472h;
                if (i10 > 0) {
                    i17 += g.this.f41452X0;
                }
                if (z10) {
                    eVar4.f41340D.a(this.f41470f, i17);
                    if (z11) {
                        eVar4.f41338B.a(this.f41468d, this.f41474j);
                    }
                    if (i10 > 0) {
                        this.f41470f.f41319b.f41338B.a(eVar4.f41340D, 0);
                    }
                } else {
                    eVar4.f41338B.a(this.f41468d, i17);
                    if (z11) {
                        eVar4.f41340D.a(this.f41470f, this.f41474j);
                    }
                    if (i10 > 0) {
                        this.f41468d.f41319b.f41340D.a(eVar4.f41338B, 0);
                    }
                }
                int i18 = 0;
                while (i18 < i11 && this.f41478n + i18 < g.this.f41464j1) {
                    e eVar5 = g.this.f41463i1[this.f41478n + i18];
                    if (i18 == 0) {
                        eVar5.j(eVar5.f41339C, this.f41469e, this.f41473i);
                        int i19 = g.this.f41441M0;
                        float f10 = g.this.f41447S0;
                        if (this.f41478n == 0 && g.this.f41443O0 != -1) {
                            i19 = g.this.f41443O0;
                            f10 = g.this.f41449U0;
                        } else if (z11 && g.this.f41445Q0 != -1) {
                            i19 = g.this.f41445Q0;
                            f10 = g.this.f41451W0;
                        }
                        eVar5.y0(i19);
                        eVar5.x0(f10);
                    }
                    if (i18 == i11 - 1) {
                        eVar5.j(eVar5.f41341E, this.f41471g, this.f41475k);
                    }
                    if (eVar3 != null) {
                        eVar5.f41339C.a(eVar3.f41341E, g.this.f41453Y0);
                        if (i18 == i13) {
                            eVar5.f41339C.n(this.f41473i);
                        }
                        eVar3.f41341E.a(eVar5.f41339C, 0);
                        if (i18 == i14 + 1) {
                            eVar3.f41341E.n(this.f41475k);
                        }
                    }
                    if (eVar5 != eVar4) {
                        if (z10) {
                            int i20 = g.this.f41454Z0;
                            if (i20 == 0) {
                                eVar5.f41340D.a(eVar4.f41340D, 0);
                            } else if (i20 == 1) {
                                eVar5.f41338B.a(eVar4.f41338B, 0);
                            } else if (i20 == 2) {
                                eVar5.f41338B.a(eVar4.f41338B, 0);
                                eVar5.f41340D.a(eVar4.f41340D, 0);
                            }
                        } else {
                            int i21 = g.this.f41454Z0;
                            if (i21 == 0) {
                                eVar5.f41338B.a(eVar4.f41338B, 0);
                            } else if (i21 == 1) {
                                eVar5.f41340D.a(eVar4.f41340D, 0);
                            } else if (i21 == 2) {
                                if (z12) {
                                    eVar5.f41338B.a(this.f41468d, this.f41472h);
                                    eVar5.f41340D.a(this.f41470f, this.f41474j);
                                } else {
                                    eVar5.f41338B.a(eVar4.f41338B, 0);
                                    eVar5.f41340D.a(eVar4.f41340D, 0);
                                }
                            }
                        }
                    }
                    i18++;
                    eVar3 = eVar5;
                }
                return;
            }
            e eVar6 = this.f41466b;
            eVar6.y0(g.this.f41441M0);
            int i22 = this.f41473i;
            if (i10 > 0) {
                i22 += g.this.f41453Y0;
            }
            eVar6.f41339C.a(this.f41469e, i22);
            if (z11) {
                eVar6.f41341E.a(this.f41471g, this.f41475k);
            }
            if (i10 > 0) {
                this.f41469e.f41319b.f41341E.a(eVar6.f41339C, 0);
            }
            if (g.this.f41455a1 != 3 || eVar6.S()) {
                eVar = eVar6;
                break;
            }
            int i23 = 0;
            while (true) {
                if (i23 < i11) {
                    int i24 = z10 ? (i11 - 1) - i23 : i23;
                    if (this.f41478n + i24 < g.this.f41464j1) {
                        eVar = g.this.f41463i1[this.f41478n + i24];
                        if (eVar.S()) {
                            break;
                        } else {
                            i23++;
                        }
                    }
                }
                eVar = eVar6;
                break;
            }
            int i25 = 0;
            while (i25 < i11) {
                int i26 = z10 ? (i11 - 1) - i25 : i25;
                if (this.f41478n + i26 >= g.this.f41464j1) {
                    return;
                }
                e eVar7 = g.this.f41463i1[this.f41478n + i26];
                if (i25 == 0) {
                    eVar7.j(eVar7.f41338B, this.f41468d, this.f41472h);
                }
                if (i26 == 0) {
                    int i27 = g.this.f41440L0;
                    float f11 = g.this.f41446R0;
                    if (this.f41478n == 0 && g.this.f41442N0 != -1) {
                        i27 = g.this.f41442N0;
                        f11 = g.this.f41448T0;
                    } else if (z11 && g.this.f41444P0 != -1) {
                        i27 = g.this.f41444P0;
                        f11 = g.this.f41450V0;
                    }
                    eVar7.j0(i27);
                    eVar7.i0(f11);
                }
                if (i25 == i11 - 1) {
                    eVar7.j(eVar7.f41340D, this.f41470f, this.f41474j);
                }
                if (eVar3 != null) {
                    eVar7.f41338B.a(eVar3.f41340D, g.this.f41452X0);
                    if (i25 == i13) {
                        eVar7.f41338B.n(this.f41472h);
                    }
                    eVar3.f41340D.a(eVar7.f41338B, 0);
                    if (i25 == i14 + 1) {
                        eVar3.f41340D.n(this.f41474j);
                    }
                }
                if (eVar7 != eVar6) {
                    c10 = 3;
                    if (g.this.f41455a1 == 3 && eVar.S() && eVar7 != eVar && eVar7.S()) {
                        eVar7.f41342F.a(eVar.f41342F, 0);
                    } else {
                        int i28 = g.this.f41455a1;
                        if (i28 == 0) {
                            eVar7.f41339C.a(eVar6.f41339C, 0);
                        } else if (i28 == 1) {
                            eVar7.f41341E.a(eVar6.f41341E, 0);
                        } else if (z12) {
                            eVar7.f41339C.a(this.f41469e, this.f41473i);
                            eVar7.f41341E.a(this.f41471g, this.f41475k);
                        } else {
                            eVar7.f41339C.a(eVar6.f41339C, 0);
                            eVar7.f41341E.a(eVar6.f41341E, 0);
                        }
                    }
                } else {
                    c10 = 3;
                }
                i25++;
                eVar3 = eVar7;
            }
        }

        public int e() {
            return this.f41465a == 1 ? this.f41477m - g.this.f41453Y0 : this.f41477m;
        }

        public int f() {
            return this.f41465a == 0 ? this.f41476l - g.this.f41452X0 : this.f41476l;
        }

        public void g(int i10) {
            int i11 = this.f41480p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f41479o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f41478n + i14 < g.this.f41464j1; i14++) {
                e eVar = g.this.f41463i1[this.f41478n + i14];
                if (this.f41465a == 0) {
                    if (eVar != null && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f41385l == 0) {
                        g.this.T0(eVar, e.b.FIXED, i13, eVar.M(), eVar.v());
                    }
                } else if (eVar != null && eVar.M() == e.b.MATCH_CONSTRAINT && eVar.f41387m == 0) {
                    g.this.T0(eVar, eVar.y(), eVar.P(), e.b.FIXED, i13);
                }
            }
            h();
        }

        public void i(int i10) {
            this.f41478n = i10;
        }

        public void j(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11, int i12, int i13, int i14, int i15) {
            this.f41465a = i10;
            this.f41468d = dVar;
            this.f41469e = dVar2;
            this.f41470f = dVar3;
            this.f41471g = dVar4;
            this.f41472h = i11;
            this.f41473i = i12;
            this.f41474j = i13;
            this.f41475k = i14;
            this.f41481q = i15;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A1(e eVar, int i10) {
        if (eVar == null) {
            return 0;
        }
        if (eVar.M() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f41387m;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f41401t * i10);
                if (i12 != eVar.v()) {
                    T0(eVar, eVar.y(), eVar.P(), e.b.FIXED, i12);
                }
                return i12;
            }
            if (i11 == 1) {
                return eVar.v();
            }
            if (i11 == 3) {
                return (int) ((eVar.P() * eVar.f41353Q) + 0.5f);
            }
        }
        return eVar.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B1(e eVar, int i10) {
        if (eVar == null) {
            return 0;
        }
        if (eVar.y() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f41385l;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f41395q * i10);
                if (i12 != eVar.P()) {
                    T0(eVar, e.b.FIXED, i12, eVar.M(), eVar.v());
                }
                return i12;
            }
            if (i11 == 1) {
                return eVar.P();
            }
            if (i11 == 3) {
                return (int) ((eVar.v() * eVar.f41353Q) + 0.5f);
            }
        }
        return eVar.P();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void C1(p220o0.e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p220o0.g.C1(o0.e[], int, int, int, int[]):void");
    }

    private void D1(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        int i14;
        int i15;
        d dVar;
        int iQ0;
        d dVar2;
        int iO0;
        int i16;
        if (i10 == 0) {
            return;
        }
        this.f41459e1.clear();
        a aVar = new a(i11, this.f41338B, this.f41339C, this.f41340D, this.f41341E, i12);
        this.f41459e1.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                e eVar = eVarArr[i18];
                int iB1 = B1(eVar, i12);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i12 || (this.f41452X0 + i17) + iB1 > i12) && aVar.f41466b != null;
                if (!z10 && i18 > 0 && (i16 = this.f41457c1) > 0 && i18 % i16 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = new a(i11, this.f41338B, this.f41339C, this.f41340D, this.f41341E, i12);
                    aVar.i(i18);
                    this.f41459e1.add(aVar);
                } else {
                    if (i18 > 0) {
                        i17 += this.f41452X0 + iB1;
                    }
                    aVar.b(eVar);
                    i18++;
                    i13 = i19;
                }
                i17 = iB1;
                aVar.b(eVar);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                e eVar2 = eVarArr[i21];
                int iA1 = A1(eVar2, i12);
                if (eVar2.M() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i12 || (this.f41453Y0 + i20) + iA1 > i12) && aVar.f41466b != null;
                if (!z11 && i21 > 0 && (i14 = this.f41457c1) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = new a(i11, this.f41338B, this.f41339C, this.f41340D, this.f41341E, i12);
                    aVar.i(i21);
                    this.f41459e1.add(aVar);
                } else {
                    if (i21 > 0) {
                        i20 += this.f41453Y0 + iA1;
                    }
                    aVar.b(eVar2);
                    i21++;
                    i13 = i22;
                }
                i20 = iA1;
                aVar.b(eVar2);
                i21++;
                i13 = i22;
            }
        }
        int size = this.f41459e1.size();
        d dVar3 = this.f41338B;
        d dVar4 = this.f41339C;
        d dVar5 = this.f41340D;
        d dVar6 = this.f41341E;
        int iP0 = P0();
        int iR0 = R0();
        int iQ1 = Q0();
        int iO1 = O0();
        e.b bVarY = y();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z12 = bVarY == bVar || M() == bVar;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = this.f41459e1.get(i23);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        int i24 = iR0;
        int i25 = iQ1;
        int iE = 0;
        int iF = 0;
        int i26 = 0;
        int i27 = iP0;
        d dVar7 = dVar4;
        d dVar8 = dVar3;
        int i28 = iO1;
        while (i26 < size) {
            a aVar3 = this.f41459e1.get(i26);
            if (i11 == 0) {
                if (i26 < size - 1) {
                    dVar2 = this.f41459e1.get(i26 + 1).f41466b.f41339C;
                    iO0 = 0;
                } else {
                    dVar2 = this.f41341E;
                    iO0 = O0();
                }
                d dVar9 = aVar3.f41466b.f41341E;
                d dVar10 = dVar8;
                d dVar11 = dVar8;
                int i29 = iE;
                d dVar12 = dVar7;
                int i30 = iF;
                d dVar13 = dVar5;
                d dVar14 = dVar5;
                i15 = i26;
                aVar3.j(i11, dVar10, dVar12, dVar13, dVar2, i27, i24, i25, iO0, i12);
                int iMax = Math.max(i30, aVar3.f());
                iE = i29 + aVar3.e();
                if (i15 > 0) {
                    iE += this.f41453Y0;
                }
                dVar8 = dVar11;
                iF = iMax;
                i24 = 0;
                dVar7 = dVar9;
                dVar = dVar14;
                int i31 = iO0;
                dVar6 = dVar2;
                i28 = i31;
            } else {
                d dVar15 = dVar8;
                int i32 = iE;
                int i33 = iF;
                i15 = i26;
                if (i15 < size - 1) {
                    dVar = this.f41459e1.get(i15 + 1).f41466b.f41338B;
                    iQ0 = 0;
                } else {
                    dVar = this.f41340D;
                    iQ0 = Q0();
                }
                d dVar16 = aVar3.f41466b.f41340D;
                aVar3.j(i11, dVar15, dVar7, dVar, dVar6, i27, i24, iQ0, i28, i12);
                iF = i33 + aVar3.f();
                int iMax2 = Math.max(i32, aVar3.e());
                if (i15 > 0) {
                    iF += this.f41452X0;
                }
                iE = iMax2;
                i27 = 0;
                i25 = iQ0;
                dVar8 = dVar16;
            }
            i26 = i15 + 1;
            dVar5 = dVar;
        }
        iArr[0] = iF;
        iArr[1] = iE;
    }

    private void E1(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f41459e1.size() == 0) {
            aVar = new a(i11, this.f41338B, this.f41339C, this.f41340D, this.f41341E, i12);
            this.f41459e1.add(aVar);
        } else {
            a aVar2 = this.f41459e1.get(0);
            aVar2.c();
            aVar = aVar2;
            aVar.j(i11, this.f41338B, this.f41339C, this.f41340D, this.f41341E, P0(), R0(), Q0(), O0(), i12);
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.b(eVarArr[i13]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    private void z1(boolean z10) {
        e eVar;
        if (this.f41462h1 == null || this.f41461g1 == null || this.f41460f1 == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f41464j1; i10++) {
            this.f41463i1[i10].Z();
        }
        int[] iArr = this.f41462h1;
        int i11 = iArr[0];
        int i12 = iArr[1];
        e eVar2 = null;
        for (int i13 = 0; i13 < i11; i13++) {
            e eVar3 = this.f41461g1[z10 ? (i11 - i13) - 1 : i13];
            if (eVar3 != null && eVar3.O() != 8) {
                if (i13 == 0) {
                    eVar3.j(eVar3.f41338B, this.f41338B, P0());
                    eVar3.j0(this.f41440L0);
                    eVar3.i0(this.f41446R0);
                }
                if (i13 == i11 - 1) {
                    eVar3.j(eVar3.f41340D, this.f41340D, Q0());
                }
                if (i13 > 0) {
                    eVar3.j(eVar3.f41338B, eVar2.f41340D, this.f41452X0);
                    eVar2.j(eVar2.f41340D, eVar3.f41338B, 0);
                }
                eVar2 = eVar3;
            }
        }
        for (int i14 = 0; i14 < i12; i14++) {
            e eVar4 = this.f41460f1[i14];
            if (eVar4 != null && eVar4.O() != 8) {
                if (i14 == 0) {
                    eVar4.j(eVar4.f41339C, this.f41339C, R0());
                    eVar4.y0(this.f41441M0);
                    eVar4.x0(this.f41447S0);
                }
                if (i14 == i12 - 1) {
                    eVar4.j(eVar4.f41341E, this.f41341E, O0());
                }
                if (i14 > 0) {
                    eVar4.j(eVar4.f41339C, eVar2.f41341E, this.f41453Y0);
                    eVar2.j(eVar2.f41341E, eVar4.f41339C, 0);
                }
                eVar2 = eVar4;
            }
        }
        for (int i15 = 0; i15 < i11; i15++) {
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = (i16 * i11) + i15;
                if (this.f41458d1 == 1) {
                    i17 = (i15 * i12) + i16;
                }
                e[] eVarArr = this.f41463i1;
                if (i17 < eVarArr.length && (eVar = eVarArr[i17]) != null && eVar.O() != 8) {
                    e eVar5 = this.f41461g1[i15];
                    e eVar6 = this.f41460f1[i16];
                    if (eVar != eVar5) {
                        eVar.j(eVar.f41338B, eVar5.f41338B, 0);
                        eVar.j(eVar.f41340D, eVar5.f41340D, 0);
                    }
                    if (eVar != eVar6) {
                        eVar.j(eVar.f41339C, eVar6.f41339C, 0);
                        eVar.j(eVar.f41341E, eVar6.f41341E, 0);
                    }
                }
            }
        }
    }

    public void F1(float f10) {
        this.f41448T0 = f10;
    }

    public void G1(int i10) {
        this.f41442N0 = i10;
    }

    public void H1(float f10) {
        this.f41449U0 = f10;
    }

    public void I1(int i10) {
        this.f41443O0 = i10;
    }

    public void J1(int i10) {
        this.f41454Z0 = i10;
    }

    public void K1(float f10) {
        this.f41446R0 = f10;
    }

    public void L1(int i10) {
        this.f41452X0 = i10;
    }

    public void M1(int i10) {
        this.f41440L0 = i10;
    }

    public void N1(float f10) {
        this.f41450V0 = f10;
    }

    public void O1(int i10) {
        this.f41444P0 = i10;
    }

    public void P1(float f10) {
        this.f41451W0 = f10;
    }

    public void Q1(int i10) {
        this.f41445Q0 = i10;
    }

    public void R1(int i10) {
        this.f41457c1 = i10;
    }

    @Override // p220o0.l
    public void S0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        boolean z10;
        if (this.f41491x0 > 0 && !U0()) {
            X0(0, 0);
            W0(false);
            return;
        }
        int iP0 = P0();
        int iQ0 = Q0();
        int iR0 = R0();
        int iO0 = O0();
        int[] iArr = new int[2];
        int i16 = (i11 - iP0) - iQ0;
        int i17 = this.f41458d1;
        if (i17 == 1) {
            i16 = (i13 - iR0) - iO0;
        }
        int i18 = i16;
        if (i17 == 0) {
            if (this.f41440L0 == -1) {
                this.f41440L0 = 0;
            }
            if (this.f41441M0 == -1) {
                this.f41441M0 = 0;
            }
        } else {
            if (this.f41440L0 == -1) {
                this.f41440L0 = 0;
            }
            if (this.f41441M0 == -1) {
                this.f41441M0 = 0;
            }
        }
        e[] eVarArr = this.f41490w0;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            i14 = this.f41491x0;
            if (i19 >= i14) {
                break;
            }
            if (this.f41490w0[i19].O() == 8) {
                i20++;
            }
            i19++;
        }
        if (i20 > 0) {
            eVarArr = new e[i14 - i20];
            int i21 = 0;
            for (int i22 = 0; i22 < this.f41491x0; i22++) {
                e eVar = this.f41490w0[i22];
                if (eVar.O() != 8) {
                    eVarArr[i21] = eVar;
                    i21++;
                }
            }
            i15 = i21;
        } else {
            i15 = i14;
        }
        this.f41463i1 = eVarArr;
        this.f41464j1 = i15;
        int i23 = this.f41456b1;
        if (i23 == 0) {
            z10 = true;
            E1(eVarArr, i15, this.f41458d1, i18, iArr);
        } else if (i23 == 1) {
            z10 = true;
            D1(eVarArr, i15, this.f41458d1, i18, iArr);
        } else if (i23 != 2) {
            z10 = true;
        } else {
            z10 = true;
            C1(eVarArr, i15, this.f41458d1, i18, iArr);
        }
        int iMin = iArr[0] + iP0 + iQ0;
        int iMin2 = iArr[z10 ? 1 : 0] + iR0 + iO0;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        X0(iMin, iMin2);
        E0(iMin);
        h0(iMin2);
        if (this.f41491x0 <= 0) {
            z10 = false;
        }
        W0(z10);
    }

    public void S1(int i10) {
        this.f41458d1 = i10;
    }

    public void T1(int i10) {
        this.f41455a1 = i10;
    }

    public void U1(float f10) {
        this.f41447S0 = f10;
    }

    public void V1(int i10) {
        this.f41453Y0 = i10;
    }

    public void W1(int i10) {
        this.f41441M0 = i10;
    }

    public void X1(int i10) {
        this.f41456b1 = i10;
    }

    @Override // p220o0.e
    public void f(d dVar) {
        super.f(dVar);
        boolean zA1 = G() != null ? ((f) G()).a1() : false;
        int i10 = this.f41456b1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f41459e1.size();
                int i11 = 0;
                while (i11 < size) {
                    this.f41459e1.get(i11).d(zA1, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                z1(zA1);
            }
        } else if (this.f41459e1.size() > 0) {
            this.f41459e1.get(0).d(zA1, 0, true);
        }
        W0(false);
    }
}
