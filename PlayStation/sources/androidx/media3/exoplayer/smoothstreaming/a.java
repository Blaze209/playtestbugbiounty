package androidx.media3.exoplayer.smoothstreaming;

import B1.E;
import B1.z;
import C1.e;
import C1.k;
import C1.m;
import T8.AbstractC1093y;
import Z0.C1276u;
import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.exoplayer.X;
import java.io.IOException;
import java.util.List;
import p005a2.h;
import p005a2.s;
import p005a2.t;
import p037c1.C1774a;
import p037c1.K;
import p054d2.g;
import p054d2.r;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.o;
import p146j1.w;
import p356x1.C3262b;
import p386z1.f;
import p386z1.j;
import p386z1.n;

/* JADX INFO: compiled from: DefaultSsChunkSource.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements androidx.media3.exoplayer.smoothstreaming.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f18147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f[] f18149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2176g f18150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f18151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private z f18152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p341w1.a f18153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IOException f18155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f18156j = -9223372036854775807L;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.smoothstreaming.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSsChunkSource.java */
    public static final class C0234a implements androidx.media3.exoplayer.smoothstreaming.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2176g.a f18157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r.a f18158b = new g();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f18159c;

        public C0234a(InterfaceC2176g.a aVar) {
            this.f18157a = aVar;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public C1276u c(C1276u c1276u) {
            String str;
            if (!this.f18159c || !this.f18158b.b(c1276u)) {
                return c1276u;
            }
            C1276u.b bVarS = c1276u.a().o0("application/x-media3-cues").S(this.f18158b.c(c1276u));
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

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public androidx.media3.exoplayer.smoothstreaming.b d(m mVar, p341w1.a aVar, int i10, z zVar, H h10, e eVar) {
            InterfaceC2176g interfaceC2176gA = this.f18157a.a();
            if (h10 != null) {
                interfaceC2176gA.k(h10);
            }
            return new a(mVar, aVar, i10, zVar, interfaceC2176gA, eVar, this.f18158b, this.f18159c);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0234a b(boolean z10) {
            this.f18159c = z10;
            return this;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C0234a a(r.a aVar) {
            this.f18158b = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: DefaultSsChunkSource.java */
    private static final class b extends p386z1.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final w1.a.b f18160e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18161f;

        public b(w1.a.b bVar, int i10, int i11) {
            super(i11, bVar.f47966k - 1);
            this.f18160e = bVar;
            this.f18161f = i10;
        }

        @Override // p386z1.n
        public long a() {
            c();
            return this.f18160e.e((int) d());
        }

        @Override // p386z1.n
        public long b() {
            return a() + this.f18160e.c((int) d());
        }
    }

    public a(m mVar, p341w1.a aVar, int i10, z zVar, InterfaceC2176g interfaceC2176g, e eVar, r.a aVar2, boolean z10) {
        this.f18147a = mVar;
        this.f18153g = aVar;
        this.f18148b = i10;
        this.f18152f = zVar;
        this.f18150d = interfaceC2176g;
        this.f18151e = eVar;
        w1.a.b bVar = aVar.f47950f[i10];
        this.f18149c = new f[zVar.length()];
        for (int i11 = 0; i11 < this.f18149c.length; i11++) {
            int i12 = zVar.i(i11);
            C1276u c1276u = bVar.f47965j[i12];
            t[] tVarArr = c1276u.f12341r != null ? ((p341w1.a.C0562a) C1774a.f(aVar.f47949e)).f47955c : null;
            int i13 = bVar.f47956a;
            this.f18149c[i11] = new p386z1.d(new h(aVar2, !z10 ? 35 : 3, null, new s(i12, i13, bVar.f47958c, -9223372036854775807L, aVar.f47951g, c1276u, 0, tVarArr, i13 == 2 ? 4 : 0, null, null), AbstractC1093y.z(), null), bVar.f47956a, c1276u);
        }
    }

    private static p386z1.m k(C1276u c1276u, InterfaceC2176g interfaceC2176g, Uri uri, int i10, long j10, long j11, long j12, int i11, Object obj, f fVar, C1.f.C0018f c0018f) {
        o oVarA = new o.b().i(uri).a();
        if (c0018f != null) {
            oVarA = c0018f.a().a(oVarA);
        }
        return new j(interfaceC2176g, oVarA, c1276u, i11, obj, j10, j11, j12, -9223372036854775807L, i10, 1, j10, fVar);
    }

    private long l(long j10) {
        p341w1.a aVar = this.f18153g;
        if (!aVar.f47948d) {
            return -9223372036854775807L;
        }
        w1.a.b bVar = aVar.f47950f[this.f18148b];
        int i10 = bVar.f47966k - 1;
        return (bVar.e(i10) + bVar.c(i10)) - j10;
    }

    @Override // p386z1.i
    public void a() throws IOException {
        IOException iOException = this.f18155i;
        if (iOException != null) {
            throw iOException;
        }
        this.f18147a.a();
    }

    @Override // p386z1.i
    public long b(long j10, w wVar) {
        w1.a.b bVar = this.f18153g.f47950f[this.f18148b];
        int iD = bVar.d(j10);
        long jE = bVar.e(iD);
        return wVar.a(j10, jE, (jE >= j10 || iD >= bVar.f47966k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void c(z zVar) {
        this.f18152f = zVar;
    }

    @Override // p386z1.i
    public boolean d(p386z1.e eVar, boolean z10, k.c cVar, k kVar) {
        k.b bVarB = kVar.b(E.c(this.f18152f), cVar);
        if (z10 && bVarB != null && bVarB.f1218a == 2) {
            z zVar = this.f18152f;
            if (zVar.o(zVar.d(eVar.f50407d), bVarB.f1219b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p386z1.i
    public final void f(X x10, long j10, List<? extends p386z1.m> list, p386z1.g gVar) {
        int iG;
        C1.f.C0018f c0018fG;
        if (this.f18155i != null) {
            return;
        }
        p341w1.a aVar = this.f18153g;
        w1.a.b bVar = aVar.f47950f[this.f18148b];
        if (bVar.f47966k == 0) {
            gVar.f50414b = !aVar.f47948d;
            return;
        }
        if (list.isEmpty()) {
            iG = bVar.d(j10);
        } else {
            iG = (int) (list.get(list.size() - 1).g() - ((long) this.f18154h));
            if (iG < 0) {
                this.f18155i = new C3262b();
                return;
            }
        }
        if (iG >= bVar.f47966k) {
            gVar.f50414b = !this.f18153g.f47948d;
            return;
        }
        long j11 = x10.f17518a;
        long j12 = j10 - j11;
        long jL = l(j11);
        int length = this.f18152f.length();
        n[] nVarArr = new n[length];
        for (int i10 = 0; i10 < length; i10++) {
            nVarArr[i10] = new b(bVar, this.f18152f.i(i10), iG);
        }
        this.f18152f.c(j11, j12, jL, list, nVarArr);
        long jE = bVar.e(iG);
        long jC = jE + bVar.c(iG);
        long j13 = list.isEmpty() ? j10 : -9223372036854775807L;
        int i11 = iG + this.f18154h;
        int iF = this.f18152f.f();
        f fVar = this.f18149c[iF];
        int i12 = this.f18152f.i(iF);
        Uri uriA = bVar.a(i12, iG);
        if (this.f18151e != null) {
            c0018fG = new C1.f.C0018f(this.f18151e, this.f18152f, Math.max(0L, j12), x10.f17519b, "s", this.f18153g.f47948d, x10.b(this.f18156j), list.isEmpty()).d(jC - jE).g(C1.f.C0018f.c(this.f18152f));
            int i13 = iG + 1;
            if (i13 < bVar.f47966k) {
                c0018fG.e(K.a(uriA, bVar.a(i12, i13)));
            }
        } else {
            c0018fG = null;
        }
        C1.f.C0018f c0018f = c0018fG;
        this.f18156j = SystemClock.elapsedRealtime();
        gVar.f50413a = k(this.f18152f.m(), this.f18150d, uriA, i11, jE, jC, j13, this.f18152f.n(), this.f18152f.q(), fVar, c0018f);
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void h(p341w1.a aVar) {
        w1.a.b[] bVarArr = this.f18153g.f47950f;
        int i10 = this.f18148b;
        w1.a.b bVar = bVarArr[i10];
        int i11 = bVar.f47966k;
        w1.a.b bVar2 = aVar.f47950f[i10];
        if (i11 == 0 || bVar2.f47966k == 0) {
            this.f18154h += i11;
        } else {
            int i12 = i11 - 1;
            long jE = bVar.e(i12) + bVar.c(i12);
            long jE2 = bVar2.e(0);
            if (jE <= jE2) {
                this.f18154h += i11;
            } else {
                this.f18154h += bVar.d(jE2);
            }
        }
        this.f18153g = aVar;
    }

    @Override // p386z1.i
    public boolean i(long j10, p386z1.e eVar, List<? extends p386z1.m> list) {
        if (this.f18155i != null) {
            return false;
        }
        return this.f18152f.k(j10, eVar, list);
    }

    @Override // p386z1.i
    public int j(long j10, List<? extends p386z1.m> list) {
        return (this.f18155i != null || this.f18152f.length() < 2) ? list.size() : this.f18152f.j(j10, list);
    }

    @Override // p386z1.i
    public void release() {
        for (f fVar : this.f18149c) {
            fVar.release();
        }
    }

    @Override // p386z1.i
    public void g(p386z1.e eVar) {
    }
}
