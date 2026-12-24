package p220o0;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import p205n0.d;
import p205n0.i;
import p235p0.c;
import p235p0.f;
import p235p0.j;
import p235p0.l;
import p235p0.m;

/* JADX INFO: compiled from: ConstraintWidget.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static float f41336v0 = 0.5f;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    d f41345I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public d[] f41346J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    protected ArrayList<d> f41347K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean[] f41348L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public b[] f41349M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public e f41350N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f41351O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    int f41352P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f41353Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    protected int f41354R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected int f41355S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    protected int f41356T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    int f41357U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    int f41358V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    protected int f41359W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    protected int f41360X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    int f41361Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    protected int f41362Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    protected int f41364a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    float f41366b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f41367c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    float f41368c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f41369d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Object f41370d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f41372e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f41374f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f41376g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f41378h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    boolean f41380i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    boolean f41382j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    boolean f41384k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    boolean f41386l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    int f41388m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f41390n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    boolean f41392o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    boolean f41394p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float[] f41396q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected e[] f41398r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    protected e[] f41400s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    e f41402t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    e f41404u0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f41409z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f41363a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m[] f41365b = new m[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f41371e = new j(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f41373f = new l(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f41375g = {true, true};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f41377h = {0, 0, 0, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f41379i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41381j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41383k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41385l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41387m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f41389n = new int[2];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f41391o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f41393p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f41395q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f41397r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f41399s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f41401t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f41403u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float f41405v = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int[] f41406w = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f41407x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f41408y = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f41337A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public d f41338B = new d(this, d.b.LEFT);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public d f41339C = new d(this, d.b.TOP);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public d f41340D = new d(this, d.b.RIGHT);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public d f41341E = new d(this, d.b.BOTTOM);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    d f41342F = new d(this, d.b.BASELINE);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    d f41343G = new d(this, d.b.CENTER_X);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    d f41344H = new d(this, d.b.CENTER_Y);

    /* JADX INFO: compiled from: ConstraintWidget.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f41411b;

        static {
            int[] iArr = new int[b.values().length];
            f41411b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41411b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41411b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41411b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f41410a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41410a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41410a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f41410a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f41410a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f41410a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f41410a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f41410a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f41410a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintWidget.java */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.f41345I = dVar;
        this.f41346J = new d[]{this.f41338B, this.f41340D, this.f41339C, this.f41341E, this.f41342F, dVar};
        this.f41347K = new ArrayList<>();
        this.f41348L = new boolean[2];
        b bVar = b.FIXED;
        this.f41349M = new b[]{bVar, bVar};
        this.f41350N = null;
        this.f41351O = 0;
        this.f41352P = 0;
        this.f41353Q = 0.0f;
        this.f41354R = -1;
        this.f41355S = 0;
        this.f41356T = 0;
        this.f41357U = 0;
        this.f41358V = 0;
        this.f41359W = 0;
        this.f41360X = 0;
        this.f41361Y = 0;
        float f10 = f41336v0;
        this.f41366b0 = f10;
        this.f41368c0 = f10;
        this.f41372e0 = 0;
        this.f41374f0 = 0;
        this.f41376g0 = null;
        this.f41378h0 = null;
        this.f41384k0 = false;
        this.f41386l0 = false;
        this.f41388m0 = 0;
        this.f41390n0 = 0;
        this.f41396q0 = new float[]{-1.0f, -1.0f};
        this.f41398r0 = new e[]{null, null};
        this.f41400s0 = new e[]{null, null};
        this.f41402t0 = null;
        this.f41404u0 = null;
        d();
    }

    private boolean U(int i10) {
        d dVar;
        d dVar2;
        int i11 = i10 * 2;
        d[] dVarArr = this.f41346J;
        d dVar3 = dVarArr[i11];
        d dVar4 = dVar3.f41321d;
        return (dVar4 == null || dVar4.f41321d == dVar3 || (dVar2 = (dVar = dVarArr[i11 + 1]).f41321d) == null || dVar2.f41321d != dVar) ? false : true;
    }

    private void d() {
        this.f41347K.add(this.f41338B);
        this.f41347K.add(this.f41339C);
        this.f41347K.add(this.f41340D);
        this.f41347K.add(this.f41341E);
        this.f41347K.add(this.f41343G);
        this.f41347K.add(this.f41344H);
        this.f41347K.add(this.f41345I);
        this.f41347K.add(this.f41342F);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:102:0x01b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:184:0x031c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0330 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:188:0x0331 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0333  */
    /* JADX WARN: Code duplicated, block: B:197:0x0346  */
    /* JADX WARN: Code duplicated, block: B:200:0x0360  */
    /* JADX WARN: Code duplicated, block: B:208:0x0378  */
    /* JADX WARN: Code duplicated, block: B:210:0x0380  */
    /* JADX WARN: Code duplicated, block: B:231:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:233:0x03af  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:243:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:244:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:246:0x03db  */
    /* JADX WARN: Code duplicated, block: B:247:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:256:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:266:0x0415 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:268:0x0423 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:287:0x0457  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:295:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0107  */
    /* JADX WARN: Code duplicated, block: B:77:0x0111  */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0121  */
    /* JADX WARN: Code duplicated, block: B:85:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x012f  */
    /* JADX WARN: Code duplicated, block: B:89:0x013b  */
    /* JADX WARN: Code duplicated, block: B:91:0x013e  */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    private void h(d dVar, boolean z10, boolean z11, boolean z12, boolean z13, i iVar, i iVar2, b bVar, boolean z14, d dVar2, d dVar3, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, int i14, int i15, int i16, int i17, float f11, boolean z19) {
        int i18;
        boolean z20;
        int iMin;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z21;
        d.b bVarH;
        d.b bVar2;
        i iVarQ;
        i iVarQ2;
        int i24;
        char c10;
        char c11;
        d dVar4;
        boolean z22;
        boolean z23;
        boolean z24;
        int i25;
        boolean z25;
        int i26;
        boolean z26;
        boolean z27;
        i iVar3;
        boolean z28;
        int i27;
        int i28;
        i iVar4;
        e eVar;
        i iVar5;
        int i29;
        int i30;
        boolean z29;
        int i31;
        int i32;
        int iC;
        int iMin2;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        boolean z30;
        i iVarQ3 = dVar.q(dVar2);
        i iVarQ4 = dVar.q(dVar3);
        i iVarQ5 = dVar.q(dVar2.g());
        i iVarQ6 = dVar.q(dVar3.g());
        d.w();
        boolean zJ = dVar2.j();
        boolean zJ2 = dVar3.j();
        boolean zJ3 = this.f41345I.j();
        int i39 = zJ2 ? (zJ ? 1 : 0) + 1 : zJ ? 1 : 0;
        if (zJ3) {
            i39++;
        }
        int i40 = z15 ? 3 : i14;
        int i41 = a.f41411b[bVar.ordinal()];
        if (i41 != 1 && i41 != 2 && i41 != 3 && i41 == 4) {
            i18 = i40;
            if (i18 != 4) {
                z20 = true;
            }
            if (this.f41374f0 == 8) {
                iMin = 0;
                z20 = false;
            } else {
                iMin = i11;
            }
            if (!z19) {
                if (zJ && !zJ2 && !zJ3) {
                    dVar.f(iVarQ3, i10);
                } else if (zJ && !zJ2) {
                    i19 = 8;
                    dVar.e(iVarQ3, iVarQ5, dVar2.c(), 8);
                }
                i19 = 8;
            } else {
                i19 = 8;
            }
            if (!z20) {
                if (i39 == 2 && !z15 && (i18 == 1 || i18 == 0)) {
                    int iMax = Math.max(i16, iMin);
                    if (i17 > 0) {
                        iMax = Math.min(i17, iMax);
                    }
                    dVar.e(iVarQ4, iVarQ3, iMax, 8);
                    i23 = i16;
                    i21 = i17;
                    iVarQ5 = iVarQ5;
                    iVarQ4 = iVarQ4;
                    z21 = false;
                    i22 = i39;
                } else {
                    if (i16 == -2) {
                        i20 = iMin;
                    } else {
                        i20 = i16;
                    }
                    if (i17 == -2) {
                        i21 = iMin;
                    } else {
                        i21 = i17;
                    }
                    if (iMin > 0 && i18 != 1) {
                        iMin = 0;
                    }
                    if (i20 > 0) {
                        dVar.h(iVarQ4, iVarQ3, i20, 8);
                        iMin = Math.max(iMin, i20);
                    }
                    if (i21 > 0) {
                        if (z11 || i18 != 1) {
                            dVar.j(iVarQ4, iVarQ3, i21, 8);
                        }
                        iMin = Math.min(iMin, i21);
                    }
                    if (i18 == 1) {
                        if (z11) {
                            dVar.e(iVarQ4, iVarQ3, iMin, 8);
                        } else if (z16) {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, 8);
                        } else {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, 8);
                        }
                        i23 = i20;
                    } else if (i18 == 2) {
                        bVarH = dVar2.h();
                        bVar2 = d.b.TOP;
                        if (bVarH != bVar2 || dVar2.h() == d.b.BOTTOM) {
                            iVarQ = dVar.q(this.f41350N.m(bVar2));
                            iVarQ2 = dVar.q(this.f41350N.m(d.b.BOTTOM));
                        } else {
                            iVarQ = dVar.q(this.f41350N.m(d.b.LEFT));
                            iVarQ2 = dVar.q(this.f41350N.m(d.b.RIGHT));
                        }
                        i iVar6 = iVarQ;
                        i iVar7 = iVarQ2;
                        p205n0.b bVarR = dVar.r();
                        int i42 = i20;
                        iVarQ6 = iVarQ6;
                        iVarQ5 = iVarQ5;
                        i22 = i39 == true ? 1 : 0;
                        iVarQ4 = iVarQ4;
                        dVar.d(bVarR.k(iVarQ4, iVarQ3, iVar7, iVar6, f11));
                        z13 = z13;
                        i23 = i42;
                        z21 = false;
                    } else {
                        iVarQ5 = iVarQ5;
                        iVarQ4 = iVarQ4;
                        int i43 = i20;
                        iVarQ6 = iVarQ6;
                        i22 = i39;
                        i23 = i43;
                        z21 = z20;
                        z13 = true;
                    }
                }
                if (z19 || z16) {
                    i24 = 8;
                    c10 = 2;
                    c11 = 1;
                    if (i22 >= c10 && z11 && z13) {
                        dVar.h(iVarQ3, iVar, 0, i24);
                        char c12 = (z10 || this.f41342F.f41321d == null) ? c11 : (char) 0;
                        if (z10 || (dVar4 = this.f41342F.f41321d) == null) {
                            c11 = c12;
                        } else {
                            e eVar2 = dVar4.f41319b;
                            if (eVar2.f41353Q != 0.0f) {
                                b[] bVarArr = eVar2.f41349M;
                                b bVar3 = bVarArr[0];
                                b bVar4 = b.MATCH_CONSTRAINT;
                                if (bVar3 != bVar4 || bVarArr[c11] != bVar4) {
                                    c11 = 0;
                                }
                            } else {
                                c11 = 0;
                            }
                        }
                        if (c11 != 0) {
                            dVar.h(iVar2, iVarQ4, 0, i24);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((zJ || zJ2 || zJ3) && (!zJ || zJ2)) {
                    if (!zJ && zJ2) {
                        dVar.e(iVarQ4, iVarQ6, -dVar3.c(), 8);
                        if (z11) {
                            dVar.h(iVarQ3, iVar, 0, 5);
                        }
                    } else if (zJ && zJ2) {
                        e eVar3 = dVar2.f41321d.f41319b;
                        e eVar4 = dVar3.f41321d.f41319b;
                        e eVarG = G();
                        int i44 = 6;
                        if (z21) {
                            if (i18 == 0) {
                                if (i21 == 0 && i23 == 0) {
                                    z30 = false;
                                    i37 = 8;
                                    i38 = 8;
                                    z25 = true;
                                } else {
                                    z25 = false;
                                    i37 = 5;
                                    i38 = 5;
                                    z30 = true;
                                }
                                if ((eVar3 instanceof p220o0.a) || (eVar4 instanceof p220o0.a)) {
                                    i26 = i37;
                                    z24 = z30;
                                    z23 = false;
                                    z22 = true;
                                    i25 = 4;
                                } else {
                                    i26 = i37;
                                    i44 = 6;
                                    z24 = z30;
                                    z23 = false;
                                    z22 = true;
                                    i25 = i38;
                                }
                            } else if (i18 == 1) {
                                i26 = 8;
                                i44 = 6;
                                z23 = true;
                                z22 = true;
                                i25 = 4;
                                z25 = false;
                                z24 = true;
                            } else if (i18 != 3) {
                                z22 = true;
                                z23 = false;
                                i25 = 4;
                                z25 = false;
                                z24 = false;
                            } else if (this.f41403u == -1) {
                                if (z17) {
                                    i44 = z11 ? 5 : 4;
                                } else {
                                    i44 = 8;
                                }
                                z23 = true;
                                z22 = true;
                                i25 = 5;
                                z25 = true;
                                z24 = true;
                                i26 = 8;
                            } else if (z15) {
                                if (i15 != 2) {
                                    z22 = true;
                                    if (i15 != 1) {
                                        i35 = 8;
                                        i36 = 5;
                                    }
                                    i26 = i35;
                                    i25 = i36;
                                    z23 = z22;
                                    z25 = z23;
                                    z24 = z25;
                                    i44 = 6;
                                } else {
                                    z22 = true;
                                }
                                i35 = 5;
                                i36 = 4;
                                i26 = i35;
                                i25 = i36;
                                z23 = z22;
                                z25 = z23;
                                z24 = z25;
                                i44 = 6;
                            } else {
                                z22 = true;
                                if (i21 > 0) {
                                    z23 = true;
                                    z25 = true;
                                    z24 = true;
                                    i25 = 5;
                                } else if (i21 != 0 || i23 != 0) {
                                    z23 = true;
                                    z25 = true;
                                    z24 = true;
                                    i25 = 4;
                                } else if (z17) {
                                    i26 = (eVar3 == eVarG || eVar4 == eVarG) ? 5 : 4;
                                    z23 = true;
                                    z25 = true;
                                    z24 = true;
                                    i25 = 4;
                                } else {
                                    z23 = true;
                                    z25 = true;
                                    z24 = true;
                                    i25 = 8;
                                }
                            }
                            if (z23 || iVarQ5 != iVarQ6 || eVar3 == eVarG) {
                                z26 = z23;
                                z27 = z22;
                            } else {
                                z26 = false;
                                z27 = false;
                            }
                            if (z24) {
                                if (this.f41374f0 == 8) {
                                    i34 = 4;
                                } else {
                                    i34 = i44;
                                }
                                iVar3 = iVarQ4;
                                i28 = 4;
                                z28 = true;
                                i27 = 8;
                                dVar.c(iVarQ3, iVarQ5, dVar2.c(), f10, iVarQ6, iVar3, dVar3.c(), i34);
                            } else {
                                iVar3 = iVarQ4;
                                z28 = z22;
                                i27 = 8;
                                i28 = 4;
                            }
                            if (this.f41374f0 == i27) {
                                return;
                            }
                            if (z26) {
                                if (z11 || iVarQ5 == iVarQ6 || z21) {
                                    eVar = eVar3;
                                } else {
                                    eVar = eVar3;
                                    if ((eVar instanceof p220o0.a) || (eVar4 instanceof p220o0.a)) {
                                        i33 = 6;
                                    }
                                    iVar5 = iVarQ3;
                                    dVar.h(iVar5, iVarQ5, dVar2.c(), i33);
                                    iVar4 = iVar3;
                                    dVar.j(iVar4, iVarQ6, -dVar3.c(), i33);
                                    i26 = i33;
                                }
                                i33 = i26;
                                iVar5 = iVarQ3;
                                dVar.h(iVar5, iVarQ5, dVar2.c(), i33);
                                iVar4 = iVar3;
                                dVar.j(iVar4, iVarQ6, -dVar3.c(), i33);
                                i26 = i33;
                            } else {
                                iVar4 = iVar3;
                                eVar = eVar3;
                                iVar5 = iVarQ3;
                            }
                            if (z11 || !z18 || (eVar instanceof p220o0.a) || (eVar4 instanceof p220o0.a)) {
                                i29 = i25;
                                i30 = i26;
                                z29 = z27;
                            } else {
                                i29 = 6;
                                i30 = 6;
                                z29 = z28;
                            }
                            if (z29) {
                                if (z25 || (z17 && !z12)) {
                                    iMin2 = i29;
                                } else {
                                    if (eVar != eVarG && eVar4 != eVarG) {
                                        i44 = i29;
                                    }
                                    if ((eVar instanceof h) || (eVar4 instanceof h)) {
                                        i44 = 5;
                                    }
                                    if ((eVar instanceof p220o0.a) || (eVar4 instanceof p220o0.a)) {
                                        i44 = 5;
                                    }
                                    iMin2 = Math.max(z17 ? 5 : i44, i29);
                                }
                                if (z11) {
                                    iMin2 = Math.min(i30, iMin2);
                                    if (z15 && !z17 && (eVar == eVarG || eVar4 == eVarG)) {
                                        iMin2 = i28;
                                    }
                                }
                                dVar.e(iVar5, iVarQ5, dVar2.c(), iMin2);
                                dVar.e(iVar4, iVarQ6, -dVar3.c(), iMin2);
                            }
                            if (z11) {
                                i31 = i27;
                                if (iVar == iVarQ5) {
                                    iC = dVar2.c();
                                } else {
                                    iC = 0;
                                }
                                if (iVarQ5 != iVar) {
                                    dVar.h(iVar5, iVar, iC, 5);
                                }
                            } else {
                                i31 = i27;
                            }
                            if (z11 && z21 && i12 == 0 && i23 == 0) {
                                if (z21 || i32 != 3) {
                                    i32 = i18;
                                    dVar.h(iVar4, iVar5, 0, 5);
                                } else {
                                    dVar.h(iVar4, iVar5, 0, i31);
                                }
                            }
                        } else {
                            z22 = true;
                            z23 = true;
                            z24 = true;
                            i25 = 4;
                            z25 = false;
                        }
                        i26 = 5;
                        if (z23) {
                            z26 = z23;
                            z27 = z22;
                        } else {
                            z26 = z23;
                            z27 = z22;
                        }
                        if (z24) {
                            if (this.f41374f0 == 8) {
                                i34 = 4;
                            } else {
                                i34 = i44;
                            }
                            iVar3 = iVarQ4;
                            i28 = 4;
                            z28 = true;
                            i27 = 8;
                            dVar.c(iVarQ3, iVarQ5, dVar2.c(), f10, iVarQ6, iVar3, dVar3.c(), i34);
                        } else {
                            iVar3 = iVarQ4;
                            z28 = z22;
                            i27 = 8;
                            i28 = 4;
                        }
                        if (this.f41374f0 == i27) {
                            return;
                        }
                        if (z26) {
                            if (z11) {
                                eVar = eVar3;
                                i33 = i26;
                            } else {
                                eVar = eVar3;
                                i33 = i26;
                            }
                            iVar5 = iVarQ3;
                            dVar.h(iVar5, iVarQ5, dVar2.c(), i33);
                            iVar4 = iVar3;
                            dVar.j(iVar4, iVarQ6, -dVar3.c(), i33);
                            i26 = i33;
                        } else {
                            iVar4 = iVar3;
                            eVar = eVar3;
                            iVar5 = iVarQ3;
                        }
                        if (z11) {
                            i29 = i25;
                            i30 = i26;
                            z29 = z27;
                        } else {
                            i29 = i25;
                            i30 = i26;
                            z29 = z27;
                        }
                        if (z29) {
                            if (z25) {
                                iMin2 = i29;
                            } else {
                                iMin2 = i29;
                            }
                            if (z11) {
                                iMin2 = Math.min(i30, iMin2);
                                if (z15) {
                                    iMin2 = i28;
                                }
                            }
                            dVar.e(iVar5, iVarQ5, dVar2.c(), iMin2);
                            dVar.e(iVar4, iVarQ6, -dVar3.c(), iMin2);
                        }
                        if (z11) {
                            i31 = i27;
                            if (iVar == iVarQ5) {
                                iC = dVar2.c();
                            } else {
                                iC = 0;
                            }
                            if (iVarQ5 != iVar) {
                                dVar.h(iVar5, iVar, iC, 5);
                            }
                        } else {
                            i31 = i27;
                        }
                        if (z11) {
                            if (z21) {
                                i32 = i18;
                                dVar.h(iVar4, iVar5, 0, 5);
                            } else {
                                i32 = i18;
                                dVar.h(iVar4, iVar5, 0, 5);
                            }
                        }
                    }
                    iVar4 = iVarQ4;
                } else {
                    iVar4 = iVarQ4;
                }
                if (!z11) {
                    i32 = i18;
                    return;
                }
                if (z13) {
                    int iC2 = dVar3.f41321d != null ? dVar3.c() : 0;
                    if (iVarQ6 != iVar2) {
                        dVar.h(iVar2, iVar4, iC2, 5);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z14) {
                dVar.e(iVarQ4, iVarQ3, 0, 3);
                if (i12 > 0) {
                    dVar.h(iVarQ4, iVarQ3, i12, 8);
                }
                if (i13 < Integer.MAX_VALUE) {
                    dVar.j(iVarQ4, iVarQ3, i13, 8);
                }
            } else {
                dVar.e(iVarQ4, iVarQ3, iMin, i19);
            }
            i23 = i16;
            i21 = i17;
            z21 = z20;
            i22 = i39;
            if (z19) {
                i24 = 8;
                c10 = 2;
                c11 = 1;
            } else {
                i24 = 8;
                c10 = 2;
                c11 = 1;
            }
            if (i22 >= c10) {
            }
        }
        i18 = i40;
        z20 = false;
        if (this.f41374f0 == 8) {
            iMin = 0;
            z20 = false;
        } else {
            iMin = i11;
        }
        if (!z19) {
            i19 = 8;
        } else if (zJ) {
            if (zJ) {
                i19 = 8;
            } else {
                i19 = 8;
            }
        } else if (zJ) {
            i19 = 8;
        } else {
            i19 = 8;
        }
        if (!z20) {
            if (i39 == 2) {
            }
            if (i16 == -2) {
                i20 = iMin;
            } else {
                i20 = i16;
            }
            if (i17 == -2) {
                i21 = iMin;
            } else {
                i21 = i17;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i20 > 0) {
                dVar.h(iVarQ4, iVarQ3, i20, 8);
                iMin = Math.max(iMin, i20);
            }
            if (i21 > 0) {
                if (z11) {
                    dVar.j(iVarQ4, iVarQ3, i21, 8);
                } else {
                    dVar.j(iVarQ4, iVarQ3, i21, 8);
                }
                iMin = Math.min(iMin, i21);
            }
            if (i18 == 1) {
                if (z11) {
                    dVar.e(iVarQ4, iVarQ3, iMin, 8);
                } else if (z16) {
                    dVar.e(iVarQ4, iVarQ3, iMin, 5);
                    dVar.j(iVarQ4, iVarQ3, iMin, 8);
                } else {
                    dVar.e(iVarQ4, iVarQ3, iMin, 5);
                    dVar.j(iVarQ4, iVarQ3, iMin, 8);
                }
                i23 = i20;
            } else if (i18 == 2) {
                bVarH = dVar2.h();
                bVar2 = d.b.TOP;
                if (bVarH != bVar2) {
                    iVarQ = dVar.q(this.f41350N.m(bVar2));
                    iVarQ2 = dVar.q(this.f41350N.m(d.b.BOTTOM));
                } else {
                    iVarQ = dVar.q(this.f41350N.m(bVar2));
                    iVarQ2 = dVar.q(this.f41350N.m(d.b.BOTTOM));
                }
                i iVar8 = iVarQ;
                i iVar9 = iVarQ2;
                p205n0.b bVarR2 = dVar.r();
                int i45 = i20;
                iVarQ6 = iVarQ6;
                iVarQ5 = iVarQ5;
                i22 = i39 == true ? 1 : 0;
                iVarQ4 = iVarQ4;
                dVar.d(bVarR2.k(iVarQ4, iVarQ3, iVar9, iVar8, f11));
                z13 = z13;
                i23 = i45;
                z21 = false;
            } else {
                iVarQ5 = iVarQ5;
                iVarQ4 = iVarQ4;
                int i46 = i20;
                iVarQ6 = iVarQ6;
                i22 = i39;
                i23 = i46;
                z21 = z20;
                z13 = true;
            }
            if (z19) {
                i24 = 8;
                c10 = 2;
                c11 = 1;
            } else {
                i24 = 8;
                c10 = 2;
                c11 = 1;
            }
            if (i22 >= c10) {
            }
        }
        if (z14) {
            dVar.e(iVarQ4, iVarQ3, 0, 3);
            if (i12 > 0) {
                dVar.h(iVarQ4, iVarQ3, i12, 8);
            }
            if (i13 < Integer.MAX_VALUE) {
                dVar.j(iVarQ4, iVarQ3, i13, 8);
            }
        } else {
            dVar.e(iVarQ4, iVarQ3, iMin, i19);
        }
        i23 = i16;
        i21 = i17;
        z21 = z20;
        i22 = i39;
        if (z19) {
            i24 = 8;
            c10 = 2;
            c11 = 1;
        } else {
            i24 = 8;
            c10 = 2;
            c11 = 1;
        }
        if (i22 >= c10) {
        }
    }

    public int A(int i10) {
        if (i10 == 0) {
            return P();
        }
        if (i10 == 1) {
            return v();
        }
        return 0;
    }

    public void A0(b bVar) {
        this.f41349M[1] = bVar;
    }

    public int B() {
        return this.f41406w[1];
    }

    public void B0(int i10, int i11, int i12, float f10) {
        this.f41387m = i10;
        this.f41397r = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f41399s = i12;
        this.f41401t = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f41387m = 2;
    }

    public int C() {
        return this.f41406w[0];
    }

    public void C0(float f10) {
        this.f41396q0[1] = f10;
    }

    public int D() {
        return this.f41364a0;
    }

    public void D0(int i10) {
        this.f41374f0 = i10;
    }

    public int E() {
        return this.f41362Z;
    }

    public void E0(int i10) {
        this.f41351O = i10;
        int i11 = this.f41362Z;
        if (i10 < i11) {
            this.f41351O = i11;
        }
    }

    public e F(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.f41341E).f41321d) != null && dVar2.f41321d == dVar) {
                return dVar2.f41319b;
            }
            return null;
        }
        d dVar3 = this.f41340D;
        d dVar4 = dVar3.f41321d;
        if (dVar4 == null || dVar4.f41321d != dVar3) {
            return null;
        }
        return dVar4.f41319b;
    }

    public void F0(int i10) {
        this.f41355S = i10;
    }

    public e G() {
        return this.f41350N;
    }

    public void G0(int i10) {
        this.f41356T = i10;
    }

    public e H(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.f41339C).f41321d) != null && dVar2.f41321d == dVar) {
                return dVar2.f41319b;
            }
            return null;
        }
        d dVar3 = this.f41338B;
        d dVar4 = dVar3.f41321d;
        if (dVar4 == null || dVar4.f41321d != dVar3) {
            return null;
        }
        return dVar4.f41319b;
    }

    public void H0(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.f41403u == -1) {
            if (z12 && !z13) {
                this.f41403u = 0;
            } else if (!z12 && z13) {
                this.f41403u = 1;
                if (this.f41354R == -1) {
                    this.f41405v = 1.0f / this.f41405v;
                }
            }
        }
        if (this.f41403u == 0 && (!this.f41339C.j() || !this.f41341E.j())) {
            this.f41403u = 1;
        } else if (this.f41403u == 1 && (!this.f41338B.j() || !this.f41340D.j())) {
            this.f41403u = 0;
        }
        if (this.f41403u == -1 && (!this.f41339C.j() || !this.f41341E.j() || !this.f41338B.j() || !this.f41340D.j())) {
            if (this.f41339C.j() && this.f41341E.j()) {
                this.f41403u = 0;
            } else if (this.f41338B.j() && this.f41340D.j()) {
                this.f41405v = 1.0f / this.f41405v;
                this.f41403u = 1;
            }
        }
        if (this.f41403u == -1) {
            int i10 = this.f41391o;
            if (i10 > 0 && this.f41397r == 0) {
                this.f41403u = 0;
            } else {
                if (i10 != 0 || this.f41397r <= 0) {
                    return;
                }
                this.f41405v = 1.0f / this.f41405v;
                this.f41403u = 1;
            }
        }
    }

    public int I() {
        return Q() + this.f41351O;
    }

    public void I0(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean zK = z10 & this.f41371e.k();
        boolean zK2 = z11 & this.f41373f.k();
        j jVar = this.f41371e;
        int i12 = jVar.f42238h.f42202g;
        l lVar = this.f41373f;
        int i13 = lVar.f42238h.f42202g;
        int i14 = jVar.f42239i.f42202g;
        int i15 = lVar.f42239i.f42202g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (zK) {
            this.f41355S = i12;
        }
        if (zK2) {
            this.f41356T = i13;
        }
        if (this.f41374f0 == 8) {
            this.f41351O = 0;
            this.f41352P = 0;
            return;
        }
        if (zK) {
            if (this.f41349M[0] == b.FIXED && i17 < (i11 = this.f41351O)) {
                i17 = i11;
            }
            this.f41351O = i17;
            int i19 = this.f41362Z;
            if (i17 < i19) {
                this.f41351O = i19;
            }
        }
        if (zK2) {
            if (this.f41349M[1] == b.FIXED && i18 < (i10 = this.f41352P)) {
                i18 = i10;
            }
            this.f41352P = i18;
            int i20 = this.f41364a0;
            if (i18 < i20) {
                this.f41352P = i20;
            }
        }
    }

    public m J(int i10) {
        if (i10 == 0) {
            return this.f41371e;
        }
        if (i10 == 1) {
            return this.f41373f;
        }
        return null;
    }

    public void J0(d dVar) {
        int iX = dVar.x(this.f41338B);
        int iX2 = dVar.x(this.f41339C);
        int iX3 = dVar.x(this.f41340D);
        int iX4 = dVar.x(this.f41341E);
        j jVar = this.f41371e;
        f fVar = jVar.f42238h;
        if (fVar.f42205j) {
            f fVar2 = jVar.f42239i;
            if (fVar2.f42205j) {
                iX = fVar.f42202g;
                iX3 = fVar2.f42202g;
            }
        }
        l lVar = this.f41373f;
        f fVar3 = lVar.f42238h;
        if (fVar3.f42205j) {
            f fVar4 = lVar.f42239i;
            if (fVar4.f42205j) {
                iX2 = fVar3.f42202g;
                iX4 = fVar4.f42202g;
            }
        }
        int i10 = iX4 - iX2;
        if (iX3 - iX < 0 || i10 < 0 || iX == Integer.MIN_VALUE || iX == Integer.MAX_VALUE || iX2 == Integer.MIN_VALUE || iX2 == Integer.MAX_VALUE || iX3 == Integer.MIN_VALUE || iX3 == Integer.MAX_VALUE || iX4 == Integer.MIN_VALUE || iX4 == Integer.MAX_VALUE) {
            iX = 0;
            iX4 = 0;
            iX2 = 0;
            iX3 = 0;
        }
        f0(iX, iX2, iX3, iX4);
    }

    public float K() {
        return this.f41368c0;
    }

    public int L() {
        return this.f41390n0;
    }

    public b M() {
        return this.f41349M[1];
    }

    public int N() {
        int i10 = this.f41338B != null ? this.f41339C.f41322e : 0;
        return this.f41340D != null ? i10 + this.f41341E.f41322e : i10;
    }

    public int O() {
        return this.f41374f0;
    }

    public int P() {
        if (this.f41374f0 == 8) {
            return 0;
        }
        return this.f41351O;
    }

    public int Q() {
        e eVar = this.f41350N;
        return (eVar == null || !(eVar instanceof f)) ? this.f41355S : ((f) eVar).f41419C0 + this.f41355S;
    }

    public int R() {
        e eVar = this.f41350N;
        return (eVar == null || !(eVar instanceof f)) ? this.f41356T : ((f) eVar).f41420D0 + this.f41356T;
    }

    public boolean S() {
        return this.f41408y;
    }

    public void T(d.b bVar, e eVar, d.b bVar2, int i10, int i11) {
        m(bVar).b(eVar.m(bVar2), i10, i11, true);
    }

    public boolean V() {
        d dVar = this.f41338B;
        d dVar2 = dVar.f41321d;
        if (dVar2 != null && dVar2.f41321d == dVar) {
            return true;
        }
        d dVar3 = this.f41340D;
        d dVar4 = dVar3.f41321d;
        return dVar4 != null && dVar4.f41321d == dVar3;
    }

    public boolean W() {
        return this.f41409z;
    }

    public boolean X() {
        d dVar = this.f41339C;
        d dVar2 = dVar.f41321d;
        if (dVar2 != null && dVar2.f41321d == dVar) {
            return true;
        }
        d dVar3 = this.f41341E;
        d dVar4 = dVar3.f41321d;
        return dVar4 != null && dVar4.f41321d == dVar3;
    }

    public void Y() {
        this.f41338B.l();
        this.f41339C.l();
        this.f41340D.l();
        this.f41341E.l();
        this.f41342F.l();
        this.f41343G.l();
        this.f41344H.l();
        this.f41345I.l();
        this.f41350N = null;
        this.f41407x = 0.0f;
        this.f41351O = 0;
        this.f41352P = 0;
        this.f41353Q = 0.0f;
        this.f41354R = -1;
        this.f41355S = 0;
        this.f41356T = 0;
        this.f41359W = 0;
        this.f41360X = 0;
        this.f41361Y = 0;
        this.f41362Z = 0;
        this.f41364a0 = 0;
        float f10 = f41336v0;
        this.f41366b0 = f10;
        this.f41368c0 = f10;
        b[] bVarArr = this.f41349M;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f41370d0 = null;
        this.f41372e0 = 0;
        this.f41374f0 = 0;
        this.f41378h0 = null;
        this.f41380i0 = false;
        this.f41382j0 = false;
        this.f41388m0 = 0;
        this.f41390n0 = 0;
        this.f41392o0 = false;
        this.f41394p0 = false;
        float[] fArr = this.f41396q0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f41381j = -1;
        this.f41383k = -1;
        int[] iArr = this.f41406w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f41385l = 0;
        this.f41387m = 0;
        this.f41395q = 1.0f;
        this.f41401t = 1.0f;
        this.f41393p = Integer.MAX_VALUE;
        this.f41399s = Integer.MAX_VALUE;
        this.f41391o = 0;
        this.f41397r = 0;
        this.f41379i = false;
        this.f41403u = -1;
        this.f41405v = 1.0f;
        this.f41384k0 = false;
        this.f41386l0 = false;
        boolean[] zArr = this.f41375g;
        zArr[0] = true;
        zArr[1] = true;
        this.f41337A = false;
        boolean[] zArr2 = this.f41348L;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public void Z() {
        e eVarG = G();
        if (eVarG != null && (eVarG instanceof f) && ((f) G()).W0()) {
            return;
        }
        int size = this.f41347K.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f41347K.get(i10).l();
        }
    }

    public void a0(p205n0.c cVar) {
        this.f41338B.m(cVar);
        this.f41339C.m(cVar);
        this.f41340D.m(cVar);
        this.f41341E.m(cVar);
        this.f41342F.m(cVar);
        this.f41345I.m(cVar);
        this.f41343G.m(cVar);
        this.f41344H.m(cVar);
    }

    public void b0(int i10) {
        this.f41361Y = i10;
        this.f41408y = i10 > 0;
    }

    public void c0(Object obj) {
        this.f41370d0 = obj;
    }

    public void d0(String str) {
        this.f41376g0 = str;
    }

    boolean e() {
        return (this instanceof l) || (this instanceof h);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void e0(String str) {
        float fAbs;
        int i10 = 0;
        if (str == null || str.length() == 0) {
            this.f41353Q = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i11 = 0;
        int i12 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i11 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i12 = i11;
            i11 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i11);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i10;
                }
            } else {
                String strSubstring3 = str.substring(i11, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i10;
                } else {
                    float f10 = Float.parseFloat(strSubstring3);
                    float f11 = Float.parseFloat(strSubstring4);
                    if (f10 <= 0.0f || f11 <= 0.0f) {
                        fAbs = i10;
                    } else {
                        fAbs = i12 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i10 = (fAbs > i10 ? 1 : (fAbs == i10 ? 0 : -1));
        if (i10 > 0) {
            this.f41353Q = fAbs;
            this.f41354R = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0210  */
    /* JADX WARN: Code duplicated, block: B:138:0x021a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0226  */
    /* JADX WARN: Code duplicated, block: B:145:0x022d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0231  */
    /* JADX WARN: Code duplicated, block: B:148:0x0234  */
    /* JADX WARN: Code duplicated, block: B:151:0x024d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0255  */
    /* JADX WARN: Code duplicated, block: B:167:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:168:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:172:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:175:0x0330  */
    /* JADX WARN: Code duplicated, block: B:178:0x034b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0396  */
    /* JADX WARN: Code duplicated, block: B:193:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:194:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:198:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:201:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:203:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:205:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:210:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:213:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:214:0x03db  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:222:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:224:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:226:0x0407  */
    /* JADX WARN: Code duplicated, block: B:228:0x0414  */
    /* JADX WARN: Code duplicated, block: B:230:0x0418  */
    /* JADX WARN: Code duplicated, block: B:233:0x0468  */
    /* JADX WARN: Code duplicated, block: B:236:0x0470  */
    /* JADX WARN: Code duplicated, block: B:238:0x0477  */
    /* JADX WARN: Code duplicated, block: B:239:0x0487  */
    /* JADX WARN: Code duplicated, block: B:242:0x049e  */
    /* JADX WARN: Code duplicated, block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void f(d dVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int i11;
        boolean z14;
        boolean z15;
        b bVar;
        b bVar2;
        boolean z16;
        int i12;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        i iVar;
        i iVar2;
        boolean z21;
        e eVar;
        f fVar;
        d dVar2;
        i iVar3;
        i iVar4;
        i iVar5;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        e eVar2;
        i iVarQ;
        d dVar3;
        boolean z22;
        int i20;
        f fVar2;
        e eVar3;
        i iVarQ2;
        e eVar4;
        i iVarQ3;
        int i21;
        boolean zV;
        boolean zX;
        e eVar5 = this;
        i iVarQ4 = dVar.q(eVar5.f41338B);
        i iVarQ5 = dVar.q(eVar5.f41340D);
        i iVarQ6 = dVar.q(eVar5.f41339C);
        i iVarQ7 = dVar.q(eVar5.f41341E);
        i iVarQ8 = dVar.q(eVar5.f41342F);
        boolean z23 = d.f40437r;
        j jVar = eVar5.f41371e;
        f fVar3 = jVar.f42238h;
        if (fVar3.f42205j && jVar.f42239i.f42205j) {
            l lVar = eVar5.f41373f;
            if (lVar.f42238h.f42205j && lVar.f42239i.f42205j) {
                dVar.f(iVarQ4, fVar3.f42202g);
                dVar.f(iVarQ5, eVar5.f41371e.f42239i.f42202g);
                dVar.f(iVarQ6, eVar5.f41373f.f42238h.f42202g);
                dVar.f(iVarQ7, eVar5.f41373f.f42239i.f42202g);
                dVar.f(iVarQ8, eVar5.f41373f.f42228k.f42202g);
                e eVar6 = eVar5.f41350N;
                if (eVar6 != null) {
                    boolean z24 = eVar6 != null && eVar6.f41349M[0] == b.WRAP_CONTENT;
                    boolean z25 = eVar6 != null && eVar6.f41349M[1] == b.WRAP_CONTENT;
                    if (z24 && eVar5.f41375g[0] && !V()) {
                        dVar.h(dVar.q(eVar5.f41350N.f41340D), iVarQ5, 0, 8);
                    }
                    if (z25 && eVar5.f41375g[1] && !X()) {
                        dVar.h(dVar.q(eVar5.f41350N.f41341E), iVarQ7, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e eVar7 = eVar5.f41350N;
        if (eVar7 != null) {
            z11 = eVar7 != null && eVar7.f41349M[0] == b.WRAP_CONTENT;
            z10 = eVar7 != null && eVar7.f41349M[1] == b.WRAP_CONTENT;
            if (eVar5.U(0)) {
                ((f) eVar5.f41350N).N0(eVar5, 0);
                zV = true;
            } else {
                zV = V();
            }
            if (eVar5.U(1)) {
                ((f) eVar5.f41350N).N0(eVar5, 1);
                zX = true;
            } else {
                zX = X();
            }
            if (!zV && z11 && eVar5.f41374f0 != 8 && eVar5.f41338B.f41321d == null && eVar5.f41340D.f41321d == null) {
                dVar.h(dVar.q(eVar5.f41350N.f41340D), iVarQ5, 0, 1);
            }
            if (!zX && z10 && eVar5.f41374f0 != 8 && eVar5.f41339C.f41321d == null && eVar5.f41341E.f41321d == null && eVar5.f41342F == null) {
                dVar.h(dVar.q(eVar5.f41350N.f41341E), iVarQ7, 0, 1);
            }
            z13 = zV;
            z12 = zX;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
        }
        int i22 = eVar5.f41351O;
        int i23 = eVar5.f41362Z;
        if (i22 >= i23) {
            i23 = i22;
        }
        int i24 = eVar5.f41352P;
        int i25 = eVar5.f41364a0;
        if (i24 >= i25) {
            i25 = i24;
        }
        b[] bVarArr = eVar5.f41349M;
        b bVar3 = bVarArr[0];
        b bVar4 = b.MATCH_CONSTRAINT;
        i iVar6 = iVarQ8;
        boolean z26 = bVar3 != bVar4;
        b bVar5 = bVarArr[1];
        i iVar7 = iVarQ7;
        i iVar8 = iVarQ6;
        boolean z27 = bVar5 != bVar4;
        int i26 = eVar5.f41354R;
        eVar5.f41403u = i26;
        int i27 = i23;
        float f10 = eVar5.f41353Q;
        eVar5.f41405v = f10;
        int i28 = i25;
        int i29 = eVar5.f41385l;
        int i30 = eVar5.f41387m;
        if (f10 > 0.0f && eVar5.f41374f0 != 8) {
            if (bVar3 == bVar4 && i29 == 0) {
                i29 = 3;
            }
            if (bVar5 == bVar4 && i30 == 0) {
                i30 = 3;
            }
            if (bVar3 == bVar4 && bVar5 == bVar4 && i29 == 3 && i30 == 3) {
                eVar5.H0(z11, z10, z26, z27);
            } else {
                if (bVar3 != bVar4 || i29 != 3) {
                    if (bVar5 == bVar4 && i30 == 3) {
                        eVar5.f41403u = 1;
                        if (i26 == -1) {
                            eVar5.f41405v = 1.0f / f10;
                        }
                        int i31 = (int) (eVar5.f41405v * i22);
                        if (bVar3 != bVar4) {
                            i30 = 4;
                            i11 = i31;
                            i29 = i29;
                            i10 = i27;
                            z14 = false;
                            int[] iArr = eVar5.f41389n;
                            iArr[0] = i29;
                            iArr[1] = i30;
                            eVar5.f41379i = z14;
                            z15 = !z14 && ((i21 = eVar5.f41403u) == 0 || i21 == -1);
                            bVar = eVar5.f41349M[0];
                            bVar2 = b.WRAP_CONTENT;
                            if (bVar == bVar2 || !(eVar5 instanceof f)) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            if (z16) {
                                i12 = 0;
                            } else {
                                i12 = i10;
                            }
                            z17 = !eVar5.f41345I.j();
                            boolean[] zArr = eVar5.f41348L;
                            z18 = zArr[0];
                            z19 = zArr[1];
                            if (eVar5.f41381j != 2) {
                                j jVar2 = eVar5.f41371e;
                                fVar2 = jVar2.f42238h;
                                if (fVar2.f42205j || !jVar2.f42239i.f42205j) {
                                    eVar3 = eVar5.f41350N;
                                    if (eVar3 != null) {
                                        iVarQ2 = dVar.q(eVar3.f41340D);
                                    } else {
                                        iVarQ2 = null;
                                    }
                                    eVar4 = eVar5.f41350N;
                                    if (eVar4 != null) {
                                        iVarQ3 = dVar.q(eVar4.f41338B);
                                    } else {
                                        iVarQ3 = null;
                                    }
                                    z21 = z11;
                                    iVar = iVarQ5;
                                    iVar2 = iVarQ4;
                                    z20 = z10;
                                    h(dVar, true, z21, z20, eVar5.f41375g[0], iVarQ3, iVarQ2, eVar5.f41349M[0], z16, eVar5.f41338B, eVar5.f41340D, eVar5.f41355S, i12, eVar5.f41362Z, eVar5.f41406w[0], eVar5.f41366b0, z15, z13, z12, z18, i29, i30, eVar5.f41391o, eVar5.f41393p, eVar5.f41395q, z17);
                                } else {
                                    dVar.f(iVarQ4, fVar2.f42202g);
                                    dVar.f(iVarQ5, eVar5.f41371e.f42239i.f42202g);
                                    if (eVar5.f41350N != null && z11 && eVar5.f41375g[0] && !V()) {
                                        dVar.h(dVar.q(eVar5.f41350N.f41340D), iVarQ5, 0, 8);
                                    }
                                    z20 = z10;
                                    z21 = z11;
                                    bVar2 = bVar2;
                                    z14 = z14;
                                    iVar = iVarQ5;
                                    iVar2 = iVarQ4;
                                    iVar6 = iVar6;
                                    iVar7 = iVar7;
                                    iVar8 = iVar8;
                                    eVar = eVar5;
                                }
                                l lVar2 = eVar.f41373f;
                                fVar = lVar2.f42238h;
                                if (fVar.f42205j || !lVar2.f42239i.f42205j) {
                                    dVar2 = dVar;
                                    iVar3 = iVar6;
                                    iVar4 = iVar7;
                                    iVar5 = iVar8;
                                    i13 = 8;
                                    i14 = 0;
                                    i15 = 1;
                                    i16 = 1;
                                } else {
                                    dVar2 = dVar;
                                    iVar5 = iVar8;
                                    dVar2.f(iVar5, fVar.f42202g);
                                    iVar4 = iVar7;
                                    dVar2.f(iVar4, eVar.f41373f.f42239i.f42202g);
                                    iVar3 = iVar6;
                                    dVar2.f(iVar3, eVar.f41373f.f42228k.f42202g);
                                    e eVar8 = eVar.f41350N;
                                    if (eVar8 == null || z12 || !z20) {
                                        i13 = 8;
                                        i14 = 0;
                                        i15 = 1;
                                    } else {
                                        i15 = 1;
                                        if (eVar.f41375g[1]) {
                                            i13 = 8;
                                            i14 = 0;
                                            dVar2.h(dVar2.q(eVar8.f41341E), iVar4, 0, 8);
                                        } else {
                                            i13 = 8;
                                            i14 = 0;
                                        }
                                    }
                                    i16 = i14;
                                }
                                if (eVar.f41383k == 2) {
                                    i17 = i14;
                                } else {
                                    i17 = i16;
                                }
                                if (i17 == 0) {
                                    if (eVar.f41349M[i15] == bVar2 || !(eVar instanceof f)) {
                                        i18 = i14;
                                    } else {
                                        i18 = i15;
                                    }
                                    if (i18 != 0) {
                                        i11 = i14;
                                    }
                                    if (z14 || !((i20 = eVar.f41403u) == i15 || i20 == -1)) {
                                        i19 = i14;
                                    } else {
                                        i19 = i15;
                                    }
                                    eVar2 = eVar.f41350N;
                                    if (eVar2 != null) {
                                        iVarQ = dVar2.q(eVar2.f41341E);
                                    } else {
                                        iVarQ = null;
                                    }
                                    e eVar9 = eVar.f41350N;
                                    i iVarQ9 = eVar9 != null ? dVar2.q(eVar9.f41339C) : null;
                                    if (eVar.f41361Y <= 0 || eVar.f41374f0 == i13) {
                                        dVar2.e(iVar3, iVar5, n(), i13);
                                        dVar3 = eVar.f41342F.f41321d;
                                        if (dVar3 != null) {
                                            dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                                            if (z20) {
                                                dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                                            }
                                            z22 = i14;
                                        } else {
                                            if (eVar.f41374f0 == i13) {
                                                dVar2.e(iVar3, iVar5, i14, i13);
                                            }
                                            z22 = z17;
                                        }
                                    } else {
                                        z22 = z17;
                                    }
                                    h(dVar, false, z20, z21, eVar.f41375g[i15], iVarQ9, iVarQ, eVar.f41349M[i15], i18, eVar.f41339C, eVar.f41341E, eVar.f41356T, i11, eVar.f41364a0, eVar.f41406w[i15], eVar.f41368c0, i19, z12, z13, z19, i30, i29, eVar.f41397r, eVar.f41399s, eVar.f41401t, z22);
                                }
                                if (z14) {
                                    if (this.f41403u == 1) {
                                        dVar.k(iVar4, iVar5, iVar, iVar2, this.f41405v, 8);
                                    } else {
                                        dVar.k(iVar, iVar2, iVar4, iVar5, this.f41405v, 8);
                                    }
                                }
                                if (this.f41345I.j()) {
                                    dVar.b(this, this.f41345I.g().e(), (float) Math.toRadians(this.f41407x + 90.0f), this.f41345I.c());
                                }
                            }
                            z20 = z10;
                            iVar = iVarQ5;
                            iVar2 = iVarQ4;
                            z21 = z11;
                            eVar = this;
                            l lVar3 = eVar.f41373f;
                            fVar = lVar3.f42238h;
                            if (fVar.f42205j) {
                                dVar2 = dVar;
                                iVar3 = iVar6;
                                iVar4 = iVar7;
                                iVar5 = iVar8;
                                i13 = 8;
                                i14 = 0;
                                i15 = 1;
                                i16 = 1;
                            } else {
                                dVar2 = dVar;
                                iVar3 = iVar6;
                                iVar4 = iVar7;
                                iVar5 = iVar8;
                                i13 = 8;
                                i14 = 0;
                                i15 = 1;
                                i16 = 1;
                            }
                            if (eVar.f41383k == 2) {
                                i17 = i14;
                            } else {
                                i17 = i16;
                            }
                            if (i17 == 0) {
                                if (eVar.f41349M[i15] == bVar2) {
                                    i18 = i14;
                                } else {
                                    i18 = i14;
                                }
                                if (i18 != 0) {
                                    i11 = i14;
                                }
                                if (z14) {
                                    i19 = i14;
                                } else {
                                    i19 = i14;
                                }
                                eVar2 = eVar.f41350N;
                                if (eVar2 != null) {
                                    iVarQ = dVar2.q(eVar2.f41341E);
                                } else {
                                    iVarQ = null;
                                }
                                e eVar10 = eVar.f41350N;
                                if (eVar10 != null) {
                                }
                                if (eVar.f41361Y <= 0) {
                                    dVar2.e(iVar3, iVar5, n(), i13);
                                    dVar3 = eVar.f41342F.f41321d;
                                    if (dVar3 != null) {
                                        dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                                        if (z20) {
                                            dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                                        }
                                        z22 = i14;
                                    } else {
                                        if (eVar.f41374f0 == i13) {
                                            dVar2.e(iVar3, iVar5, i14, i13);
                                        }
                                        z22 = z17;
                                    }
                                } else {
                                    dVar2.e(iVar3, iVar5, n(), i13);
                                    dVar3 = eVar.f41342F.f41321d;
                                    if (dVar3 != null) {
                                        dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                                        if (z20) {
                                            dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                                        }
                                        z22 = i14;
                                    } else {
                                        if (eVar.f41374f0 == i13) {
                                            dVar2.e(iVar3, iVar5, i14, i13);
                                        }
                                        z22 = z17;
                                    }
                                }
                                h(dVar, false, z20, z21, eVar.f41375g[i15], iVarQ9, iVarQ, eVar.f41349M[i15], i18, eVar.f41339C, eVar.f41341E, eVar.f41356T, i11, eVar.f41364a0, eVar.f41406w[i15], eVar.f41368c0, i19, z12, z13, z19, i30, i29, eVar.f41397r, eVar.f41399s, eVar.f41401t, z22);
                            }
                            if (z14) {
                                if (this.f41403u == 1) {
                                    dVar.k(iVar4, iVar5, iVar, iVar2, this.f41405v, 8);
                                } else {
                                    dVar.k(iVar, iVar2, iVar4, iVar5, this.f41405v, 8);
                                }
                            }
                            if (this.f41345I.j()) {
                                dVar.b(this, this.f41345I.g().e(), (float) Math.toRadians(this.f41407x + 90.0f), this.f41345I.c());
                            }
                        }
                        i11 = i31;
                        i30 = i30;
                        i29 = i29;
                        i10 = i27;
                    }
                    z14 = true;
                    int[] iArr2 = eVar5.f41389n;
                    iArr2[0] = i29;
                    iArr2[1] = i30;
                    eVar5.f41379i = z14;
                    if (z14) {
                    }
                    bVar = eVar5.f41349M[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        i12 = 0;
                    } else {
                        i12 = i10;
                    }
                    z17 = !eVar5.f41345I.j();
                    boolean[] zArr2 = eVar5.f41348L;
                    z18 = zArr2[0];
                    z19 = zArr2[1];
                    if (eVar5.f41381j != 2) {
                        j jVar3 = eVar5.f41371e;
                        fVar2 = jVar3.f42238h;
                        if (fVar2.f42205j) {
                        }
                        eVar3 = eVar5.f41350N;
                        if (eVar3 != null) {
                            iVarQ2 = dVar.q(eVar3.f41340D);
                        } else {
                            iVarQ2 = null;
                        }
                        eVar4 = eVar5.f41350N;
                        if (eVar4 != null) {
                            iVarQ3 = dVar.q(eVar4.f41338B);
                        } else {
                            iVarQ3 = null;
                        }
                        z21 = z11;
                        iVar = iVarQ5;
                        iVar2 = iVarQ4;
                        z20 = z10;
                        h(dVar, true, z21, z20, eVar5.f41375g[0], iVarQ3, iVarQ2, eVar5.f41349M[0], z16, eVar5.f41338B, eVar5.f41340D, eVar5.f41355S, i12, eVar5.f41362Z, eVar5.f41406w[0], eVar5.f41366b0, z15, z13, z12, z18, i29, i30, eVar5.f41391o, eVar5.f41393p, eVar5.f41395q, z17);
                    } else {
                        z20 = z10;
                        iVar = iVarQ5;
                        iVar2 = iVarQ4;
                        z21 = z11;
                    }
                    eVar = this;
                    l lVar4 = eVar.f41373f;
                    fVar = lVar4.f42238h;
                    if (fVar.f42205j) {
                        dVar2 = dVar;
                        iVar3 = iVar6;
                        iVar4 = iVar7;
                        iVar5 = iVar8;
                        i13 = 8;
                        i14 = 0;
                        i15 = 1;
                        i16 = 1;
                    } else {
                        dVar2 = dVar;
                        iVar3 = iVar6;
                        iVar4 = iVar7;
                        iVar5 = iVar8;
                        i13 = 8;
                        i14 = 0;
                        i15 = 1;
                        i16 = 1;
                    }
                    if (eVar.f41383k == 2) {
                        i17 = i14;
                    } else {
                        i17 = i16;
                    }
                    if (i17 == 0) {
                        if (eVar.f41349M[i15] == bVar2) {
                            i18 = i14;
                        } else {
                            i18 = i14;
                        }
                        if (i18 != 0) {
                            i11 = i14;
                        }
                        if (z14) {
                            i19 = i14;
                        } else {
                            i19 = i14;
                        }
                        eVar2 = eVar.f41350N;
                        if (eVar2 != null) {
                            iVarQ = dVar2.q(eVar2.f41341E);
                        } else {
                            iVarQ = null;
                        }
                        e eVar11 = eVar.f41350N;
                        if (eVar11 != null) {
                        }
                        if (eVar.f41361Y <= 0) {
                            dVar2.e(iVar3, iVar5, n(), i13);
                            dVar3 = eVar.f41342F.f41321d;
                            if (dVar3 != null) {
                                dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                                if (z20) {
                                    dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                                }
                                z22 = i14;
                            } else {
                                if (eVar.f41374f0 == i13) {
                                    dVar2.e(iVar3, iVar5, i14, i13);
                                }
                                z22 = z17;
                            }
                        } else {
                            dVar2.e(iVar3, iVar5, n(), i13);
                            dVar3 = eVar.f41342F.f41321d;
                            if (dVar3 != null) {
                                dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                                if (z20) {
                                    dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                                }
                                z22 = i14;
                            } else {
                                if (eVar.f41374f0 == i13) {
                                    dVar2.e(iVar3, iVar5, i14, i13);
                                }
                                z22 = z17;
                            }
                        }
                        h(dVar, false, z20, z21, eVar.f41375g[i15], iVarQ9, iVarQ, eVar.f41349M[i15], i18, eVar.f41339C, eVar.f41341E, eVar.f41356T, i11, eVar.f41364a0, eVar.f41406w[i15], eVar.f41368c0, i19, z12, z13, z19, i30, i29, eVar.f41397r, eVar.f41399s, eVar.f41401t, z22);
                    }
                    if (z14) {
                        if (this.f41403u == 1) {
                            dVar.k(iVar4, iVar5, iVar, iVar2, this.f41405v, 8);
                        } else {
                            dVar.k(iVar, iVar2, iVar4, iVar5, this.f41405v, 8);
                        }
                    }
                    if (this.f41345I.j()) {
                        dVar.b(this, this.f41345I.g().e(), (float) Math.toRadians(this.f41407x + 90.0f), this.f41345I.c());
                    }
                }
                eVar5.f41403u = 0;
                i10 = (int) (f10 * i24);
                if (bVar5 == bVar4) {
                    i11 = i28;
                    z14 = true;
                    int[] iArr3 = eVar5.f41389n;
                    iArr3[0] = i29;
                    iArr3[1] = i30;
                    eVar5.f41379i = z14;
                    if (z14) {
                    }
                    bVar = eVar5.f41349M[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        i12 = 0;
                    } else {
                        i12 = i10;
                    }
                    z17 = !eVar5.f41345I.j();
                    boolean[] zArr3 = eVar5.f41348L;
                    z18 = zArr3[0];
                    z19 = zArr3[1];
                    if (eVar5.f41381j != 2) {
                        j jVar4 = eVar5.f41371e;
                        fVar2 = jVar4.f42238h;
                        if (fVar2.f42205j) {
                        }
                        eVar3 = eVar5.f41350N;
                        if (eVar3 != null) {
                            iVarQ2 = dVar.q(eVar3.f41340D);
                        } else {
                            iVarQ2 = null;
                        }
                        eVar4 = eVar5.f41350N;
                        if (eVar4 != null) {
                            iVarQ3 = dVar.q(eVar4.f41338B);
                        } else {
                            iVarQ3 = null;
                        }
                        z21 = z11;
                        iVar = iVarQ5;
                        iVar2 = iVarQ4;
                        z20 = z10;
                        h(dVar, true, z21, z20, eVar5.f41375g[0], iVarQ3, iVarQ2, eVar5.f41349M[0], z16, eVar5.f41338B, eVar5.f41340D, eVar5.f41355S, i12, eVar5.f41362Z, eVar5.f41406w[0], eVar5.f41366b0, z15, z13, z12, z18, i29, i30, eVar5.f41391o, eVar5.f41393p, eVar5.f41395q, z17);
                    } else {
                        z20 = z10;
                        iVar = iVarQ5;
                        iVar2 = iVarQ4;
                        z21 = z11;
                    }
                    eVar = this;
                    l lVar5 = eVar.f41373f;
                    fVar = lVar5.f42238h;
                    if (fVar.f42205j) {
                        dVar2 = dVar;
                        iVar3 = iVar6;
                        iVar4 = iVar7;
                        iVar5 = iVar8;
                        i13 = 8;
                        i14 = 0;
                        i15 = 1;
                        i16 = 1;
                    } else {
                        dVar2 = dVar;
                        iVar3 = iVar6;
                        iVar4 = iVar7;
                        iVar5 = iVar8;
                        i13 = 8;
                        i14 = 0;
                        i15 = 1;
                        i16 = 1;
                    }
                    if (eVar.f41383k == 2) {
                        i17 = i14;
                    } else {
                        i17 = i16;
                    }
                    if (i17 == 0) {
                        if (eVar.f41349M[i15] == bVar2) {
                            i18 = i14;
                        } else {
                            i18 = i14;
                        }
                        if (i18 != 0) {
                            i11 = i14;
                        }
                        if (z14) {
                            i19 = i14;
                        } else {
                            i19 = i14;
                        }
                        eVar2 = eVar.f41350N;
                        if (eVar2 != null) {
                            iVarQ = dVar2.q(eVar2.f41341E);
                        } else {
                            iVarQ = null;
                        }
                        e eVar12 = eVar.f41350N;
                        if (eVar12 != null) {
                        }
                        if (eVar.f41361Y <= 0) {
                            dVar2.e(iVar3, iVar5, n(), i13);
                            dVar3 = eVar.f41342F.f41321d;
                            if (dVar3 != null) {
                                dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                                if (z20) {
                                    dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                                }
                                z22 = i14;
                            } else {
                                if (eVar.f41374f0 == i13) {
                                    dVar2.e(iVar3, iVar5, i14, i13);
                                }
                                z22 = z17;
                            }
                        } else {
                            dVar2.e(iVar3, iVar5, n(), i13);
                            dVar3 = eVar.f41342F.f41321d;
                            if (dVar3 != null) {
                                dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                                if (z20) {
                                    dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                                }
                                z22 = i14;
                            } else {
                                if (eVar.f41374f0 == i13) {
                                    dVar2.e(iVar3, iVar5, i14, i13);
                                }
                                z22 = z17;
                            }
                        }
                        h(dVar, false, z20, z21, eVar.f41375g[i15], iVarQ9, iVarQ, eVar.f41349M[i15], i18, eVar.f41339C, eVar.f41341E, eVar.f41356T, i11, eVar.f41364a0, eVar.f41406w[i15], eVar.f41368c0, i19, z12, z13, z19, i30, i29, eVar.f41397r, eVar.f41399s, eVar.f41401t, z22);
                    }
                    if (z14) {
                        if (this.f41403u == 1) {
                            dVar.k(iVar4, iVar5, iVar, iVar2, this.f41405v, 8);
                        } else {
                            dVar.k(iVar, iVar2, iVar4, iVar5, this.f41405v, 8);
                        }
                    }
                    if (this.f41345I.j()) {
                        dVar.b(this, this.f41345I.g().e(), (float) Math.toRadians(this.f41407x + 90.0f), this.f41345I.c());
                    }
                }
                i29 = 4;
                i30 = i30;
            }
            i10 = i27;
            i11 = i28;
            z14 = true;
            int[] iArr4 = eVar5.f41389n;
            iArr4[0] = i29;
            iArr4[1] = i30;
            eVar5.f41379i = z14;
            if (z14) {
            }
            bVar = eVar5.f41349M[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z16) {
                i12 = 0;
            } else {
                i12 = i10;
            }
            z17 = !eVar5.f41345I.j();
            boolean[] zArr4 = eVar5.f41348L;
            z18 = zArr4[0];
            z19 = zArr4[1];
            if (eVar5.f41381j != 2) {
                j jVar5 = eVar5.f41371e;
                fVar2 = jVar5.f42238h;
                if (fVar2.f42205j) {
                }
                eVar3 = eVar5.f41350N;
                if (eVar3 != null) {
                    iVarQ2 = dVar.q(eVar3.f41340D);
                } else {
                    iVarQ2 = null;
                }
                eVar4 = eVar5.f41350N;
                if (eVar4 != null) {
                    iVarQ3 = dVar.q(eVar4.f41338B);
                } else {
                    iVarQ3 = null;
                }
                z21 = z11;
                iVar = iVarQ5;
                iVar2 = iVarQ4;
                z20 = z10;
                h(dVar, true, z21, z20, eVar5.f41375g[0], iVarQ3, iVarQ2, eVar5.f41349M[0], z16, eVar5.f41338B, eVar5.f41340D, eVar5.f41355S, i12, eVar5.f41362Z, eVar5.f41406w[0], eVar5.f41366b0, z15, z13, z12, z18, i29, i30, eVar5.f41391o, eVar5.f41393p, eVar5.f41395q, z17);
            } else {
                z20 = z10;
                iVar = iVarQ5;
                iVar2 = iVarQ4;
                z21 = z11;
            }
            eVar = this;
            l lVar6 = eVar.f41373f;
            fVar = lVar6.f42238h;
            if (fVar.f42205j) {
                dVar2 = dVar;
                iVar3 = iVar6;
                iVar4 = iVar7;
                iVar5 = iVar8;
                i13 = 8;
                i14 = 0;
                i15 = 1;
                i16 = 1;
            } else {
                dVar2 = dVar;
                iVar3 = iVar6;
                iVar4 = iVar7;
                iVar5 = iVar8;
                i13 = 8;
                i14 = 0;
                i15 = 1;
                i16 = 1;
            }
            if (eVar.f41383k == 2) {
                i17 = i14;
            } else {
                i17 = i16;
            }
            if (i17 == 0) {
                if (eVar.f41349M[i15] == bVar2) {
                    i18 = i14;
                } else {
                    i18 = i14;
                }
                if (i18 != 0) {
                    i11 = i14;
                }
                if (z14) {
                    i19 = i14;
                } else {
                    i19 = i14;
                }
                eVar2 = eVar.f41350N;
                if (eVar2 != null) {
                    iVarQ = dVar2.q(eVar2.f41341E);
                } else {
                    iVarQ = null;
                }
                e eVar13 = eVar.f41350N;
                if (eVar13 != null) {
                }
                if (eVar.f41361Y <= 0) {
                    dVar2.e(iVar3, iVar5, n(), i13);
                    dVar3 = eVar.f41342F.f41321d;
                    if (dVar3 != null) {
                        dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                        if (z20) {
                            dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                        }
                        z22 = i14;
                    } else {
                        if (eVar.f41374f0 == i13) {
                            dVar2.e(iVar3, iVar5, i14, i13);
                        }
                        z22 = z17;
                    }
                } else {
                    dVar2.e(iVar3, iVar5, n(), i13);
                    dVar3 = eVar.f41342F.f41321d;
                    if (dVar3 != null) {
                        dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                        if (z20) {
                            dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                        }
                        z22 = i14;
                    } else {
                        if (eVar.f41374f0 == i13) {
                            dVar2.e(iVar3, iVar5, i14, i13);
                        }
                        z22 = z17;
                    }
                }
                h(dVar, false, z20, z21, eVar.f41375g[i15], iVarQ9, iVarQ, eVar.f41349M[i15], i18, eVar.f41339C, eVar.f41341E, eVar.f41356T, i11, eVar.f41364a0, eVar.f41406w[i15], eVar.f41368c0, i19, z12, z13, z19, i30, i29, eVar.f41397r, eVar.f41399s, eVar.f41401t, z22);
            }
            if (z14) {
                if (this.f41403u == 1) {
                    dVar.k(iVar4, iVar5, iVar, iVar2, this.f41405v, 8);
                } else {
                    dVar.k(iVar, iVar2, iVar4, iVar5, this.f41405v, 8);
                }
            }
            if (this.f41345I.j()) {
                dVar.b(this, this.f41345I.g().e(), (float) Math.toRadians(this.f41407x + 90.0f), this.f41345I.c());
            }
        }
        i30 = i30;
        i29 = i29;
        i10 = i27;
        i11 = i28;
        z14 = false;
        int[] iArr5 = eVar5.f41389n;
        iArr5[0] = i29;
        iArr5[1] = i30;
        eVar5.f41379i = z14;
        if (z14) {
        }
        bVar = eVar5.f41349M[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            i12 = 0;
        } else {
            i12 = i10;
        }
        z17 = !eVar5.f41345I.j();
        boolean[] zArr5 = eVar5.f41348L;
        z18 = zArr5[0];
        z19 = zArr5[1];
        if (eVar5.f41381j != 2) {
            j jVar6 = eVar5.f41371e;
            fVar2 = jVar6.f42238h;
            if (fVar2.f42205j) {
            }
            eVar3 = eVar5.f41350N;
            if (eVar3 != null) {
                iVarQ2 = dVar.q(eVar3.f41340D);
            } else {
                iVarQ2 = null;
            }
            eVar4 = eVar5.f41350N;
            if (eVar4 != null) {
                iVarQ3 = dVar.q(eVar4.f41338B);
            } else {
                iVarQ3 = null;
            }
            z21 = z11;
            iVar = iVarQ5;
            iVar2 = iVarQ4;
            z20 = z10;
            h(dVar, true, z21, z20, eVar5.f41375g[0], iVarQ3, iVarQ2, eVar5.f41349M[0], z16, eVar5.f41338B, eVar5.f41340D, eVar5.f41355S, i12, eVar5.f41362Z, eVar5.f41406w[0], eVar5.f41366b0, z15, z13, z12, z18, i29, i30, eVar5.f41391o, eVar5.f41393p, eVar5.f41395q, z17);
        } else {
            z20 = z10;
            iVar = iVarQ5;
            iVar2 = iVarQ4;
            z21 = z11;
        }
        eVar = this;
        l lVar7 = eVar.f41373f;
        fVar = lVar7.f42238h;
        if (fVar.f42205j) {
            dVar2 = dVar;
            iVar3 = iVar6;
            iVar4 = iVar7;
            iVar5 = iVar8;
            i13 = 8;
            i14 = 0;
            i15 = 1;
            i16 = 1;
        } else {
            dVar2 = dVar;
            iVar3 = iVar6;
            iVar4 = iVar7;
            iVar5 = iVar8;
            i13 = 8;
            i14 = 0;
            i15 = 1;
            i16 = 1;
        }
        if (eVar.f41383k == 2) {
            i17 = i14;
        } else {
            i17 = i16;
        }
        if (i17 == 0) {
            if (eVar.f41349M[i15] == bVar2) {
                i18 = i14;
            } else {
                i18 = i14;
            }
            if (i18 != 0) {
                i11 = i14;
            }
            if (z14) {
                i19 = i14;
            } else {
                i19 = i14;
            }
            eVar2 = eVar.f41350N;
            if (eVar2 != null) {
                iVarQ = dVar2.q(eVar2.f41341E);
            } else {
                iVarQ = null;
            }
            e eVar14 = eVar.f41350N;
            if (eVar14 != null) {
            }
            if (eVar.f41361Y <= 0) {
                dVar2.e(iVar3, iVar5, n(), i13);
                dVar3 = eVar.f41342F.f41321d;
                if (dVar3 != null) {
                    dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                    if (z20) {
                        dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                    }
                    z22 = i14;
                } else {
                    if (eVar.f41374f0 == i13) {
                        dVar2.e(iVar3, iVar5, i14, i13);
                    }
                    z22 = z17;
                }
            } else {
                dVar2.e(iVar3, iVar5, n(), i13);
                dVar3 = eVar.f41342F.f41321d;
                if (dVar3 != null) {
                    dVar2.e(iVar3, dVar2.q(dVar3), i14, i13);
                    if (z20) {
                        dVar2.h(iVarQ, dVar2.q(eVar.f41341E), i14, 5);
                    }
                    z22 = i14;
                } else {
                    if (eVar.f41374f0 == i13) {
                        dVar2.e(iVar3, iVar5, i14, i13);
                    }
                    z22 = z17;
                }
            }
            h(dVar, false, z20, z21, eVar.f41375g[i15], iVarQ9, iVarQ, eVar.f41349M[i15], i18, eVar.f41339C, eVar.f41341E, eVar.f41356T, i11, eVar.f41364a0, eVar.f41406w[i15], eVar.f41368c0, i19, z12, z13, z19, i30, i29, eVar.f41397r, eVar.f41399s, eVar.f41401t, z22);
        }
        if (z14) {
            if (this.f41403u == 1) {
                dVar.k(iVar4, iVar5, iVar, iVar2, this.f41405v, 8);
            } else {
                dVar.k(iVar, iVar2, iVar4, iVar5, this.f41405v, 8);
            }
        }
        if (this.f41345I.j()) {
            dVar.b(this, this.f41345I.g().e(), (float) Math.toRadians(this.f41407x + 90.0f), this.f41345I.c());
        }
    }

    public void f0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f41355S = i10;
        this.f41356T = i11;
        if (this.f41374f0 == 8) {
            this.f41351O = 0;
            this.f41352P = 0;
            return;
        }
        b[] bVarArr = this.f41349M;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i16 < (i15 = this.f41351O)) {
            i16 = i15;
        }
        if (bVarArr[1] == bVar2 && i17 < (i14 = this.f41352P)) {
            i17 = i14;
        }
        this.f41351O = i16;
        this.f41352P = i17;
        int i18 = this.f41364a0;
        if (i17 < i18) {
            this.f41352P = i18;
        }
        int i19 = this.f41362Z;
        if (i16 < i19) {
            this.f41351O = i19;
        }
    }

    public boolean g() {
        return this.f41374f0 != 8;
    }

    public void g0(boolean z10) {
        this.f41408y = z10;
    }

    public void h0(int i10) {
        this.f41352P = i10;
        int i11 = this.f41364a0;
        if (i10 < i11) {
            this.f41352P = i11;
        }
    }

    public void i(d.b bVar, e eVar, d.b bVar2, int i10) {
        d.b bVar3;
        d.b bVar4;
        boolean z10;
        d.b bVar5 = d.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 != bVar5) {
                d.b bVar6 = d.b.LEFT;
                if (bVar2 == bVar6 || bVar2 == d.b.RIGHT) {
                    i(bVar6, eVar, bVar2, 0);
                    i(d.b.RIGHT, eVar, bVar2, 0);
                    m(bVar5).a(eVar.m(bVar2), 0);
                    return;
                }
                d.b bVar7 = d.b.TOP;
                if (bVar2 == bVar7 || bVar2 == d.b.BOTTOM) {
                    i(bVar7, eVar, bVar2, 0);
                    i(d.b.BOTTOM, eVar, bVar2, 0);
                    m(bVar5).a(eVar.m(bVar2), 0);
                    return;
                }
                return;
            }
            d.b bVar8 = d.b.LEFT;
            d dVarM = m(bVar8);
            d.b bVar9 = d.b.RIGHT;
            d dVarM2 = m(bVar9);
            d.b bVar10 = d.b.TOP;
            d dVarM3 = m(bVar10);
            d.b bVar11 = d.b.BOTTOM;
            d dVarM4 = m(bVar11);
            boolean z11 = true;
            if ((dVarM == null || !dVarM.j()) && (dVarM2 == null || !dVarM2.j())) {
                i(bVar8, eVar, bVar8, 0);
                i(bVar9, eVar, bVar9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((dVarM3 == null || !dVarM3.j()) && (dVarM4 == null || !dVarM4.j())) {
                i(bVar10, eVar, bVar10, 0);
                i(bVar11, eVar, bVar11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                m(bVar5).a(eVar.m(bVar5), 0);
                return;
            }
            if (z10) {
                d.b bVar12 = d.b.CENTER_X;
                m(bVar12).a(eVar.m(bVar12), 0);
                return;
            } else {
                if (z11) {
                    d.b bVar13 = d.b.CENTER_Y;
                    m(bVar13).a(eVar.m(bVar13), 0);
                    return;
                }
                return;
            }
        }
        d.b bVar14 = d.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = d.b.LEFT) || bVar2 == d.b.RIGHT)) {
            d dVarM5 = m(bVar4);
            d dVarM6 = eVar.m(bVar2);
            d dVarM7 = m(d.b.RIGHT);
            dVarM5.a(dVarM6, 0);
            dVarM7.a(dVarM6, 0);
            m(bVar14).a(dVarM6, 0);
            return;
        }
        d.b bVar15 = d.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = d.b.TOP) || bVar2 == d.b.BOTTOM)) {
            d dVarM8 = eVar.m(bVar2);
            m(bVar3).a(dVarM8, 0);
            m(d.b.BOTTOM).a(dVarM8, 0);
            m(bVar15).a(dVarM8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            d.b bVar16 = d.b.LEFT;
            m(bVar16).a(eVar.m(bVar16), 0);
            d.b bVar17 = d.b.RIGHT;
            m(bVar17).a(eVar.m(bVar17), 0);
            m(bVar14).a(eVar.m(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            d.b bVar18 = d.b.TOP;
            m(bVar18).a(eVar.m(bVar18), 0);
            d.b bVar19 = d.b.BOTTOM;
            m(bVar19).a(eVar.m(bVar19), 0);
            m(bVar15).a(eVar.m(bVar2), 0);
            return;
        }
        d dVarM9 = m(bVar);
        d dVarM10 = eVar.m(bVar2);
        if (dVarM9.k(dVarM10)) {
            d.b bVar20 = d.b.BASELINE;
            if (bVar == bVar20) {
                d dVarM11 = m(d.b.TOP);
                d dVarM12 = m(d.b.BOTTOM);
                if (dVarM11 != null) {
                    dVarM11.l();
                }
                if (dVarM12 != null) {
                    dVarM12.l();
                }
                i10 = 0;
            } else if (bVar == d.b.TOP || bVar == d.b.BOTTOM) {
                d dVarM13 = m(bVar20);
                if (dVarM13 != null) {
                    dVarM13.l();
                }
                d dVarM14 = m(bVar5);
                if (dVarM14.g() != dVarM10) {
                    dVarM14.l();
                }
                d dVarD = m(bVar).d();
                d dVarM15 = m(bVar15);
                if (dVarM15.j()) {
                    dVarD.l();
                    dVarM15.l();
                }
            } else if (bVar == d.b.LEFT || bVar == d.b.RIGHT) {
                d dVarM16 = m(bVar5);
                if (dVarM16.g() != dVarM10) {
                    dVarM16.l();
                }
                d dVarD2 = m(bVar).d();
                d dVarM17 = m(bVar14);
                if (dVarM17.j()) {
                    dVarD2.l();
                    dVarM17.l();
                }
            }
            dVarM9.a(dVarM10, i10);
        }
    }

    public void i0(float f10) {
        this.f41366b0 = f10;
    }

    public void j(d dVar, d dVar2, int i10) {
        if (dVar.e() == this) {
            i(dVar.h(), dVar2.e(), dVar2.h(), i10);
        }
    }

    public void j0(int i10) {
        this.f41388m0 = i10;
    }

    public void k(e eVar, float f10, int i10) {
        d.b bVar = d.b.CENTER;
        T(bVar, eVar, bVar, i10, 0);
        this.f41407x = f10;
    }

    public void k0(int i10, int i11) {
        this.f41355S = i10;
        int i12 = i11 - i10;
        this.f41351O = i12;
        int i13 = this.f41362Z;
        if (i12 < i13) {
            this.f41351O = i13;
        }
    }

    public void l(d dVar) {
        dVar.q(this.f41338B);
        dVar.q(this.f41339C);
        dVar.q(this.f41340D);
        dVar.q(this.f41341E);
        if (this.f41361Y > 0) {
            dVar.q(this.f41342F);
        }
    }

    public void l0(b bVar) {
        this.f41349M[0] = bVar;
    }

    public d m(d.b bVar) {
        switch (a.f41410a[bVar.ordinal()]) {
            case 1:
                return this.f41338B;
            case 2:
                return this.f41339C;
            case 3:
                return this.f41340D;
            case 4:
                return this.f41341E;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return this.f41342F;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return this.f41345I;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return this.f41343G;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return this.f41344H;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public void m0(int i10, int i11, int i12, float f10) {
        this.f41385l = i10;
        this.f41391o = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f41393p = i12;
        this.f41395q = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f41385l = 2;
    }

    public int n() {
        return this.f41361Y;
    }

    public void n0(float f10) {
        this.f41396q0[0] = f10;
    }

    public float o(int i10) {
        if (i10 == 0) {
            return this.f41366b0;
        }
        if (i10 == 1) {
            return this.f41368c0;
        }
        return -1.0f;
    }

    protected void o0(int i10, boolean z10) {
        this.f41348L[i10] = z10;
    }

    public int p() {
        return R() + this.f41352P;
    }

    public void p0(boolean z10) {
        this.f41409z = z10;
    }

    public Object q() {
        return this.f41370d0;
    }

    public void q0(boolean z10) {
        this.f41337A = z10;
    }

    public String r() {
        return this.f41376g0;
    }

    public void r0(int i10) {
        this.f41406w[1] = i10;
    }

    public b s(int i10) {
        if (i10 == 0) {
            return y();
        }
        if (i10 == 1) {
            return M();
        }
        return null;
    }

    public void s0(int i10) {
        this.f41406w[0] = i10;
    }

    public float t() {
        return this.f41353Q;
    }

    public void t0(int i10) {
        if (i10 < 0) {
            this.f41364a0 = 0;
        } else {
            this.f41364a0 = i10;
        }
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f41378h0 != null) {
            str = "type: " + this.f41378h0 + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f41376g0 != null) {
            str2 = "id: " + this.f41376g0 + " ";
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f41355S);
        sb2.append(", ");
        sb2.append(this.f41356T);
        sb2.append(") - (");
        sb2.append(this.f41351O);
        sb2.append(" x ");
        sb2.append(this.f41352P);
        sb2.append(")");
        return sb2.toString();
    }

    public int u() {
        return this.f41354R;
    }

    public void u0(int i10) {
        if (i10 < 0) {
            this.f41362Z = 0;
        } else {
            this.f41362Z = i10;
        }
    }

    public int v() {
        if (this.f41374f0 == 8) {
            return 0;
        }
        return this.f41352P;
    }

    public void v0(int i10, int i11) {
        this.f41355S = i10;
        this.f41356T = i11;
    }

    public float w() {
        return this.f41366b0;
    }

    public void w0(e eVar) {
        this.f41350N = eVar;
    }

    public int x() {
        return this.f41388m0;
    }

    public void x0(float f10) {
        this.f41368c0 = f10;
    }

    public b y() {
        return this.f41349M[0];
    }

    public void y0(int i10) {
        this.f41390n0 = i10;
    }

    public int z() {
        d dVar = this.f41338B;
        int i10 = dVar != null ? dVar.f41322e : 0;
        d dVar2 = this.f41340D;
        return dVar2 != null ? i10 + dVar2.f41322e : i10;
    }

    public void z0(int i10, int i11) {
        this.f41356T = i10;
        int i12 = i11 - i10;
        this.f41352P = i12;
        int i13 = this.f41364a0;
        if (i12 < i13) {
            this.f41352P = i13;
        }
    }
}
