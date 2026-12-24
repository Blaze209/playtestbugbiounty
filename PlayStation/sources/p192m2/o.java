package p192m2;

import G1.O;
import Z0.C1276u;
import java.util.Arrays;
import java.util.Collections;
import p037c1.B;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;
import p053d1.d;

/* JADX INFO: compiled from: H263Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC2985m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f39998l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M f39999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f40000b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f40003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f40004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f40005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f40006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f40007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f40008j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f40001c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f40002d = new a(128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f40009k = -9223372036854775807L;

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f40010f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f40011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f40012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f40013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f40014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f40015e;

        public a(int i10) {
            this.f40015e = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f40011a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f40015e;
                int length = bArr2.length;
                int i13 = this.f40013c;
                if (length < i13 + i12) {
                    this.f40015e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f40015e, this.f40013c, i12);
                this.f40013c += i12;
            }
        }

        public boolean b(int i10, int i11) {
            int i12 = this.f40012b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f40013c -= i11;
                                this.f40011a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            r.i("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f40014d = this.f40013c;
                            this.f40012b = 4;
                        }
                    } else if (i10 > 31) {
                        r.i("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f40012b = 3;
                    }
                } else if (i10 != 181) {
                    r.i("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f40012b = 2;
                }
            } else if (i10 == 176) {
                this.f40012b = 1;
                this.f40011a = true;
            }
            byte[] bArr = f40010f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f40011a = false;
            this.f40013c = 0;
            this.f40012b = 0;
        }
    }

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f40016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f40017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f40018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f40019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f40020e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f40021f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f40022g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f40023h;

        public b(O o10) {
            this.f40016a = o10;
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f40018c) {
                int i12 = this.f40021f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f40021f = i12 + (i11 - i10);
                } else {
                    this.f40019d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f40018c = false;
                }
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
        public void b(long j10, int i10, boolean z10) {
            C1774a.h(this.f40023h != -9223372036854775807L);
            if (this.f40020e == 182 && z10 && this.f40017b) {
                this.f40016a.a(this.f40023h, this.f40019d ? 1 : 0, (int) (j10 - this.f40022g), i10, null);
            }
            if (this.f40020e != 179) {
                this.f40022g = j10;
            }
        }

        public void c(int i10, long j10) {
            this.f40020e = i10;
            this.f40019d = false;
            this.f40017b = i10 == 182 || i10 == 179;
            this.f40018c = i10 == 182;
            this.f40021f = 0;
            this.f40023h = j10;
        }

        public void d() {
            this.f40017b = false;
            this.f40018c = false;
            this.f40019d = false;
            this.f40020e = -1;
        }
    }

    o(M m10) {
        this.f39999a = m10;
        if (m10 != null) {
            this.f40003e = new w(178, 128);
            this.f40000b = new C();
        } else {
            this.f40003e = null;
            this.f40000b = null;
        }
    }

    private static C1276u a(a aVar, int i10, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f40015e, aVar.f40013c);
        B b10 = new B(bArrCopyOf);
        b10.s(i10);
        b10.s(4);
        b10.q();
        b10.r(8);
        if (b10.g()) {
            b10.r(4);
            b10.r(3);
        }
        int iH = b10.h(4);
        float f10 = 1.0f;
        if (iH == 15) {
            int iH2 = b10.h(8);
            int iH3 = b10.h(8);
            if (iH3 == 0) {
                r.i("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iH2 / iH3;
            }
        } else {
            float[] fArr = f39998l;
            if (iH < fArr.length) {
                f10 = fArr[iH];
            } else {
                r.i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (b10.g()) {
            b10.r(2);
            b10.r(1);
            if (b10.g()) {
                b10.r(15);
                b10.q();
                b10.r(15);
                b10.q();
                b10.r(15);
                b10.q();
                b10.r(3);
                b10.r(11);
                b10.q();
                b10.r(15);
                b10.q();
            }
        }
        if (b10.h(2) != 0) {
            r.i("H263Reader", "Unhandled video object layer shape");
        }
        b10.q();
        int iH4 = b10.h(16);
        b10.q();
        if (b10.g()) {
            if (iH4 == 0) {
                r.i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iH4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                b10.r(i11);
            }
        }
        b10.q();
        int iH5 = b10.h(13);
        b10.q();
        int iH6 = b10.h(13);
        b10.q();
        b10.q();
        return new C1276u.b().a0(str).o0("video/mp4v-es").v0(iH5).Y(iH6).k0(f10).b0(Collections.singletonList(bArrCopyOf)).K();
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) {
        C1774a.j(this.f40004f);
        C1774a.j(this.f40007i);
        int iF = c10.f();
        int iG = c10.g();
        byte[] bArrE = c10.e();
        this.f40005g += (long) c10.a();
        this.f40007i.b(c10, c10.a());
        while (true) {
            int iC = d.c(bArrE, iF, iG, this.f40001c);
            if (iC == iG) {
                break;
            }
            int i10 = iC + 3;
            int i11 = c10.e()[i10] & 255;
            int i12 = iC - iF;
            int i13 = 0;
            if (!this.f40008j) {
                if (i12 > 0) {
                    this.f40002d.a(bArrE, iF, iC);
                }
                if (this.f40002d.b(i11, i12 < 0 ? -i12 : 0)) {
                    O o10 = this.f40007i;
                    a aVar = this.f40002d;
                    o10.f(a(aVar, aVar.f40014d, (String) C1774a.f(this.f40006h)));
                    this.f40008j = true;
                }
            }
            this.f40004f.a(bArrE, iF, iC);
            w wVar = this.f40003e;
            if (wVar != null) {
                if (i12 > 0) {
                    wVar.a(bArrE, iF, iC);
                } else {
                    i13 = -i12;
                }
                if (this.f40003e.b(i13)) {
                    w wVar2 = this.f40003e;
                    ((C) S.l(this.f40000b)).S(this.f40003e.f40173d, d.r(wVar2.f40173d, wVar2.f40174e));
                    ((M) S.l(this.f39999a)).a(this.f40009k, this.f40000b);
                }
                if (i11 == 178 && c10.e()[iC + 2] == 1) {
                    this.f40003e.e(i11);
                }
            }
            int i14 = iG - iC;
            this.f40004f.b(this.f40005g - ((long) i14), i14, this.f40008j);
            this.f40004f.c(i11, this.f40009k);
            iF = i10;
        }
        if (!this.f40008j) {
            this.f40002d.a(bArrE, iF, iG);
        }
        this.f40004f.a(bArrE, iF, iG);
        w wVar3 = this.f40003e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        d.a(this.f40001c);
        this.f40002d.c();
        b bVar = this.f40004f;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f40003e;
        if (wVar != null) {
            wVar.d();
        }
        this.f40005g = 0L;
        this.f40009k = -9223372036854775807L;
    }

    @Override // p192m2.InterfaceC2985m
    public void d(G1.r rVar, K.d dVar) {
        dVar.a();
        this.f40006h = dVar.b();
        O oE = rVar.e(dVar.c(), 2);
        this.f40007i = oE;
        this.f40004f = new b(oE);
        M m10 = this.f39999a;
        if (m10 != null) {
            m10.b(rVar, dVar);
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
        C1774a.j(this.f40004f);
        if (z10) {
            this.f40004f.b(this.f40005g, 0, this.f40008j);
            this.f40004f.d();
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f40009k = j10;
    }
}
