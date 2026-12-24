package p101g1;

import Z0.P;
import android.net.Uri;
import java.io.File;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;
import p037c1.S;
import p085f1.C;
import p085f1.D;
import p085f1.G;
import p085f1.H;
import p085f1.InterfaceC2175f;
import p085f1.InterfaceC2176g;
import p085f1.l;
import p085f1.o;
import p085f1.t;

/* JADX INFO: compiled from: CacheDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p101g1.a f33697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2176g f33698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2176g f33699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2176g f33700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f33701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f33702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f33703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f33704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Uri f33705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private o f33706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private o f33707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC2176g f33708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f33709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f33710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f33711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i f33712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f33713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f33714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f33716t;

    /* JADX INFO: compiled from: CacheDataSource.java */
    public interface b {
    }

    /* JADX INFO: renamed from: g1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheDataSource.java */
    public static final class C0402c implements InterfaceC2176g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p101g1.a f33717a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC2175f.a f33719c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f33721e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private InterfaceC2176g.a f33722f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private P f33723g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f33724h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f33725i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC2176g.a f33718b = new t.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h f33720d = h.f33731a;

        private c c(InterfaceC2176g interfaceC2176g, int i10, int i11) {
            InterfaceC2175f interfaceC2175fA;
            p101g1.a aVar = (p101g1.a) C1774a.f(this.f33717a);
            if (this.f33721e || interfaceC2176g == null) {
                interfaceC2175fA = null;
            } else {
                InterfaceC2175f.a aVar2 = this.f33719c;
                interfaceC2175fA = aVar2 != null ? aVar2.a() : new p101g1.b.C0401b().b(aVar).a();
            }
            return new c(aVar, interfaceC2176g, this.f33718b.a(), interfaceC2175fA, this.f33720d, i10, this.f33723g, i11, null);
        }

        @Override // p085f1.InterfaceC2176g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a() {
            InterfaceC2176g.a aVar = this.f33722f;
            return c(aVar != null ? aVar.a() : null, this.f33725i, this.f33724h);
        }

        public C0402c d(p101g1.a aVar) {
            this.f33717a = aVar;
            return this;
        }

        public C0402c e(InterfaceC2176g.a aVar) {
            this.f33722f = aVar;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o() {
        InterfaceC2176g interfaceC2176g = this.f33708l;
        if (interfaceC2176g == null) {
            return;
        }
        try {
            interfaceC2176g.close();
        } finally {
            this.f33707k = null;
            this.f33708l = null;
            i iVar = this.f33712p;
            if (iVar != null) {
                this.f33697a.d(iVar);
                this.f33712p = null;
            }
        }
    }

    private static Uri p(p101g1.a aVar, String str, Uri uri) {
        Uri uriA = l.a(aVar.c(str));
        return uriA != null ? uriA : uri;
    }

    private void q(Throwable th) {
        if (s() || (th instanceof p101g1.a.C0400a)) {
            this.f33713q = true;
        }
    }

    private boolean r() {
        return this.f33708l == this.f33700d;
    }

    private boolean s() {
        return this.f33708l == this.f33698b;
    }

    private boolean t() {
        return !s();
    }

    private boolean u() {
        return this.f33708l == this.f33699c;
    }

    private void x(o oVar, boolean z10) throws InterruptedIOException {
        i iVarF;
        long jMin;
        o oVarA;
        InterfaceC2176g interfaceC2176g;
        String str = (String) S.l(oVar.f32416i);
        if (this.f33714r) {
            iVarF = null;
        } else if (this.f33702f) {
            try {
                iVarF = this.f33697a.f(str, this.f33710n, this.f33711o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            iVarF = this.f33697a.e(str, this.f33710n, this.f33711o);
        }
        if (iVarF == null) {
            interfaceC2176g = this.f33700d;
            oVarA = oVar.a().h(this.f33710n).g(this.f33711o).a();
        } else if (iVarF.f33735w) {
            Uri uriFromFile = Uri.fromFile((File) S.l(iVarF.f33736x));
            long j10 = iVarF.f33733u;
            long j11 = this.f33710n - j10;
            long jMin2 = iVarF.f33734v - j11;
            long j12 = this.f33711o;
            if (j12 != -1) {
                jMin2 = Math.min(jMin2, j12);
            }
            oVarA = oVar.a().i(uriFromFile).k(j10).h(j11).g(jMin2).a();
            interfaceC2176g = this.f33698b;
        } else {
            if (iVarF.e()) {
                jMin = this.f33711o;
            } else {
                jMin = iVarF.f33734v;
                long j13 = this.f33711o;
                if (j13 != -1) {
                    jMin = Math.min(jMin, j13);
                }
            }
            oVarA = oVar.a().h(this.f33710n).g(jMin).a();
            interfaceC2176g = this.f33699c;
            if (interfaceC2176g == null) {
                interfaceC2176g = this.f33700d;
                this.f33697a.d(iVarF);
                iVarF = null;
            }
        }
        this.f33716t = (this.f33714r || interfaceC2176g != this.f33700d) ? Long.MAX_VALUE : this.f33710n + 102400;
        if (z10) {
            C1774a.h(r());
            if (interfaceC2176g == this.f33700d) {
                return;
            }
            try {
                o();
            } catch (Throwable th) {
                if (!((i) S.l(iVarF)).d()) {
                    throw th;
                }
                this.f33697a.d(iVarF);
                throw th;
            }
        }
        if (iVarF != null && iVarF.d()) {
            this.f33712p = iVarF;
        }
        this.f33708l = interfaceC2176g;
        this.f33707k = oVarA;
        this.f33709m = 0L;
        long jA = interfaceC2176g.a(oVarA);
        m mVar = new m();
        if (oVarA.f32415h == -1 && jA != -1) {
            this.f33711o = jA;
            m.g(mVar, this.f33710n + jA);
        }
        if (t()) {
            Uri uriM = interfaceC2176g.m();
            this.f33705i = uriM;
            m.h(mVar, oVar.f32408a.equals(uriM) ? null : this.f33705i);
        }
        if (u()) {
            this.f33697a.g(str, mVar);
        }
    }

    private void y(String str) {
        this.f33711o = 0L;
        if (u()) {
            m mVar = new m();
            m.g(mVar, this.f33710n);
            this.f33697a.g(str, mVar);
        }
    }

    private int z(o oVar) {
        if (this.f33703g && this.f33713q) {
            return 0;
        }
        return (this.f33704h && oVar.f32415h == -1) ? 1 : -1;
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) {
        try {
            String strB = this.f33701e.b(oVar);
            o oVarA = oVar.a().f(strB).a();
            this.f33706j = oVarA;
            this.f33705i = p(this.f33697a, strB, oVarA.f32408a);
            this.f33710n = oVar.f32414g;
            int iZ = z(oVar);
            boolean z10 = iZ != -1;
            this.f33714r = z10;
            if (z10) {
                w(iZ);
            }
            if (this.f33714r) {
                this.f33711o = -1L;
            } else {
                long jB = l.b(this.f33697a.c(strB));
                this.f33711o = jB;
                if (jB != -1) {
                    long j10 = jB - oVar.f32414g;
                    this.f33711o = j10;
                    if (j10 < 0) {
                        throw new l(2008);
                    }
                }
            }
            long jMin = oVar.f32415h;
            if (jMin != -1) {
                long j11 = this.f33711o;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f33711o = jMin;
            }
            long j12 = this.f33711o;
            if (j12 > 0 || j12 == -1) {
                x(oVarA, false);
            }
            long j13 = oVar.f32415h;
            return j13 != -1 ? j13 : this.f33711o;
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        this.f33706j = null;
        this.f33705i = null;
        this.f33710n = 0L;
        v();
        try {
            o();
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        return t() ? this.f33700d.h() : Collections.emptyMap();
    }

    @Override // p085f1.InterfaceC2176g
    public void k(H h10) {
        C1774a.f(h10);
        this.f33698b.k(h10);
        this.f33700d.k(h10);
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f33705i;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:9:0x0021, B:11:0x0029, B:14:0x0030, B:16:0x0044, B:18:0x004a, B:19:0x0050, B:21:0x0061, B:22:0x0065, B:24:0x006b, B:26:0x0071, B:28:0x0077, B:29:0x0083, B:35:0x0091), top: B:39:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        long j10;
        if (i11 == 0) {
            return 0;
        }
        if (this.f33711o == 0) {
            return -1;
        }
        o oVar = (o) C1774a.f(this.f33706j);
        o oVar2 = (o) C1774a.f(this.f33707k);
        try {
            if (this.f33710n >= this.f33716t) {
                x(oVar, true);
            }
            int i12 = ((InterfaceC2176g) C1774a.f(this.f33708l)).read(bArr, i10, i11);
            if (i12 != -1) {
                if (s()) {
                    this.f33715s += (long) i12;
                }
                long j11 = i12;
                this.f33710n += j11;
                this.f33709m += j11;
                long j12 = this.f33711o;
                if (j12 != -1) {
                    this.f33711o = j12 - j11;
                }
            } else {
                if (!t()) {
                    j10 = this.f33711o;
                    if (j10 <= 0) {
                        if (j10 == -1) {
                        }
                    }
                    o();
                    x(oVar, false);
                    return read(bArr, i10, i11);
                }
                long j13 = oVar2.f32415h;
                if (j13 != -1 && this.f33709m >= j13) {
                    j10 = this.f33711o;
                    if (j10 <= 0) {
                        if (j10 == -1) {
                        }
                    }
                    o();
                    x(oVar, false);
                    return read(bArr, i10, i11);
                }
                y((String) S.l(oVar.f32416i));
            }
            return i12;
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    private c(p101g1.a aVar, InterfaceC2176g interfaceC2176g, InterfaceC2176g interfaceC2176g2, InterfaceC2175f interfaceC2175f, h hVar, int i10, P p10, int i11, b bVar) {
        this.f33697a = aVar;
        this.f33698b = interfaceC2176g2;
        this.f33701e = hVar == null ? h.f33731a : hVar;
        this.f33702f = (i10 & 1) != 0;
        this.f33703g = (i10 & 2) != 0;
        this.f33704h = (i10 & 4) != 0;
        if (interfaceC2176g == null) {
            this.f33700d = C.f32346a;
            this.f33699c = null;
        } else {
            interfaceC2176g = p10 != null ? new D(interfaceC2176g, p10, i11) : interfaceC2176g;
            this.f33700d = interfaceC2176g;
            this.f33699c = interfaceC2175f != null ? new G(interfaceC2176g, interfaceC2175f) : null;
        }
    }

    private void v() {
    }

    private void w(int i10) {
    }
}
