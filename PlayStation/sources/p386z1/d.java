package p386z1;

import G1.C0706g;
import G1.C0712m;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.O;
import G1.r;
import Y1.e;
import Z0.C1276u;
import Z0.InterfaceC1267k;
import android.util.SparseArray;
import com.reactnativecommunity.clipboard.ClipboardModule;
import java.util.List;
import java.util.Objects;
import p005a2.h;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p054d2.g;
import p054d2.n;
import p054d2.s;
import p161k1.B1;

/* JADX INFO: compiled from: BundledChunkExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements r, f {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final b f50384C = new b();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final I f50385D = new I();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private J f50386A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C1276u[] f50387B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0715p f50388q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f50389u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1276u f50390v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final SparseArray<a> f50391w = new SparseArray<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f50392x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private f.b f50393y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f50394z;

    /* JADX INFO: compiled from: BundledChunkExtractor.java */
    private static final class a implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f50395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f50396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C1276u f50397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C0712m f50398d = new C0712m();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C1276u f50399e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private O f50400f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f50401g;

        public a(int i10, int i11, C1276u c1276u) {
            this.f50395a = i10;
            this.f50396b = i11;
            this.f50397c = c1276u;
        }

        @Override // G1.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            long j11 = this.f50401g;
            if (j11 != -9223372036854775807L && j10 >= j11) {
                this.f50400f = this.f50398d;
            }
            ((O) S.l(this.f50400f)).a(j10, i10, i11, i12, aVar);
        }

        @Override // G1.O
        public void c(C c10, int i10, int i11) {
            ((O) S.l(this.f50400f)).b(c10, i10);
        }

        @Override // G1.O
        public int e(InterfaceC1267k interfaceC1267k, int i10, boolean z10, int i11) {
            return ((O) S.l(this.f50400f)).d(interfaceC1267k, i10, z10);
        }

        @Override // G1.O
        public void f(C1276u c1276u) {
            C1276u c1276u2 = this.f50397c;
            if (c1276u2 != null) {
                c1276u = c1276u.l(c1276u2);
            }
            this.f50399e = c1276u;
            ((O) S.l(this.f50400f)).f(this.f50399e);
        }

        public void g(f.b bVar, long j10) {
            if (bVar == null) {
                this.f50400f = this.f50398d;
                return;
            }
            this.f50401g = j10;
            O oE = bVar.e(this.f50395a, this.f50396b);
            this.f50400f = oE;
            C1276u c1276u = this.f50399e;
            if (c1276u != null) {
                oE.f(c1276u);
            }
        }
    }

    /* JADX INFO: compiled from: BundledChunkExtractor.java */
    public static final class b implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d2.r.a f50402a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f50403b;

        @Override // z1.f.a
        public C1276u c(C1276u c1276u) {
            String str;
            if (!this.f50403b || !this.f50402a.b(c1276u)) {
                return c1276u;
            }
            C1276u.b bVarS = c1276u.a().o0("application/x-media3-cues").S(this.f50402a.c(c1276u));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c1276u.f12337n);
            if (c1276u.f12333j != null) {
                str = " " + c1276u.f12333j;
            } else {
                str = "";
            }
            sb2.append(str);
            return bVarS.O(sb2.toString()).s0(Long.MAX_VALUE).K();
        }

        @Override // z1.f.a
        public f d(int i10, C1276u c1276u, boolean z10, List<C1276u> list, O o10, B1 b10) {
            InterfaceC0715p hVar;
            String str = c1276u.f12336m;
            if (!Z0.I.r(str)) {
                if (Z0.I.q(str)) {
                    hVar = new e(this.f50402a, this.f50403b ? 1 : 3);
                } else if (Objects.equals(str, ClipboardModule.MIMETYPE_JPEG)) {
                    hVar = new O1.a(1);
                } else if (Objects.equals(str, ClipboardModule.MIMETYPE_PNG)) {
                    hVar = new p038c2.a();
                } else {
                    int i11 = z10 ? 4 : 0;
                    if (!this.f50403b) {
                        i11 |= 32;
                    }
                    hVar = new h(this.f50402a, i11, null, null, list, o10);
                }
            } else {
                if (!this.f50403b) {
                    return null;
                }
                hVar = new n(this.f50402a.a(c1276u), c1276u);
            }
            if (this.f50403b && !Z0.I.r(str) && !(hVar.d() instanceof h) && !(hVar.d() instanceof e)) {
                hVar = new s(hVar, this.f50402a);
            }
            return new d(hVar, i10, c1276u);
        }

        @Override // z1.f.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b b(boolean z10) {
            this.f50403b = z10;
            return this;
        }

        @Override // z1.f.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b a(d2.r.a aVar) {
            this.f50402a = (d2.r.a) C1774a.f(aVar);
            return this;
        }
    }

    public d(InterfaceC0715p interfaceC0715p, int i10, C1276u c1276u) {
        this.f50388q = interfaceC0715p;
        this.f50389u = i10;
        this.f50390v = c1276u;
    }

    @Override // p386z1.f
    public boolean a(InterfaceC0716q interfaceC0716q) {
        int iG = this.f50388q.g(interfaceC0716q, f50385D);
        C1774a.h(iG != 1);
        return iG == 0;
    }

    @Override // p386z1.f
    public C1276u[] b() {
        return this.f50387B;
    }

    @Override // p386z1.f
    public void c(f.b bVar, long j10, long j11) {
        this.f50393y = bVar;
        this.f50394z = j11;
        if (!this.f50392x) {
            this.f50388q.b(this);
            if (j10 != -9223372036854775807L) {
                this.f50388q.c(0L, j10);
            }
            this.f50392x = true;
            return;
        }
        InterfaceC0715p interfaceC0715p = this.f50388q;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        interfaceC0715p.c(0L, j10);
        for (int i10 = 0; i10 < this.f50391w.size(); i10++) {
            this.f50391w.valueAt(i10).g(bVar, j11);
        }
    }

    @Override // p386z1.f
    public C0706g d() {
        J j10 = this.f50386A;
        if (j10 instanceof C0706g) {
            return (C0706g) j10;
        }
        return null;
    }

    @Override // G1.r
    public O e(int i10, int i11) {
        a aVar = this.f50391w.get(i10);
        if (aVar == null) {
            C1774a.h(this.f50387B == null);
            aVar = new a(i10, i11, i11 == this.f50389u ? this.f50390v : null);
            aVar.g(this.f50393y, this.f50394z);
            this.f50391w.put(i10, aVar);
        }
        return aVar;
    }

    @Override // G1.r
    public void g() {
        C1276u[] c1276uArr = new C1276u[this.f50391w.size()];
        for (int i10 = 0; i10 < this.f50391w.size(); i10++) {
            c1276uArr[i10] = (C1276u) C1774a.j(this.f50391w.valueAt(i10).f50399e);
        }
        this.f50387B = c1276uArr;
    }

    @Override // G1.r
    public void o(J j10) {
        this.f50386A = j10;
    }

    @Override // p386z1.f
    public void release() {
        this.f50388q.release();
    }
}
