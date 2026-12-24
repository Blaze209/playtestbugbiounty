package p251q1;

import C1.k;
import C1.l;
import C1.n;
import T8.D;
import Z0.J;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p037c1.C1774a;
import p037c1.S;
import p085f1.InterfaceC2176g;
import p085f1.y;
import p236p1.d;
import p356x1.B;
import p356x1.C3284y;
import p356x1.K;

/* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements k, l.b<n<h>> {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final k.a f44606I = new k.a() { // from class: q1.b
        @Override // q1.k.a
        public final k a(d dVar, k kVar, j jVar) {
            return new c(dVar, kVar, jVar);
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private l f44607A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Handler f44608B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private k.e f44609C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private g f44610D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Uri f44611E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private f f44612F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f44613G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f44614H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f44615q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final j f44616u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final k f44617v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final HashMap<Uri, C0494c> f44618w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArrayList<k.b> f44619x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double f44620y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private K.a f44621z;

    /* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
    private class b implements k.b {
        private b() {
        }

        @Override // q1.k.b
        public void a() {
            c.this.f44619x.remove(this);
        }

        @Override // q1.k.b
        public boolean e(Uri uri, k.c cVar, boolean z10) {
            C0494c c0494c;
            if (c.this.f44612F == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<g.b> list = ((g) S.l(c.this.f44610D)).f44683e;
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    C0494c c0494c2 = (C0494c) c.this.f44618w.get(list.get(i11).f44696a);
                    if (c0494c2 != null && jElapsedRealtime < c0494c2.f44623A) {
                        i10++;
                    }
                }
                k.b bVarB = c.this.f44617v.b(new k.a(1, 0, c.this.f44610D.f44683e.size(), i10), cVar);
                if (bVarB != null && bVarB.f1218a == 2 && (c0494c = (C0494c) c.this.f44618w.get(uri)) != null) {
                    c0494c.h(bVarB.f1219b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
    final class C0494c implements l.b<n<h>> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private long f44623A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private boolean f44624B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private IOException f44625C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private boolean f44626D;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Uri f44628q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final l f44629u = new l("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final InterfaceC2176g f44630v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private f f44631w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private long f44632x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private long f44633y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private long f44634z;

        public C0494c(Uri uri) {
            this.f44628q = uri;
            this.f44630v = c.this.f44615q.a(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long j10) {
            this.f44623A = SystemClock.elapsedRealtime() + j10;
            return this.f44628q.equals(c.this.f44611E) && !c.this.N();
        }

        private Uri i() {
            f fVar = this.f44631w;
            if (fVar != null) {
                f.C0495f c0495f = fVar.f44657v;
                if (c0495f.f44676a != -9223372036854775807L || c0495f.f44680e) {
                    Uri.Builder builderBuildUpon = this.f44628q.buildUpon();
                    f fVar2 = this.f44631w;
                    if (fVar2.f44657v.f44680e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fVar2.f44646k + ((long) fVar2.f44653r.size())));
                        f fVar3 = this.f44631w;
                        if (fVar3.f44649n != -9223372036854775807L) {
                            List<f.b> list = fVar3.f44654s;
                            int size = list.size();
                            if (!list.isEmpty() && ((f.b) D.d(list)).f44659F) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    f.C0495f c0495f2 = this.f44631w.f44657v;
                    if (c0495f2.f44676a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", c0495f2.f44677b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f44628q;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(Uri uri) {
            this.f44624B = false;
            r(uri);
        }

        private void r(Uri uri) {
            n nVar = new n(this.f44630v, uri, 4, c.this.f44616u.a(c.this.f44610D, this.f44631w));
            c.this.f44621z.y(new C3284y(nVar.f1244a, nVar.f1245b, this.f44629u.n(nVar, this, c.this.f44617v.d(nVar.f1246c))), nVar.f1246c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(final Uri uri) {
            this.f44623A = 0L;
            if (this.f44624B || this.f44629u.j() || this.f44629u.i()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f44634z) {
                r(uri);
            } else {
                this.f44624B = true;
                c.this.f44608B.postDelayed(new Runnable() { // from class: q1.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f44635q.n(uri);
                    }
                }, this.f44634z - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(f fVar, C3284y c3284y) {
            boolean z10;
            long j10;
            f fVar2 = this.f44631w;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f44632x = jElapsedRealtime;
            f fVarH = c.this.H(fVar2, fVar);
            this.f44631w = fVarH;
            IOException dVar = null;
            if (fVarH != fVar2) {
                this.f44625C = null;
                this.f44633y = jElapsedRealtime;
                c.this.T(this.f44628q, fVarH);
            } else if (!fVarH.f44650o) {
                long size = fVar.f44646k + ((long) fVar.f44653r.size());
                f fVar3 = this.f44631w;
                if (size < fVar3.f44646k) {
                    dVar = new k.c(this.f44628q);
                    z10 = true;
                } else {
                    z10 = false;
                    if (jElapsedRealtime - this.f44633y > S.M1(fVar3.f44648m) * c.this.f44620y) {
                        dVar = new k.d(this.f44628q);
                    }
                }
                if (dVar != null) {
                    this.f44625C = dVar;
                    c.this.P(this.f44628q, new k.c(c3284y, new B(4), dVar, 1), z10);
                }
            }
            f fVar4 = this.f44631w;
            if (fVar4.f44657v.f44680e) {
                j10 = 0;
            } else {
                j10 = fVar4 != fVar2 ? fVar4.f44648m : fVar4.f44648m / 2;
            }
            this.f44634z = (jElapsedRealtime + S.M1(j10)) - c3284y.f49181f;
            if (this.f44631w.f44650o) {
                return;
            }
            if (this.f44628q.equals(c.this.f44611E) || this.f44626D) {
                s(i());
            }
        }

        public f k() {
            return this.f44631w;
        }

        public boolean l() {
            return this.f44626D;
        }

        public boolean m() {
            int i10;
            if (this.f44631w == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, S.M1(this.f44631w.f44656u));
            f fVar = this.f44631w;
            return fVar.f44650o || (i10 = fVar.f44639d) == 2 || i10 == 1 || this.f44632x + jMax > jElapsedRealtime;
        }

        public void o(boolean z10) {
            s(z10 ? i() : this.f44628q);
        }

        public void t() throws IOException {
            this.f44629u.a();
            IOException iOException = this.f44625C;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void j(n<h> nVar, long j10, long j11, boolean z10) {
            C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
            c.this.f44617v.c(nVar.f1244a);
            c.this.f44621z.p(c3284y, 4);
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public void q(n<h> nVar, long j10, long j11) {
            h hVarE = nVar.e();
            C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
            if (hVarE instanceof f) {
                x((f) hVarE, c3284y);
                c.this.f44621z.s(c3284y, 4);
            } else {
                this.f44625C = J.c("Loaded playlist has unexpected type.", null);
                c.this.f44621z.w(c3284y, 4, this.f44625C, true);
            }
            c.this.f44617v.c(nVar.f1244a);
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public l.c p(n<h> nVar, long j10, long j11, IOException iOException, int i10) {
            l.c cVarH;
            C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
            boolean z10 = iOException instanceof i.a;
            if ((nVar.f().getQueryParameter("_HLS_msn") != null) || z10) {
                int i11 = iOException instanceof y ? ((y) iOException).f32477w : Integer.MAX_VALUE;
                if (z10 || i11 == 400 || i11 == 503) {
                    this.f44634z = SystemClock.elapsedRealtime();
                    o(false);
                    ((K.a) S.l(c.this.f44621z)).w(c3284y, nVar.f1246c, iOException, true);
                    return l.f1226f;
                }
            }
            k.c cVar = new k.c(c3284y, new B(nVar.f1246c), iOException, i10);
            if (c.this.P(this.f44628q, cVar, false)) {
                long jA = c.this.f44617v.a(cVar);
                cVarH = jA != -9223372036854775807L ? l.h(false, jA) : l.f1227g;
            } else {
                cVarH = l.f1226f;
            }
            boolean zC = cVarH.c();
            c.this.f44621z.w(c3284y, nVar.f1246c, iOException, !zC);
            if (!zC) {
                c.this.f44617v.c(nVar.f1244a);
            }
            return cVarH;
        }

        public void y() {
            this.f44629u.l();
        }

        public void z(boolean z10) {
            this.f44626D = z10;
        }
    }

    public c(d dVar, k kVar, j jVar) {
        this(dVar, kVar, jVar, 3.5d);
    }

    private void F(List<Uri> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Uri uri = list.get(i10);
            this.f44618w.put(uri, new C0494c(uri));
        }
    }

    private static f.d G(f fVar, f fVar2) {
        int i10 = (int) (fVar2.f44646k - fVar.f44646k);
        List<f.d> list = fVar.f44653r;
        if (i10 < list.size()) {
            return list.get(i10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f H(f fVar, f fVar2) {
        if (fVar2.f(fVar)) {
            return fVar2.c(J(fVar, fVar2), I(fVar, fVar2));
        }
        return fVar2.f44650o ? fVar.d() : fVar;
    }

    private int I(f fVar, f fVar2) {
        f.d dVarG;
        if (fVar2.f44644i) {
            return fVar2.f44645j;
        }
        f fVar3 = this.f44612F;
        int i10 = fVar3 != null ? fVar3.f44645j : 0;
        return (fVar == null || (dVarG = G(fVar, fVar2)) == null) ? i10 : (fVar.f44645j + dVarG.f44672w) - fVar2.f44653r.get(0).f44672w;
    }

    private long J(f fVar, f fVar2) {
        if (fVar2.f44651p) {
            return fVar2.f44643h;
        }
        f fVar3 = this.f44612F;
        long j10 = fVar3 != null ? fVar3.f44643h : 0L;
        if (fVar == null) {
            return j10;
        }
        int size = fVar.f44653r.size();
        f.d dVarG = G(fVar, fVar2);
        if (dVarG != null) {
            return fVar.f44643h + dVarG.f44673x;
        }
        return ((long) size) == fVar2.f44646k - fVar.f44646k ? fVar.e() : j10;
    }

    private Uri K(Uri uri) {
        f.c cVar;
        f fVar = this.f44612F;
        if (fVar == null || !fVar.f44657v.f44680e || (cVar = fVar.f44655t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar.f44661b));
        int i10 = cVar.f44662c;
        if (i10 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return builderBuildUpon.build();
    }

    private boolean L(Uri uri) {
        List<g.b> list = this.f44610D.f44683e;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (uri.equals(list.get(i10).f44696a)) {
                return true;
            }
        }
        return false;
    }

    private void M(Uri uri) {
        C0494c c0494c = this.f44618w.get(uri);
        f fVarK = c0494c.k();
        if (c0494c.l()) {
            return;
        }
        c0494c.z(true);
        if (fVarK == null || fVarK.f44650o) {
            return;
        }
        c0494c.o(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        List<g.b> list = this.f44610D.f44683e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i10 = 0; i10 < size; i10++) {
            C0494c c0494c = (C0494c) C1774a.f(this.f44618w.get(list.get(i10).f44696a));
            if (jElapsedRealtime > c0494c.f44623A) {
                Uri uri = c0494c.f44628q;
                this.f44611E = uri;
                c0494c.s(K(uri));
                return true;
            }
        }
        return false;
    }

    private void O(Uri uri) {
        if (uri.equals(this.f44611E) || !L(uri)) {
            return;
        }
        f fVar = this.f44612F;
        if (fVar == null || !fVar.f44650o) {
            this.f44611E = uri;
            C0494c c0494c = this.f44618w.get(uri);
            f fVar2 = c0494c.f44631w;
            if (fVar2 == null || !fVar2.f44650o) {
                c0494c.s(K(uri));
            } else {
                this.f44612F = fVar2;
                this.f44609C.f(fVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P(Uri uri, k.c cVar, boolean z10) {
        Iterator<k.b> it = this.f44619x.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            z11 |= !it.next().e(uri, cVar, z10);
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(Uri uri, f fVar) {
        if (uri.equals(this.f44611E)) {
            if (this.f44612F == null) {
                this.f44613G = !fVar.f44650o;
                this.f44614H = fVar.f44643h;
            }
            this.f44612F = fVar;
            this.f44609C.f(fVar);
        }
        Iterator<k.b> it = this.f44619x.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void j(n<h> nVar, long j10, long j11, boolean z10) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        this.f44617v.c(nVar.f1244a);
        this.f44621z.p(c3284y, 4);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void q(n<h> nVar, long j10, long j11) {
        h hVarE = nVar.e();
        boolean z10 = hVarE instanceof f;
        g gVarE = z10 ? g.e(hVarE.f44702a) : (g) hVarE;
        this.f44610D = gVarE;
        this.f44611E = gVarE.f44683e.get(0).f44696a;
        this.f44619x.add(new b());
        F(gVarE.f44682d);
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        C0494c c0494c = this.f44618w.get(this.f44611E);
        if (z10) {
            c0494c.x((f) hVarE, c3284y);
        } else {
            c0494c.o(false);
        }
        this.f44617v.c(nVar.f1244a);
        this.f44621z.s(c3284y, 4);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public l.c p(n<h> nVar, long j10, long j11, IOException iOException, int i10) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        long jA = this.f44617v.a(new k.c(c3284y, new B(nVar.f1246c), iOException, i10));
        boolean z10 = jA == -9223372036854775807L;
        this.f44621z.w(c3284y, nVar.f1246c, iOException, z10);
        if (z10) {
            this.f44617v.c(nVar.f1244a);
        }
        return z10 ? l.f1227g : l.h(false, jA);
    }

    @Override // p251q1.k
    public boolean a(Uri uri) {
        return this.f44618w.get(uri).m();
    }

    @Override // p251q1.k
    public void b(Uri uri) {
        C0494c c0494c = this.f44618w.get(uri);
        if (c0494c != null) {
            c0494c.z(false);
        }
    }

    @Override // p251q1.k
    public void c(Uri uri) throws IOException {
        this.f44618w.get(uri).t();
    }

    @Override // p251q1.k
    public long d() {
        return this.f44614H;
    }

    @Override // p251q1.k
    public boolean e() {
        return this.f44613G;
    }

    @Override // p251q1.k
    public g f() {
        return this.f44610D;
    }

    @Override // p251q1.k
    public void g(k.b bVar) {
        this.f44619x.remove(bVar);
    }

    @Override // p251q1.k
    public boolean h(Uri uri, long j10) {
        C0494c c0494c = this.f44618w.get(uri);
        if (c0494c != null) {
            return !c0494c.h(j10);
        }
        return false;
    }

    @Override // p251q1.k
    public void i() throws IOException {
        l lVar = this.f44607A;
        if (lVar != null) {
            lVar.a();
        }
        Uri uri = this.f44611E;
        if (uri != null) {
            c(uri);
        }
    }

    @Override // p251q1.k
    public void k(Uri uri) {
        this.f44618w.get(uri).o(true);
    }

    @Override // p251q1.k
    public void l(k.b bVar) {
        C1774a.f(bVar);
        this.f44619x.add(bVar);
    }

    @Override // p251q1.k
    public f m(Uri uri, boolean z10) {
        f fVarK = this.f44618w.get(uri).k();
        if (fVarK != null && z10) {
            O(uri);
            M(uri);
        }
        return fVarK;
    }

    @Override // p251q1.k
    public void n(Uri uri, K.a aVar, k.e eVar) {
        this.f44608B = S.D();
        this.f44621z = aVar;
        this.f44609C = eVar;
        n nVar = new n(this.f44615q.a(4), uri, 4, this.f44616u.b());
        C1774a.h(this.f44607A == null);
        l lVar = new l("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f44607A = lVar;
        aVar.y(new C3284y(nVar.f1244a, nVar.f1245b, lVar.n(nVar, this, this.f44617v.d(nVar.f1246c))), nVar.f1246c);
    }

    @Override // p251q1.k
    public void stop() {
        this.f44611E = null;
        this.f44612F = null;
        this.f44610D = null;
        this.f44614H = -9223372036854775807L;
        this.f44607A.l();
        this.f44607A = null;
        Iterator<C0494c> it = this.f44618w.values().iterator();
        while (it.hasNext()) {
            it.next().y();
        }
        this.f44608B.removeCallbacksAndMessages(null);
        this.f44608B = null;
        this.f44618w.clear();
    }

    public c(d dVar, k kVar, j jVar, double d10) {
        this.f44615q = dVar;
        this.f44616u = jVar;
        this.f44617v = kVar;
        this.f44620y = d10;
        this.f44619x = new CopyOnWriteArrayList<>();
        this.f44618w = new HashMap<>();
        this.f44614H = -9223372036854775807L;
    }
}
