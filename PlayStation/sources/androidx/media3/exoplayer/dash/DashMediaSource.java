package androidx.media3.exoplayer.dash;

import C1.j;
import C1.k;
import C1.l;
import C1.m;
import C1.n;
import Z0.A;
import Z0.F;
import Z0.J;
import Z0.T;
import Z0.Y;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.C1774a;
import p037c1.S;
import p054d2.r;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p206n1.o;
import p221o1.C3051l;
import p221o1.u;
import p221o1.w;
import p356x1.AbstractC3261a;
import p356x1.B;
import p356x1.C;
import p356x1.C3271k;
import p356x1.C3284y;
import p356x1.D;
import p356x1.InterfaceC3270j;
import p356x1.K;
import p356x1.L;

/* JADX INFO: loaded from: classes.dex */
public final class DashMediaSource extends AbstractC3261a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f17604A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC2176g.a f17605B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.a.InterfaceC0232a f17606C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final InterfaceC3270j f17607D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final C1.e f17608E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final u f17609F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final k f17610G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final p191m1.b f17611H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final long f17612I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final long f17613J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final K.a f17614K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final n.a<? extends p206n1.c> f17615L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final e f17616M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final Object f17617N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final SparseArray<androidx.media3.exoplayer.dash.c> f17618O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Runnable f17619P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final Runnable f17620Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.f.b f17621R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final m f17622S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private InterfaceC2176g f17623T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private l f17624U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private H f17625V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private IOException f17626W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Handler f17627X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private A.g f17628Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Uri f17629Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Uri f17630a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private p206n1.c f17631b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f17632c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private long f17633d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private long f17634e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f17635f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f17636g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private long f17637h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f17638i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private A f17639j0;

    public static final class Factory implements L {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final /* synthetic */ int f17640l = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.exoplayer.dash.a.InterfaceC0232a f17641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC2176g.a f17642d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C1.e.a f17643e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private w f17644f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InterfaceC3270j f17645g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private k f17646h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f17647i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f17648j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private n.a<? extends p206n1.c> f17649k;

        public Factory(InterfaceC2176g.a aVar) {
            this(new androidx.media3.exoplayer.dash.d.a(aVar), aVar);
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public DashMediaSource d(A a10) {
            C1774a.f(a10.f11673b);
            n.a dVar = this.f17649k;
            if (dVar == null) {
                dVar = new p206n1.d();
            }
            List<T> list = a10.f11673b.f11775e;
            n.a bVar = !list.isEmpty() ? new p311u1.b(dVar, list) : dVar;
            C1.e.a aVar = this.f17643e;
            return new DashMediaSource(a10, null, this.f17642d, bVar, this.f17641c, this.f17645g, aVar == null ? null : aVar.a(a10), this.f17644f.a(a10), this.f17646h, this.f17647i, this.f17648j, null);
        }

        @Override // x1.D.a
        @Deprecated
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f17641c.b(z10);
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory c(C1.e.a aVar) {
            this.f17643e = (C1.e.a) C1774a.f(aVar);
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory e(w wVar) {
            this.f17644f = (w) C1774a.g(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory f(k kVar) {
            this.f17646h = (k) C1774a.g(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory a(r.a aVar) {
            this.f17641c.a((r.a) C1774a.f(aVar));
            return this;
        }

        public Factory(androidx.media3.exoplayer.dash.a.InterfaceC0232a interfaceC0232a, InterfaceC2176g.a aVar) {
            this.f17641c = (androidx.media3.exoplayer.dash.a.InterfaceC0232a) C1774a.f(interfaceC0232a);
            this.f17642d = aVar;
            this.f17644f = new C3051l();
            this.f17646h = new j();
            this.f17647i = 30000L;
            this.f17648j = 5000000L;
            this.f17645g = new C3271k();
            b(true);
        }
    }

    class a implements D1.b.InterfaceC0026b {
        a() {
        }

        @Override // D1.b.InterfaceC0026b
        public void a() {
            DashMediaSource.this.c0(D1.b.h());
        }

        @Override // D1.b.InterfaceC0026b
        public void b(IOException iOException) {
            DashMediaSource.this.b0(iOException);
        }
    }

    private static final class b extends Y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f17651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f17652f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f17653g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f17654h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f17655i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f17656j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f17657k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final p206n1.c f17658l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final A f17659m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final A.g f17660n;

        public b(long j10, long j11, long j12, int i10, long j13, long j14, long j15, p206n1.c cVar, A a10, A.g gVar) {
            C1774a.h(cVar.f40517d == (gVar != null));
            this.f17651e = j10;
            this.f17652f = j11;
            this.f17653g = j12;
            this.f17654h = i10;
            this.f17655i = j13;
            this.f17656j = j14;
            this.f17657k = j15;
            this.f17658l = cVar;
            this.f17659m = a10;
            this.f17660n = gVar;
        }

        private long x(long j10) {
            p191m1.f fVarL;
            long j11 = this.f17657k;
            if (!y(this.f17658l)) {
                return j11;
            }
            if (j10 > 0) {
                j11 += j10;
                if (j11 > this.f17656j) {
                    return -9223372036854775807L;
                }
            }
            long j12 = this.f17655i + j11;
            long jG = this.f17658l.g(0);
            int i10 = 0;
            while (i10 < this.f17658l.e() - 1 && j12 >= jG) {
                j12 -= jG;
                i10++;
                jG = this.f17658l.g(i10);
            }
            p206n1.g gVarD = this.f17658l.d(i10);
            int iA = gVarD.a(2);
            return (iA == -1 || (fVarL = gVarD.f40551c.get(iA).f40506c.get(0).l()) == null || fVarL.i(jG) == 0) ? j11 : (j11 + fVarL.a(fVarL.f(j12, jG))) - j12;
        }

        private static boolean y(p206n1.c cVar) {
            return cVar.f40517d && cVar.f40518e != -9223372036854775807L && cVar.f40515b == -9223372036854775807L;
        }

        @Override // Z0.Y
        public int f(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f17654h) >= 0 && iIntValue < m()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // Z0.Y
        public Y.b k(int i10, Y.b bVar, boolean z10) {
            C1774a.c(i10, 0, m());
            return bVar.v(z10 ? this.f17658l.d(i10).f40549a : null, z10 ? Integer.valueOf(this.f17654h + i10) : null, 0, this.f17658l.g(i10), S.c1(this.f17658l.d(i10).f40550b - this.f17658l.d(0).f40550b) - this.f17655i);
        }

        @Override // Z0.Y
        public int m() {
            return this.f17658l.e();
        }

        @Override // Z0.Y
        public Object q(int i10) {
            C1774a.c(i10, 0, m());
            return Integer.valueOf(this.f17654h + i10);
        }

        @Override // Z0.Y
        public Y.d s(int i10, Y.d dVar, long j10) {
            C1774a.c(i10, 0, 1);
            long jX = x(j10);
            Object obj = Y.d.f12017q;
            A a10 = this.f17659m;
            p206n1.c cVar = this.f17658l;
            return dVar.h(obj, a10, cVar, this.f17651e, this.f17652f, this.f17653g, true, y(cVar), this.f17660n, jX, this.f17656j, 0, m() - 1, this.f17655i);
        }

        @Override // Z0.Y
        public int t() {
            return 1;
        }
    }

    private final class c implements androidx.media3.exoplayer.dash.f.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void a() {
            DashMediaSource.this.V();
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void b(long j10) {
            DashMediaSource.this.U(j10);
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements n.a<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f17662a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // C1.n.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, S8.d.f7951c)).readLine();
            try {
                Matcher matcher = f17662a.matcher(line);
                if (!matcher.matches()) {
                    throw J.c("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j10 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j11 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j10 * (((j11 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e10) {
                throw J.c(null, e10);
            }
        }
    }

    private final class e implements l.b<n<p206n1.c>> {
        private e() {
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void j(n<p206n1.c> nVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.W(nVar, j10, j11);
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void q(n<p206n1.c> nVar, long j10, long j11) {
            DashMediaSource.this.X(nVar, j10, j11);
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public l.c p(n<p206n1.c> nVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.Y(nVar, j10, j11, iOException, i10);
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    final class f implements m {
        f() {
        }

        private void b() throws IOException {
            if (DashMediaSource.this.f17626W != null) {
                throw DashMediaSource.this.f17626W;
            }
        }

        @Override // C1.m
        public void a() throws IOException {
            DashMediaSource.this.f17624U.a();
            b();
        }
    }

    private final class g implements l.b<n<Long>> {
        private g() {
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void j(n<Long> nVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.W(nVar, j10, j11);
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void q(n<Long> nVar, long j10, long j11) {
            DashMediaSource.this.Z(nVar, j10, j11);
        }

        @Override // C1.l.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public l.c p(n<Long> nVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.a0(nVar, j10, j11, iOException);
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    private static final class h implements n.a<Long> {
        private h() {
        }

        @Override // C1.n.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) {
            return Long.valueOf(S.j1(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    static {
        F.a("media3.exoplayer.dash");
    }

    /* synthetic */ DashMediaSource(A a10, p206n1.c cVar, InterfaceC2176g.a aVar, n.a aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0232a interfaceC0232a, InterfaceC3270j interfaceC3270j, C1.e eVar, u uVar, k kVar, long j10, long j11, a aVar3) {
        this(a10, cVar, aVar, aVar2, interfaceC0232a, interfaceC3270j, eVar, uVar, kVar, j10, j11);
    }

    private static long M(p206n1.g gVar, long j10, long j11) {
        long jC1 = S.c1(gVar.f40550b);
        boolean zQ = Q(gVar);
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < gVar.f40551c.size(); i10++) {
            p206n1.a aVar = gVar.f40551c.get(i10);
            List<p206n1.j> list = aVar.f40506c;
            int i11 = aVar.f40505b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zQ || !z10) && !list.isEmpty()) {
                p191m1.f fVarL = list.get(0).l();
                if (fVarL == null) {
                    return jC1 + j10;
                }
                long j12 = fVarL.j(j10, j11);
                if (j12 == 0) {
                    return jC1;
                }
                long jC = (fVarL.c(j10, j11) + j12) - 1;
                jMin = Math.min(jMin, fVarL.b(jC, j10) + fVarL.a(jC) + jC1);
            }
        }
        return jMin;
    }

    private static long N(p206n1.g gVar, long j10, long j11) {
        long jC1 = S.c1(gVar.f40550b);
        boolean zQ = Q(gVar);
        long jMax = jC1;
        for (int i10 = 0; i10 < gVar.f40551c.size(); i10++) {
            p206n1.a aVar = gVar.f40551c.get(i10);
            List<p206n1.j> list = aVar.f40506c;
            int i11 = aVar.f40505b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zQ || !z10) && !list.isEmpty()) {
                p191m1.f fVarL = list.get(0).l();
                if (fVarL == null) {
                    return jC1;
                }
                if (fVarL.j(j10, j11) == 0) {
                    return jC1;
                }
                jMax = Math.max(jMax, fVarL.a(fVarL.c(j10, j11)) + jC1);
            }
        }
        return jMax;
    }

    private static long O(p206n1.c cVar, long j10) {
        p191m1.f fVarL;
        int iE = cVar.e() - 1;
        p206n1.g gVarD = cVar.d(iE);
        long jC1 = S.c1(gVarD.f40550b);
        long jG = cVar.g(iE);
        long jC2 = S.c1(j10);
        long jC3 = S.c1(cVar.f40514a);
        long jC4 = S.c1(5000L);
        for (int i10 = 0; i10 < gVarD.f40551c.size(); i10++) {
            List<p206n1.j> list = gVarD.f40551c.get(i10).f40506c;
            if (!list.isEmpty() && (fVarL = list.get(0).l()) != null) {
                long jD = ((jC3 + jC1) + fVarL.d(jG, jC2)) - jC2;
                if (jD < jC4 - 100000 || (jD > jC4 && jD < jC4 + 100000)) {
                    jC4 = jD;
                }
            }
        }
        return V8.e.b(jC4, 1000L, RoundingMode.CEILING);
    }

    private long P() {
        return Math.min((this.f17636g0 - 1) * 1000, 5000);
    }

    private static boolean Q(p206n1.g gVar) {
        for (int i10 = 0; i10 < gVar.f40551c.size(); i10++) {
            int i11 = gVar.f40551c.get(i10).f40505b;
            if (i11 == 1 || i11 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean R(p206n1.g gVar) {
        for (int i10 = 0; i10 < gVar.f40551c.size(); i10++) {
            p191m1.f fVarL = gVar.f40551c.get(i10).f40506c.get(0).l();
            if (fVarL == null || fVarL.g()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        d0(false);
    }

    private void T() {
        D1.b.j(this.f17624U, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(IOException iOException) {
        p037c1.r.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f17635f0 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        d0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(long j10) {
        this.f17635f0 = j10;
        d0(true);
    }

    private void d0(boolean z10) {
        long j10;
        long j11;
        for (int i10 = 0; i10 < this.f17618O.size(); i10++) {
            int iKeyAt = this.f17618O.keyAt(i10);
            if (iKeyAt >= this.f17638i0) {
                this.f17618O.valueAt(i10).P(this.f17631b0, iKeyAt - this.f17638i0);
            }
        }
        p206n1.g gVarD = this.f17631b0.d(0);
        int iE = this.f17631b0.e() - 1;
        p206n1.g gVarD2 = this.f17631b0.d(iE);
        long jG = this.f17631b0.g(iE);
        long jC1 = S.c1(S.n0(this.f17635f0));
        long jN = N(gVarD, this.f17631b0.g(0), jC1);
        long jM = M(gVarD2, jG, jC1);
        boolean z11 = this.f17631b0.f40517d && !R(gVarD2);
        if (z11) {
            long j12 = this.f17631b0.f40519f;
            if (j12 != -9223372036854775807L) {
                jN = Math.max(jN, jM - S.c1(j12));
            }
        }
        long j13 = jM - jN;
        p206n1.c cVar = this.f17631b0;
        if (cVar.f40517d) {
            C1774a.h(cVar.f40514a != -9223372036854775807L);
            long jC2 = (jC1 - S.c1(this.f17631b0.f40514a)) - jN;
            k0(jC2, j13);
            long jM1 = this.f17631b0.f40514a + S.M1(jN);
            long jC3 = jC2 - S.c1(this.f17628Y.f11753a);
            long jMin = Math.min(this.f17613J, j13 / 2);
            j10 = jM1;
            j11 = jC3 < jMin ? jMin : jC3;
        } else {
            j10 = -9223372036854775807L;
            j11 = 0;
        }
        long jC4 = jN - S.c1(gVarD.f40550b);
        p206n1.c cVar2 = this.f17631b0;
        E(new b(cVar2.f40514a, j10, this.f17635f0, this.f17638i0, jC4, j13, j11, cVar2, l(), this.f17631b0.f40517d ? this.f17628Y : null));
        if (this.f17604A) {
            return;
        }
        this.f17627X.removeCallbacks(this.f17620Q);
        if (z11) {
            this.f17627X.postDelayed(this.f17620Q, O(this.f17631b0, S.n0(this.f17635f0)));
        }
        if (this.f17632c0) {
            j0();
            return;
        }
        if (z10) {
            p206n1.c cVar3 = this.f17631b0;
            if (cVar3.f40517d) {
                long j14 = cVar3.f40518e;
                if (j14 != -9223372036854775807L) {
                    if (j14 == 0) {
                        j14 = 5000;
                    }
                    h0(Math.max(0L, (this.f17633d0 + j14) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void e0(o oVar) {
        String str = oVar.f40603a;
        if (S.f(str, "urn:mpeg:dash:utc:direct:2014") || S.f(str, "urn:mpeg:dash:utc:direct:2012")) {
            f0(oVar);
            return;
        }
        if (S.f(str, "urn:mpeg:dash:utc:http-iso:2014") || S.f(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            g0(oVar, new d());
            return;
        }
        if (S.f(str, "urn:mpeg:dash:utc:http-xsdate:2014") || S.f(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            g0(oVar, new h(null));
        } else if (S.f(str, "urn:mpeg:dash:utc:ntp:2014") || S.f(str, "urn:mpeg:dash:utc:ntp:2012")) {
            T();
        } else {
            b0(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void f0(o oVar) {
        try {
            c0(S.j1(oVar.f40604b) - this.f17634e0);
        } catch (J e10) {
            b0(e10);
        }
    }

    private void g0(o oVar, n.a<Long> aVar) {
        i0(new n(this.f17623T, Uri.parse(oVar.f40604b), 5, aVar), new g(this, null), 1);
    }

    private void h0(long j10) {
        this.f17627X.postDelayed(this.f17619P, j10);
    }

    private <T> void i0(n<T> nVar, l.b<n<T>> bVar, int i10) {
        this.f17614K.y(new C3284y(nVar.f1244a, nVar.f1245b, this.f17624U.n(nVar, bVar, i10)), nVar.f1246c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        Uri uri;
        this.f17627X.removeCallbacks(this.f17619P);
        if (this.f17624U.i()) {
            return;
        }
        if (this.f17624U.j()) {
            this.f17632c0 = true;
            return;
        }
        synchronized (this.f17617N) {
            uri = this.f17629Z;
        }
        this.f17632c0 = false;
        i0(new n(this.f17623T, uri, 4, this.f17615L), this.f17616M, this.f17610G.d(4));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
    private void k0(long j10, long j11) {
        long j12;
        long jMin;
        long jM1;
        long j13;
        long jT;
        long j14;
        p206n1.l lVar;
        long j15;
        long jT2;
        float f10;
        float f11;
        p206n1.l lVar2;
        p206n1.l lVar3;
        p206n1.l lVar4;
        p206n1.c cVar;
        p206n1.l lVar5;
        long j16;
        A.g gVar = l().f11675d;
        long jM2 = S.M1(j10);
        long j17 = gVar.f11755c;
        if (j17 == -9223372036854775807L) {
            p206n1.l lVar6 = this.f17631b0.f40523j;
            if (lVar6 != null) {
                long j18 = lVar6.f40596c;
                if (j18 != -9223372036854775807L) {
                    jMin = Math.min(jM2, j18);
                }
                jM1 = S.M1(j10 - j11);
                if (jM1 < 0 && j12 > 0) {
                    jM1 = 0;
                }
                j13 = this.f17631b0.f40516c;
                if (j13 != -9223372036854775807L) {
                    jM1 = Math.min(jM1 + j13, jM2);
                }
                jT = jM1;
                j14 = gVar.f11754b;
                if (j14 != -9223372036854775807L) {
                    jT = S.t(j14, jT, jM2);
                } else {
                    lVar = this.f17631b0.f40523j;
                    if (lVar != null) {
                        j15 = lVar.f40595b;
                        if (j15 != -9223372036854775807L) {
                            jT = S.t(j15, jT, jM2);
                        }
                    }
                }
                if (jT > j12) {
                    j12 = jT;
                }
                jT2 = this.f17628Y.f11753a;
                if (jT2 == -9223372036854775807L) {
                    cVar = this.f17631b0;
                    lVar5 = cVar.f40523j;
                    if (lVar5 != null) {
                        j16 = lVar5.f40594a;
                        if (j16 != -9223372036854775807L) {
                            jT2 = j16;
                        } else {
                            jT2 = cVar.f40520g;
                            if (jT2 == -9223372036854775807L) {
                                jT2 = this.f17612I;
                            }
                        }
                    } else {
                        jT2 = cVar.f40520g;
                        if (jT2 == -9223372036854775807L) {
                            jT2 = this.f17612I;
                        }
                    }
                }
                if (jT2 < jT) {
                    jT2 = jT;
                }
                if (jT2 > j12) {
                    jT2 = S.t(S.M1(j10 - Math.min(this.f17613J, j11 / 2)), jT, j12);
                }
                f10 = gVar.f11756d;
                if (f10 == -3.4028235E38f) {
                    lVar4 = this.f17631b0.f40523j;
                    if (lVar4 != null) {
                        f10 = lVar4.f40597d;
                    } else {
                        f10 = -3.4028235E38f;
                    }
                }
                f11 = gVar.f11757e;
                if (f11 == -3.4028235E38f) {
                    lVar3 = this.f17631b0.f40523j;
                    if (lVar3 != null) {
                        f11 = lVar3.f40598e;
                    } else {
                        f11 = -3.4028235E38f;
                    }
                }
                if (f10 == -3.4028235E38f && f11 == -3.4028235E38f && ((lVar2 = this.f17631b0.f40523j) == null || lVar2.f40594a == -9223372036854775807L)) {
                    f10 = 1.0f;
                    f11 = 1.0f;
                }
                this.f17628Y = new A.g.a().k(jT2).i(jT).g(j12).j(f10).h(f11).f();
            }
            j12 = jM2;
            jM1 = S.M1(j10 - j11);
            if (jM1 < 0) {
                jM1 = 0;
            }
            j13 = this.f17631b0.f40516c;
            if (j13 != -9223372036854775807L) {
                jM1 = Math.min(jM1 + j13, jM2);
            }
            jT = jM1;
            j14 = gVar.f11754b;
            if (j14 != -9223372036854775807L) {
                jT = S.t(j14, jT, jM2);
            } else {
                lVar = this.f17631b0.f40523j;
                if (lVar != null) {
                    j15 = lVar.f40595b;
                    if (j15 != -9223372036854775807L) {
                        jT = S.t(j15, jT, jM2);
                    }
                }
            }
            if (jT > j12) {
                j12 = jT;
            }
            jT2 = this.f17628Y.f11753a;
            if (jT2 == -9223372036854775807L) {
                cVar = this.f17631b0;
                lVar5 = cVar.f40523j;
                if (lVar5 != null) {
                    j16 = lVar5.f40594a;
                    if (j16 != -9223372036854775807L) {
                        jT2 = j16;
                    } else {
                        jT2 = cVar.f40520g;
                        if (jT2 == -9223372036854775807L) {
                            jT2 = this.f17612I;
                        }
                    }
                } else {
                    jT2 = cVar.f40520g;
                    if (jT2 == -9223372036854775807L) {
                        jT2 = this.f17612I;
                    }
                }
            }
            if (jT2 < jT) {
                jT2 = jT;
            }
            if (jT2 > j12) {
                jT2 = S.t(S.M1(j10 - Math.min(this.f17613J, j11 / 2)), jT, j12);
            }
            f10 = gVar.f11756d;
            if (f10 == -3.4028235E38f) {
                lVar4 = this.f17631b0.f40523j;
                if (lVar4 != null) {
                    f10 = lVar4.f40597d;
                } else {
                    f10 = -3.4028235E38f;
                }
            }
            f11 = gVar.f11757e;
            if (f11 == -3.4028235E38f) {
                lVar3 = this.f17631b0.f40523j;
                if (lVar3 != null) {
                    f11 = lVar3.f40598e;
                } else {
                    f11 = -3.4028235E38f;
                }
            }
            if (f10 == -3.4028235E38f) {
                f10 = 1.0f;
                f11 = 1.0f;
            }
            this.f17628Y = new A.g.a().k(jT2).i(jT).g(j12).j(f10).h(f11).f();
        }
        jMin = Math.min(jM2, j17);
        j12 = jMin;
        jM1 = S.M1(j10 - j11);
        if (jM1 < 0) {
            jM1 = 0;
        }
        j13 = this.f17631b0.f40516c;
        if (j13 != -9223372036854775807L) {
            jM1 = Math.min(jM1 + j13, jM2);
        }
        jT = jM1;
        j14 = gVar.f11754b;
        if (j14 != -9223372036854775807L) {
            jT = S.t(j14, jT, jM2);
        } else {
            lVar = this.f17631b0.f40523j;
            if (lVar != null) {
                j15 = lVar.f40595b;
                if (j15 != -9223372036854775807L) {
                    jT = S.t(j15, jT, jM2);
                }
            }
        }
        if (jT > j12) {
            j12 = jT;
        }
        jT2 = this.f17628Y.f11753a;
        if (jT2 == -9223372036854775807L) {
            cVar = this.f17631b0;
            lVar5 = cVar.f40523j;
            if (lVar5 != null) {
                j16 = lVar5.f40594a;
                if (j16 != -9223372036854775807L) {
                    jT2 = j16;
                } else {
                    jT2 = cVar.f40520g;
                    if (jT2 == -9223372036854775807L) {
                        jT2 = this.f17612I;
                    }
                }
            } else {
                jT2 = cVar.f40520g;
                if (jT2 == -9223372036854775807L) {
                    jT2 = this.f17612I;
                }
            }
        }
        if (jT2 < jT) {
            jT2 = jT;
        }
        if (jT2 > j12) {
            jT2 = S.t(S.M1(j10 - Math.min(this.f17613J, j11 / 2)), jT, j12);
        }
        f10 = gVar.f11756d;
        if (f10 == -3.4028235E38f) {
            lVar4 = this.f17631b0.f40523j;
            if (lVar4 != null) {
                f10 = lVar4.f40597d;
            } else {
                f10 = -3.4028235E38f;
            }
        }
        f11 = gVar.f11757e;
        if (f11 == -3.4028235E38f) {
            lVar3 = this.f17631b0.f40523j;
            if (lVar3 != null) {
                f11 = lVar3.f40598e;
            } else {
                f11 = -3.4028235E38f;
            }
        }
        if (f10 == -3.4028235E38f) {
            f10 = 1.0f;
            f11 = 1.0f;
        }
        this.f17628Y = new A.g.a().k(jT2).i(jT).g(j12).j(f10).h(f11).f();
    }

    @Override // p356x1.AbstractC3261a
    protected void D(H h10) {
        this.f17625V = h10;
        this.f17609F.a(Looper.myLooper(), B());
        this.f17609F.c();
        if (this.f17604A) {
            d0(false);
            return;
        }
        this.f17623T = this.f17605B.a();
        this.f17624U = new l("DashMediaSource");
        this.f17627X = S.D();
        j0();
    }

    @Override // p356x1.AbstractC3261a
    protected void F() {
        this.f17632c0 = false;
        this.f17623T = null;
        l lVar = this.f17624U;
        if (lVar != null) {
            lVar.l();
            this.f17624U = null;
        }
        this.f17633d0 = 0L;
        this.f17634e0 = 0L;
        this.f17629Z = this.f17630a0;
        this.f17626W = null;
        Handler handler = this.f17627X;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f17627X = null;
        }
        this.f17635f0 = -9223372036854775807L;
        this.f17636g0 = 0;
        this.f17637h0 = -9223372036854775807L;
        this.f17618O.clear();
        this.f17611H.i();
        this.f17609F.release();
    }

    void U(long j10) {
        long j11 = this.f17637h0;
        if (j11 == -9223372036854775807L || j11 < j10) {
            this.f17637h0 = j10;
        }
    }

    void V() {
        this.f17627X.removeCallbacks(this.f17620Q);
        j0();
    }

    void W(n<?> nVar, long j10, long j11) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        this.f17610G.c(nVar.f1244a);
        this.f17614K.p(c3284y, nVar.f1246c);
    }

    void X(n<p206n1.c> nVar, long j10, long j11) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        this.f17610G.c(nVar.f1244a);
        this.f17614K.s(c3284y, nVar.f1246c);
        p206n1.c cVarE = nVar.e();
        p206n1.c cVar = this.f17631b0;
        int iE = cVar == null ? 0 : cVar.e();
        long j12 = cVarE.d(0).f40550b;
        int i10 = 0;
        while (i10 < iE && this.f17631b0.d(i10).f40550b < j12) {
            i10++;
        }
        if (cVarE.f40517d) {
            if (iE - i10 > cVarE.e()) {
                p037c1.r.i("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j13 = this.f17637h0;
                if (j13 == -9223372036854775807L || cVarE.f40521h * 1000 > j13) {
                    this.f17636g0 = 0;
                } else {
                    p037c1.r.i("DashMediaSource", "Loaded stale dynamic manifest: " + cVarE.f40521h + ", " + this.f17637h0);
                }
            }
            int i11 = this.f17636g0;
            this.f17636g0 = i11 + 1;
            if (i11 < this.f17610G.d(nVar.f1246c)) {
                h0(P());
                return;
            } else {
                this.f17626W = new p191m1.c();
                return;
            }
        }
        this.f17631b0 = cVarE;
        this.f17632c0 = cVarE.f40517d & this.f17632c0;
        this.f17633d0 = j10 - j11;
        this.f17634e0 = j10;
        this.f17638i0 += i10;
        synchronized (this.f17617N) {
            try {
                if (nVar.f1245b.f32408a == this.f17629Z) {
                    Uri uriF = this.f17631b0.f40524k;
                    if (uriF == null) {
                        uriF = nVar.f();
                    }
                    this.f17629Z = uriF;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p206n1.c cVar2 = this.f17631b0;
        if (!cVar2.f40517d || this.f17635f0 != -9223372036854775807L) {
            d0(true);
            return;
        }
        o oVar = cVar2.f40522i;
        if (oVar != null) {
            e0(oVar);
        } else {
            T();
        }
    }

    l.c Y(n<p206n1.c> nVar, long j10, long j11, IOException iOException, int i10) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        long jA = this.f17610G.a(new k.c(c3284y, new B(nVar.f1246c), iOException, i10));
        l.c cVarH = jA == -9223372036854775807L ? l.f1227g : l.h(false, jA);
        boolean zC = cVarH.c();
        this.f17614K.w(c3284y, nVar.f1246c, iOException, !zC);
        if (!zC) {
            this.f17610G.c(nVar.f1244a);
        }
        return cVarH;
    }

    void Z(n<Long> nVar, long j10, long j11) {
        C3284y c3284y = new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a());
        this.f17610G.c(nVar.f1244a);
        this.f17614K.s(c3284y, nVar.f1246c);
        c0(nVar.e().longValue() - j10);
    }

    l.c a0(n<Long> nVar, long j10, long j11, IOException iOException) {
        this.f17614K.w(new C3284y(nVar.f1244a, nVar.f1245b, nVar.f(), nVar.d(), j10, j11, nVar.a()), nVar.f1246c, iOException, true);
        this.f17610G.c(nVar.f1244a);
        b0(iOException);
        return l.f1226f;
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        int iIntValue = ((Integer) bVar.f48796a).intValue() - this.f17638i0;
        K.a aVarY = y(bVar);
        androidx.media3.exoplayer.dash.c cVar = new androidx.media3.exoplayer.dash.c(iIntValue + this.f17638i0, this.f17631b0, this.f17611H, iIntValue, this.f17606C, this.f17625V, this.f17608E, this.f17609F, w(bVar), this.f17610G, aVarY, this.f17635f0, this.f17622S, bVar2, this.f17607D, this.f17621R, B());
        this.f17618O.put(cVar.f17686q, cVar);
        return cVar;
    }

    @Override // p356x1.D
    public boolean c(A a10) {
        A aL = l();
        A.h hVar = (A.h) C1774a.f(aL.f11673b);
        A.h hVar2 = a10.f11673b;
        return hVar2 != null && hVar2.f11771a.equals(hVar.f11771a) && hVar2.f11775e.equals(hVar.f11775e) && S.f(hVar2.f11773c, hVar.f11773c) && aL.f11675d.equals(a10.f11675d);
    }

    @Override // p356x1.D
    public void e(C c10) {
        androidx.media3.exoplayer.dash.c cVar = (androidx.media3.exoplayer.dash.c) c10;
        cVar.L();
        this.f17618O.remove(cVar.f17686q);
    }

    @Override // p356x1.D
    public synchronized A l() {
        return this.f17639j0;
    }

    @Override // p356x1.D
    public void m() {
        this.f17622S.a();
    }

    @Override // p356x1.D
    public synchronized void u(A a10) {
        this.f17639j0 = a10;
    }

    private DashMediaSource(A a10, p206n1.c cVar, InterfaceC2176g.a aVar, n.a<? extends p206n1.c> aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0232a interfaceC0232a, InterfaceC3270j interfaceC3270j, C1.e eVar, u uVar, k kVar, long j10, long j11) {
        this.f17639j0 = a10;
        this.f17628Y = a10.f11675d;
        this.f17629Z = ((A.h) C1774a.f(a10.f11673b)).f11771a;
        this.f17630a0 = a10.f11673b.f11771a;
        this.f17631b0 = cVar;
        this.f17605B = aVar;
        this.f17615L = aVar2;
        this.f17606C = interfaceC0232a;
        this.f17608E = eVar;
        this.f17609F = uVar;
        this.f17610G = kVar;
        this.f17612I = j10;
        this.f17613J = j11;
        this.f17607D = interfaceC3270j;
        this.f17611H = new p191m1.b();
        boolean z10 = cVar != null;
        this.f17604A = z10;
        a aVar3 = null;
        this.f17614K = y(null);
        this.f17617N = new Object();
        this.f17618O = new SparseArray<>();
        this.f17621R = new c(this, aVar3);
        this.f17637h0 = -9223372036854775807L;
        this.f17635f0 = -9223372036854775807L;
        if (!z10) {
            this.f17616M = new e(this, aVar3);
            this.f17622S = new f();
            this.f17619P = new Runnable() { // from class: m1.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f39784q.j0();
                }
            };
            this.f17620Q = new Runnable() { // from class: m1.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f39785q.S();
                }
            };
            return;
        }
        C1774a.h(true ^ cVar.f40517d);
        this.f17616M = null;
        this.f17619P = null;
        this.f17620Q = null;
        this.f17622S = new m.a();
    }
}
