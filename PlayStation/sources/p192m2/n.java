package p192m2;

import G1.O;
import G1.r;
import Z0.C1276u;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p053d1.d;

/* JADX INFO: compiled from: H262Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC2985m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double[] f39976q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f39977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f39978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M f39979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f39980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f39981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f39982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f39983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f39984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f39985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f39986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f39987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f39988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f39989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f39990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f39991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f39992p;

    /* JADX INFO: compiled from: H262Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f39993e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f39994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f39997d;

        public a(int i10) {
            this.f39997d = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f39994a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f39997d;
                int length = bArr2.length;
                int i13 = this.f39995b;
                if (length < i13 + i12) {
                    this.f39997d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f39997d, this.f39995b, i12);
                this.f39995b += i12;
            }
        }

        public boolean b(int i10, int i11) {
            if (this.f39994a) {
                int i12 = this.f39995b - i11;
                this.f39995b = i12;
                if (this.f39996c != 0 || i10 != 181) {
                    this.f39994a = false;
                    return true;
                }
                this.f39996c = i12;
            } else if (i10 == 179) {
                this.f39994a = true;
            }
            byte[] bArr = f39993e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f39994a = false;
            this.f39995b = 0;
            this.f39996c = 0;
        }
    }

    public n() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    private static Pair<C1276u, Long> a(a aVar, String str) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        double[] dArr;
        double d10;
        int i12;
        int i13;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f39997d, aVar.f39995b);
        int i14 = bArrCopyOf[4] & 255;
        byte b10 = bArrCopyOf[5];
        int i15 = (i14 << 4) | ((b10 & 255) >> 4);
        int i16 = ((b10 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i17 = (bArrCopyOf[7] & 240) >> 4;
        if (i17 == 2) {
            f10 = i16 * 4;
            i10 = i15 * 3;
        } else {
            if (i17 != 3) {
                if (i17 != 4) {
                    f11 = 1.0f;
                } else {
                    f10 = i16 * 121;
                    i10 = i15 * 100;
                }
                C1276u c1276uK = new C1276u.b().a0(str).o0("video/mpeg2").v0(i15).Y(i16).k0(f11).b0(Collections.singletonList(bArrCopyOf)).K();
                i11 = (bArrCopyOf[7] & 15) - 1;
                if (i11 >= 0) {
                    dArr = f39976q;
                    if (i11 < dArr.length) {
                        d10 = dArr[i11];
                        byte b11 = bArrCopyOf[aVar.f39996c + 9];
                        i12 = (b11 & 96) >> 5;
                        i13 = b11 & 31;
                        if (i12 != i13) {
                            d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                        }
                        j10 = (long) (1000000.0d / d10);
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                return Pair.create(c1276uK, Long.valueOf(j10));
            }
            f10 = i16 * 16;
            i10 = i15 * 9;
        }
        f11 = f10 / i10;
        C1276u c1276uK2 = new C1276u.b().a0(str).o0("video/mpeg2").v0(i15).Y(i16).k0(f11).b0(Collections.singletonList(bArrCopyOf)).K();
        i11 = (bArrCopyOf[7] & 15) - 1;
        if (i11 >= 0) {
            dArr = f39976q;
            if (i11 < dArr.length) {
                d10 = dArr[i11];
                byte b12 = bArrCopyOf[aVar.f39996c + 9];
                i12 = (b12 & 96) >> 5;
                i13 = b12 & 31;
                if (i12 != i13) {
                    d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                }
                j10 = (long) (1000000.0d / d10);
            } else {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        return Pair.create(c1276uK2, Long.valueOf(j10));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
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
    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        boolean z10;
        int i10;
        C1774a.j(this.f39978b);
        int iF = c10.f();
        int iG = c10.g();
        byte[] bArrE = c10.e();
        this.f39984h += (long) c10.a();
        this.f39978b.b(c10, c10.a());
        while (true) {
            int iC = d.c(bArrE, iF, iG, this.f39982f);
            if (iC == iG) {
                break;
            }
            int i11 = iC + 3;
            int i12 = c10.e()[i11] & 255;
            int i13 = iC - iF;
            if (!this.f39986j) {
                if (i13 > 0) {
                    this.f39983g.a(bArrE, iF, iC);
                }
                if (this.f39983g.b(i12, i13 < 0 ? -i13 : 0)) {
                    Pair<C1276u, Long> pairA = a(this.f39983g, (String) C1774a.f(this.f39977a));
                    this.f39978b.f((C1276u) pairA.first);
                    this.f39987k = ((Long) pairA.second).longValue();
                    this.f39986j = true;
                }
            }
            w wVar = this.f39981e;
            if (wVar != null) {
                if (i13 > 0) {
                    wVar.a(bArrE, iF, iC);
                    i10 = 0;
                } else {
                    i10 = -i13;
                }
                if (this.f39981e.b(i10)) {
                    w wVar2 = this.f39981e;
                    ((C) S.l(this.f39980d)).S(this.f39981e.f40173d, d.r(wVar2.f40173d, wVar2.f40174e));
                    ((M) S.l(this.f39979c)).a(this.f39990n, this.f39980d);
                }
                if (i12 == 178 && c10.e()[iC + 2] == 1) {
                    this.f39981e.e(i12);
                }
            }
            if (i12 == 0 || i12 == 179) {
                int i14 = iG - iC;
                if (this.f39992p && this.f39986j) {
                    long j10 = this.f39990n;
                    if (j10 != -9223372036854775807L) {
                        this.f39978b.a(j10, this.f39991o ? 1 : 0, ((int) (this.f39984h - this.f39989m)) - i14, i14, null);
                    }
                }
                if (!this.f39985i || this.f39992p) {
                    this.f39989m = this.f39984h - ((long) i14);
                    long j11 = this.f39988l;
                    if (j11 == -9223372036854775807L) {
                        long j12 = this.f39990n;
                        j11 = j12 != -9223372036854775807L ? j12 + this.f39987k : -9223372036854775807L;
                    }
                    this.f39990n = j11;
                    this.f39991o = false;
                    this.f39988l = -9223372036854775807L;
                    z10 = true;
                    this.f39985i = true;
                } else {
                    z10 = true;
                }
                this.f39992p = i12 == 0 ? z10 : false;
            } else if (i12 == 184) {
                this.f39991o = true;
            }
            iF = i11;
        }
        if (!this.f39986j) {
            this.f39983g.a(bArrE, iF, iG);
        }
        w wVar3 = this.f39981e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        d.a(this.f39982f);
        this.f39983g.c();
        w wVar = this.f39981e;
        if (wVar != null) {
            wVar.d();
        }
        this.f39984h = 0L;
        this.f39985i = false;
        this.f39988l = -9223372036854775807L;
        this.f39990n = -9223372036854775807L;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f39977a = dVar.b();
        this.f39978b = rVar.e(dVar.c(), 2);
        M m10 = this.f39979c;
        if (m10 != null) {
            m10.b(rVar, dVar);
        }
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
    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
        C1774a.j(this.f39978b);
        if (z10) {
            boolean z11 = this.f39991o;
            this.f39978b.a(this.f39990n, z11 ? 1 : 0, (int) (this.f39984h - this.f39989m), 0, null);
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f39988l = j10;
    }

    n(M m10) {
        this.f39979c = m10;
        this.f39982f = new boolean[4];
        this.f39983g = new a(128);
        if (m10 != null) {
            this.f39981e = new w(178, 128);
            this.f39980d = new C();
        } else {
            this.f39981e = null;
            this.f39980d = null;
        }
        this.f39988l = -9223372036854775807L;
        this.f39990n = -9223372036854775807L;
    }
}
