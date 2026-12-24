package p192m2;

import G1.O;
import G1.r;
import Z0.C1266j;
import Z0.C1276u;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import p037c1.C;
import p037c1.C1774a;
import p037c1.C1779f;
import p037c1.S;
import p053d1.d;
import p053d1.e;

/* JADX INFO: compiled from: H264Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f40024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f40025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f40026c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f40030g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f40032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f40033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f40034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f40035l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f40037n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f40031h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f40027d = new w(7, 128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f40028e = new w(8, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f40029f = new w(6, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f40036m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C f40038o = new C();

    /* JADX INFO: compiled from: H264Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f40039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f40040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f40041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray<d.c> f40042d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray<d.b> f40043e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final e f40044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f40045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f40046h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f40047i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f40048j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f40049k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f40050l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f40051m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f40052n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f40053o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f40054p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f40055q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f40056r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f40057s;

        /* JADX INFO: compiled from: H264Reader.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f40058a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f40059b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private d.c f40060c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f40061d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f40062e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f40063f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f40064g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f40065h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f40066i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f40067j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f40068k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f40069l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f40070m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f40071n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f40072o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f40073p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f40058a) {
                    return false;
                }
                if (!aVar.f40058a) {
                    return true;
                }
                d.c cVar = (d.c) C1774a.j(this.f40060c);
                d.c cVar2 = (d.c) C1774a.j(aVar.f40060c);
                return (this.f40063f == aVar.f40063f && this.f40064g == aVar.f40064g && this.f40065h == aVar.f40065h && (!this.f40066i || !aVar.f40066i || this.f40067j == aVar.f40067j) && (((i10 = this.f40061d) == (i11 = aVar.f40061d) || (i10 != 0 && i11 != 0)) && (((i12 = cVar.f30765n) != 0 || cVar2.f30765n != 0 || (this.f40070m == aVar.f40070m && this.f40071n == aVar.f40071n)) && ((i12 != 1 || cVar2.f30765n != 1 || (this.f40072o == aVar.f40072o && this.f40073p == aVar.f40073p)) && (z10 = this.f40068k) == aVar.f40068k && (!z10 || this.f40069l == aVar.f40069l))))) ? false : true;
            }

            public void b() {
                this.f40059b = false;
                this.f40058a = false;
            }

            public boolean d() {
                int i10;
                return this.f40059b && ((i10 = this.f40062e) == 7 || i10 == 2);
            }

            public void e(d.c cVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f40060c = cVar;
                this.f40061d = i10;
                this.f40062e = i11;
                this.f40063f = i12;
                this.f40064g = i13;
                this.f40065h = z10;
                this.f40066i = z11;
                this.f40067j = z12;
                this.f40068k = z13;
                this.f40069l = i14;
                this.f40070m = i15;
                this.f40071n = i16;
                this.f40072o = i17;
                this.f40073p = i18;
                this.f40058a = true;
                this.f40059b = true;
            }

            public void f(int i10) {
                this.f40062e = i10;
                this.f40059b = true;
            }
        }

        public b(O o10, boolean z10, boolean z11) {
            this.f40039a = o10;
            this.f40040b = z10;
            this.f40041c = z11;
            this.f40051m = new a();
            this.f40052n = new a();
            byte[] bArr = new byte[128];
            this.f40045g = bArr;
            this.f40044f = new e(bArr, 0, 0);
            h();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void e(int i10) {
            long j10 = this.f40055q;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f40056r;
            this.f40039a.a(j10, z10 ? 1 : 0, (int) (this.f40048j - this.f40054p), i10, null);
        }

        private void i() {
            boolean zD = this.f40040b ? this.f40052n.d() : this.f40057s;
            boolean z10 = this.f40056r;
            int i10 = this.f40047i;
            boolean z11 = true;
            if (i10 != 5 && (!zD || i10 != 1)) {
                z11 = false;
            }
            this.f40056r = z10 | z11;
        }

        /* JADX WARN: Code duplicated, block: B:53:0x0100  */
        /* JADX WARN: Code duplicated, block: B:54:0x0103  */
        /* JADX WARN: Code duplicated, block: B:56:0x0107  */
        /* JADX WARN: Code duplicated, block: B:58:0x010f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x0110  */
        /* JADX WARN: Code duplicated, block: B:60:0x0119  */
        /* JADX WARN: Code duplicated, block: B:63:0x011f  */
        /* JADX WARN: Code duplicated, block: B:65:0x0129 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x012a  */
        /* JADX WARN: Code duplicated, block: B:76:0x0157  */
        public void a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean zD;
            boolean z12;
            int iH;
            int i12;
            int i13;
            int iG;
            int i14;
            int iG2;
            int iE;
            if (this.f40049k) {
                int i15 = i11 - i10;
                byte[] bArr2 = this.f40045g;
                int length = bArr2.length;
                int i16 = this.f40046h;
                if (length < i16 + i15) {
                    this.f40045g = Arrays.copyOf(bArr2, (i16 + i15) * 2);
                }
                System.arraycopy(bArr, i10, this.f40045g, this.f40046h, i15);
                int i17 = this.f40046h + i15;
                this.f40046h = i17;
                this.f40044f.i(this.f40045g, 0, i17);
                if (this.f40044f.b(8)) {
                    this.f40044f.k();
                    int iE2 = this.f40044f.e(2);
                    this.f40044f.l(5);
                    if (this.f40044f.c()) {
                        this.f40044f.h();
                        if (this.f40044f.c()) {
                            int iH2 = this.f40044f.h();
                            if (!this.f40041c) {
                                this.f40049k = false;
                                this.f40052n.f(iH2);
                                return;
                            }
                            if (this.f40044f.c()) {
                                int iH3 = this.f40044f.h();
                                if (this.f40043e.indexOfKey(iH3) < 0) {
                                    this.f40049k = false;
                                    return;
                                }
                                d.b bVar = this.f40043e.get(iH3);
                                d.c cVar = this.f40042d.get(bVar.f30750b);
                                if (cVar.f30762k) {
                                    if (!this.f40044f.b(2)) {
                                        return;
                                    } else {
                                        this.f40044f.l(2);
                                    }
                                }
                                if (this.f40044f.b(cVar.f30764m)) {
                                    int iE3 = this.f40044f.e(cVar.f30764m);
                                    if (!cVar.f30763l) {
                                        if (this.f40044f.b(1)) {
                                            boolean zD2 = this.f40044f.d();
                                            if (!zD2) {
                                                z10 = zD2;
                                                z11 = false;
                                            } else {
                                                if (!this.f40044f.b(1)) {
                                                    return;
                                                }
                                                z10 = zD2;
                                                z11 = true;
                                                zD = this.f40044f.d();
                                            }
                                            if (this.f40047i == 5) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                iH = 0;
                                            } else if (!this.f40044f.c()) {
                                                return;
                                            } else {
                                                iH = this.f40044f.h();
                                            }
                                            i12 = cVar.f30765n;
                                            if (i12 != 0) {
                                                if (this.f40044f.b(cVar.f30766o)) {
                                                    iE = this.f40044f.e(cVar.f30766o);
                                                    if (bVar.f30751c || z10) {
                                                        i13 = iE;
                                                        iG = 0;
                                                    } else {
                                                        if (!this.f40044f.c()) {
                                                            return;
                                                        }
                                                        iG = this.f40044f.g();
                                                        i13 = iE;
                                                        i14 = 0;
                                                    }
                                                    iG2 = i14;
                                                    this.f40052n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                                    this.f40049k = false;
                                                }
                                                return;
                                            }
                                            if (i12 == 1 || cVar.f30767p) {
                                                i13 = 0;
                                                iG = 0;
                                            } else {
                                                if (!this.f40044f.c()) {
                                                    return;
                                                }
                                                int iG3 = this.f40044f.g();
                                                if (!bVar.f30751c || z10) {
                                                    i14 = iG3;
                                                    i13 = 0;
                                                    iG = 0;
                                                    iG2 = 0;
                                                } else {
                                                    if (!this.f40044f.c()) {
                                                        return;
                                                    }
                                                    iG2 = this.f40044f.g();
                                                    i14 = iG3;
                                                    i13 = 0;
                                                    iG = 0;
                                                }
                                            }
                                            this.f40052n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                            this.f40049k = false;
                                            i14 = iG;
                                            iG2 = i14;
                                            this.f40052n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                            this.f40049k = false;
                                        }
                                        return;
                                    }
                                    z10 = false;
                                    z11 = false;
                                    zD = z11;
                                    if (this.f40047i == 5) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        iH = 0;
                                    } else if (!this.f40044f.c()) {
                                        return;
                                    } else {
                                        iH = this.f40044f.h();
                                    }
                                    i12 = cVar.f30765n;
                                    if (i12 != 0) {
                                        if (i12 == 1) {
                                        }
                                        i13 = 0;
                                        iG = 0;
                                    } else {
                                        if (this.f40044f.b(cVar.f30766o)) {
                                            return;
                                        }
                                        iE = this.f40044f.e(cVar.f30766o);
                                        if (bVar.f30751c) {
                                        }
                                        i13 = iE;
                                        iG = 0;
                                    }
                                    i14 = iG;
                                    iG2 = i14;
                                    this.f40052n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                    this.f40049k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public void b(long j10) {
            i();
            this.f40048j = j10;
            e(0);
            this.f40053o = false;
        }

        public boolean c(long j10, int i10, boolean z10) {
            if (this.f40047i == 9 || (this.f40041c && this.f40052n.c(this.f40051m))) {
                if (z10 && this.f40053o) {
                    e(i10 + ((int) (j10 - this.f40048j)));
                }
                this.f40054p = this.f40048j;
                this.f40055q = this.f40050l;
                this.f40056r = false;
                this.f40053o = true;
            }
            i();
            return this.f40056r;
        }

        public boolean d() {
            return this.f40041c;
        }

        public void f(d.b bVar) {
            this.f40043e.append(bVar.f30749a, bVar);
        }

        public void g(d.c cVar) {
            this.f40042d.append(cVar.f30755d, cVar);
        }

        public void h() {
            this.f40049k = false;
            this.f40053o = false;
            this.f40052n.b();
        }

        public void j(long j10, int i10, long j11, boolean z10) {
            this.f40047i = i10;
            this.f40050l = j11;
            this.f40048j = j10;
            this.f40057s = z10;
            if (!this.f40040b || i10 != 1) {
                if (!this.f40041c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f40051m;
            this.f40051m = this.f40052n;
            this.f40052n = aVar;
            aVar.b();
            this.f40046h = 0;
            this.f40049k = true;
        }
    }

    public p(F f10, boolean z10, boolean z11) {
        this.f40024a = f10;
        this.f40025b = z10;
        this.f40026c = z11;
    }

    private void a() {
        C1774a.j(this.f40033j);
        S.l(this.f40034k);
    }

    private void g(long j10, int i10, int i11, long j11) {
        if (!this.f40035l || this.f40034k.d()) {
            this.f40027d.b(i11);
            this.f40028e.b(i11);
            if (this.f40035l) {
                if (this.f40027d.c()) {
                    w wVar = this.f40027d;
                    this.f40034k.g(d.l(wVar.f40173d, 3, wVar.f40174e));
                    this.f40027d.d();
                } else if (this.f40028e.c()) {
                    w wVar2 = this.f40028e;
                    this.f40034k.f(d.j(wVar2.f40173d, 3, wVar2.f40174e));
                    this.f40028e.d();
                }
            } else if (this.f40027d.c() && this.f40028e.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.f40027d;
                arrayList.add(Arrays.copyOf(wVar3.f40173d, wVar3.f40174e));
                w wVar4 = this.f40028e;
                arrayList.add(Arrays.copyOf(wVar4.f40173d, wVar4.f40174e));
                w wVar5 = this.f40027d;
                d.c cVarL = d.l(wVar5.f40173d, 3, wVar5.f40174e);
                w wVar6 = this.f40028e;
                d.b bVarJ = d.j(wVar6.f40173d, 3, wVar6.f40174e);
                this.f40033j.f(new C1276u.b().a0(this.f40032i).o0("video/avc").O(C1779f.a(cVarL.f30752a, cVarL.f30753b, cVarL.f30754c)).v0(cVarL.f30757f).Y(cVarL.f30758g).P(new C1266j.b().d(cVarL.f30768q).c(cVarL.f30769r).e(cVarL.f30770s).g(cVarL.f30760i + 8).b(cVarL.f30761j + 8).a()).k0(cVarL.f30759h).b0(arrayList).g0(cVarL.f30771t).K());
                this.f40035l = true;
                this.f40034k.g(cVarL);
                this.f40034k.f(bVarJ);
                this.f40027d.d();
                this.f40028e.d();
            }
        }
        if (this.f40029f.b(i11)) {
            w wVar7 = this.f40029f;
            this.f40038o.S(this.f40029f.f40173d, d.r(wVar7.f40173d, wVar7.f40174e));
            this.f40038o.U(4);
            this.f40024a.a(j11, this.f40038o);
        }
        if (this.f40034k.c(j10, i10, this.f40035l)) {
            this.f40037n = false;
        }
    }

    private void h(byte[] bArr, int i10, int i11) {
        if (!this.f40035l || this.f40034k.d()) {
            this.f40027d.a(bArr, i10, i11);
            this.f40028e.a(bArr, i10, i11);
        }
        this.f40029f.a(bArr, i10, i11);
        this.f40034k.a(bArr, i10, i11);
    }

    private void i(long j10, int i10, long j11) {
        if (!this.f40035l || this.f40034k.d()) {
            this.f40027d.e(i10);
            this.f40028e.e(i10);
        }
        this.f40029f.e(i10);
        this.f40034k.j(j10, i10, j11, this.f40037n);
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        a();
        int iF = c10.f();
        int iG = c10.g();
        byte[] bArrE = c10.e();
        this.f40030g += (long) c10.a();
        this.f40033j.b(c10, c10.a());
        while (true) {
            int iC = d.c(bArrE, iF, iG, this.f40031h);
            if (iC == iG) {
                h(bArrE, iF, iG);
                return;
            }
            int iF2 = d.f(bArrE, iC);
            int i10 = iC - iF;
            if (i10 > 0) {
                h(bArrE, iF, iC);
            }
            int i11 = iG - iC;
            long j10 = this.f40030g - ((long) i11);
            g(j10, i11, i10 < 0 ? -i10 : 0, this.f40036m);
            i(j10, iF2, this.f40036m);
            iF = iC + 3;
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f40030g = 0L;
        this.f40037n = false;
        this.f40036m = -9223372036854775807L;
        d.a(this.f40031h);
        this.f40027d.d();
        this.f40028e.d();
        this.f40029f.d();
        b bVar = this.f40034k;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f40032i = dVar.b();
        O oE = rVar.e(dVar.c(), 2);
        this.f40033j = oE;
        this.f40034k = new b(oE, this.f40025b, this.f40026c);
        this.f40024a.b(rVar, dVar);
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
        a();
        if (z10) {
            this.f40034k.b(this.f40030g);
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f40036m = j10;
        this.f40037n |= (i10 & 2) != 0;
    }
}
