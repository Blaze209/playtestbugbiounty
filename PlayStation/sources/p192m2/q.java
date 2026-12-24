package p192m2;

import G1.O;
import G1.r;
import Z0.C1266j;
import Z0.C1276u;
import java.util.Collections;
import p037c1.C;
import p037c1.C1774a;
import p037c1.C1779f;
import p037c1.S;
import p053d1.d;

/* JADX INFO: compiled from: H265Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class q implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f40074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f40076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f40077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40078e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f40085l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f40079f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f40080g = new w(32, 128);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f40081h = new w(33, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w f40082i = new w(34, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f40083j = new w(39, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f40084k = new w(40, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f40086m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C f40087n = new C();

    /* JADX INFO: compiled from: H265Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f40088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f40089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f40090c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f40091d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f40092e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f40093f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f40094g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f40095h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f40096i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f40097j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f40098k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f40099l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f40100m;

        public a(O o10) {
            this.f40088a = o10;
        }

        private static boolean c(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        private static boolean d(int i10) {
            return i10 < 32 || i10 == 40;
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
            long j10 = this.f40099l;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f40100m;
            this.f40088a.a(j10, z10 ? 1 : 0, (int) (this.f40089b - this.f40098k), i10, null);
        }

        public void a(long j10) {
            this.f40100m = this.f40090c;
            e((int) (j10 - this.f40089b));
            this.f40098k = this.f40089b;
            this.f40089b = j10;
            e(0);
            this.f40096i = false;
        }

        public void b(long j10, int i10, boolean z10) {
            if (this.f40097j && this.f40094g) {
                this.f40100m = this.f40090c;
                this.f40097j = false;
            } else if (this.f40095h || this.f40094g) {
                if (z10 && this.f40096i) {
                    e(i10 + ((int) (j10 - this.f40089b)));
                }
                this.f40098k = this.f40089b;
                this.f40099l = this.f40092e;
                this.f40100m = this.f40090c;
                this.f40096i = true;
            }
        }

        public void f(byte[] bArr, int i10, int i11) {
            if (this.f40093f) {
                int i12 = this.f40091d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f40091d = i12 + (i11 - i10);
                } else {
                    this.f40094g = (bArr[i13] & 128) != 0;
                    this.f40093f = false;
                }
            }
        }

        public void g() {
            this.f40093f = false;
            this.f40094g = false;
            this.f40095h = false;
            this.f40096i = false;
            this.f40097j = false;
        }

        public void h(long j10, int i10, int i11, long j11, boolean z10) {
            this.f40094g = false;
            this.f40095h = false;
            this.f40092e = j11;
            this.f40091d = 0;
            this.f40089b = j10;
            if (!d(i11)) {
                if (this.f40096i && !this.f40097j) {
                    if (z10) {
                        e(i10);
                    }
                    this.f40096i = false;
                }
                if (c(i11)) {
                    this.f40095h = !this.f40097j;
                    this.f40097j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f40090c = z11;
            this.f40093f = z11 || i11 <= 9;
        }
    }

    public q(F f10) {
        this.f40074a = f10;
    }

    private void a() {
        C1774a.j(this.f40076c);
        S.l(this.f40077d);
    }

    private void g(long j10, int i10, int i11, long j11) {
        this.f40077d.b(j10, i10, this.f40078e);
        if (!this.f40078e) {
            this.f40080g.b(i11);
            this.f40081h.b(i11);
            this.f40082i.b(i11);
            if (this.f40080g.c() && this.f40081h.c() && this.f40082i.c()) {
                this.f40076c.f(i(this.f40075b, this.f40080g, this.f40081h, this.f40082i));
                this.f40078e = true;
            }
        }
        if (this.f40083j.b(i11)) {
            w wVar = this.f40083j;
            this.f40087n.S(this.f40083j.f40173d, d.r(wVar.f40173d, wVar.f40174e));
            this.f40087n.V(5);
            this.f40074a.a(j11, this.f40087n);
        }
        if (this.f40084k.b(i11)) {
            w wVar2 = this.f40084k;
            this.f40087n.S(this.f40084k.f40173d, d.r(wVar2.f40173d, wVar2.f40174e));
            this.f40087n.V(5);
            this.f40074a.a(j11, this.f40087n);
        }
    }

    private void h(byte[] bArr, int i10, int i11) {
        this.f40077d.f(bArr, i10, i11);
        if (!this.f40078e) {
            this.f40080g.a(bArr, i10, i11);
            this.f40081h.a(bArr, i10, i11);
            this.f40082i.a(bArr, i10, i11);
        }
        this.f40083j.a(bArr, i10, i11);
        this.f40084k.a(bArr, i10, i11);
    }

    private static C1276u i(String str, w wVar, w wVar2, w wVar3) {
        int i10 = wVar.f40174e;
        byte[] bArr = new byte[wVar2.f40174e + i10 + wVar3.f40174e];
        System.arraycopy(wVar.f40173d, 0, bArr, 0, i10);
        System.arraycopy(wVar2.f40173d, 0, bArr, wVar.f40174e, wVar2.f40174e);
        System.arraycopy(wVar3.f40173d, 0, bArr, wVar.f40174e + wVar2.f40174e, wVar3.f40174e);
        d.a aVarH = d.h(wVar2.f40173d, 3, wVar2.f40174e);
        return new C1276u.b().a0(str).o0("video/hevc").O(C1779f.c(aVarH.f30732a, aVarH.f30733b, aVarH.f30734c, aVarH.f30735d, aVarH.f30739h, aVarH.f30740i)).v0(aVarH.f30742k).Y(aVarH.f30743l).P(new C1266j.b().d(aVarH.f30746o).c(aVarH.f30747p).e(aVarH.f30748q).g(aVarH.f30737f + 8).b(aVarH.f30738g + 8).a()).k0(aVarH.f30744m).g0(aVarH.f30745n).b0(Collections.singletonList(bArr)).K();
    }

    private void j(long j10, int i10, int i11, long j11) {
        this.f40077d.h(j10, i10, i11, j11, this.f40078e);
        if (!this.f40078e) {
            this.f40080g.e(i11);
            this.f40081h.e(i11);
            this.f40082i.e(i11);
        }
        this.f40083j.e(i11);
        this.f40084k.e(i11);
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        a();
        while (c10.a() > 0) {
            int iF = c10.f();
            int iG = c10.g();
            byte[] bArrE = c10.e();
            this.f40085l += (long) c10.a();
            this.f40076c.b(c10, c10.a());
            while (iF < iG) {
                int iC = d.c(bArrE, iF, iG, this.f40079f);
                if (iC == iG) {
                    h(bArrE, iF, iG);
                    return;
                }
                int iE = d.e(bArrE, iC);
                int i10 = iC - iF;
                if (i10 > 0) {
                    h(bArrE, iF, iC);
                }
                int i11 = iG - iC;
                long j10 = this.f40085l - ((long) i11);
                g(j10, i11, i10 < 0 ? -i10 : 0, this.f40086m);
                j(j10, i11, iE, this.f40086m);
                iF = iC + 3;
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f40085l = 0L;
        this.f40086m = -9223372036854775807L;
        d.a(this.f40079f);
        this.f40080g.d();
        this.f40081h.d();
        this.f40082i.d();
        this.f40083j.d();
        this.f40084k.d();
        a aVar = this.f40077d;
        if (aVar != null) {
            aVar.g();
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f40075b = dVar.b();
        O oE = rVar.e(dVar.c(), 2);
        this.f40076c = oE;
        this.f40077d = new a(oE);
        this.f40074a.b(rVar, dVar);
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
        a();
        if (z10) {
            this.f40077d.a(this.f40085l);
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f40086m = j10;
    }
}
