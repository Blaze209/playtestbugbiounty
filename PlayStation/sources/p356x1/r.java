package p356x1;

import C1.e;
import C1.k;
import G1.C0711l;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.O;
import G1.u;
import S8.s;
import T8.AbstractC1093y;
import Z0.A;
import Z0.C1276u;
import Z0.InterfaceC1258b;
import android.content.Context;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p037c1.C1774a;
import p037c1.S;
import p054d2.g;
import p054d2.n;
import p085f1.InterfaceC2176g;
import p085f1.p;
import p221o1.w;

/* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f49129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC2176g.a f49130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d2.r.a f49131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private D.a f49132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC3279t f49133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p371y1.a.InterfaceC0589a f49134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InterfaceC1258b f49135i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f49136j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f49137k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f49138l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f49139m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f49140n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f49141o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f49142p;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f49143a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InterfaceC2176g.a f49146d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d2.r.a f49148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e.a f49149g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private w f49150h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private k f49151i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Integer, s<D.a>> f49144b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<Integer, D.a> f49145c = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f49147e = true;

        public a(u uVar, d2.r.a aVar) {
            this.f49143a = uVar;
            this.f49148f = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ D.a k(InterfaceC2176g.a aVar) {
            return new W.b(aVar, this.f49143a);
        }

        private s<D.a> l(int i10) {
            s<D.a> sVar;
            s<D.a> sVar2;
            s<D.a> sVar3 = this.f49144b.get(Integer.valueOf(i10));
            if (sVar3 != null) {
                return sVar3;
            }
            final InterfaceC2176g.a aVar = (InterfaceC2176g.a) C1774a.f(this.f49146d);
            if (i10 == 0) {
                int i11 = DashMediaSource.Factory.f17640l;
                final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(D.a.class);
                sVar = new s() { // from class: x1.m
                    @Override // S8.s
                    public final Object get() {
                        return r.i(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int i12 = HlsMediaSource.Factory.f17837p;
                        final Class clsAsSubclass2 = HlsMediaSource.Factory.class.asSubclass(D.a.class);
                        sVar = new s() { // from class: x1.o
                            @Override // S8.s
                            public final Object get() {
                                return r.i(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i10 == 3) {
                        int i13 = RtspMediaSource$Factory.f18102c;
                        final Class clsAsSubclass3 = RtspMediaSource$Factory.class.asSubclass(D.a.class);
                        sVar2 = new s() { // from class: x1.p
                            @Override // S8.s
                            public final Object get() {
                                return r.h(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i10 != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i10);
                        }
                        sVar2 = new s() { // from class: x1.q
                            @Override // S8.s
                            public final Object get() {
                                return this.f49127q.k(aVar);
                            }
                        };
                    }
                    this.f49144b.put(Integer.valueOf(i10), sVar2);
                    return sVar2;
                }
                int i14 = SsMediaSource.Factory.f18138k;
                final Class clsAsSubclass4 = SsMediaSource.Factory.class.asSubclass(D.a.class);
                sVar = new s() { // from class: x1.n
                    @Override // S8.s
                    public final Object get() {
                        return r.i(clsAsSubclass4, aVar);
                    }
                };
            }
            sVar2 = sVar;
            this.f49144b.put(Integer.valueOf(i10), sVar2);
            return sVar2;
        }

        public D.a f(int i10) {
            D.a aVar = this.f49145c.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            D.a aVar2 = l(i10).get();
            e.a aVar3 = this.f49149g;
            if (aVar3 != null) {
                aVar2.c(aVar3);
            }
            w wVar = this.f49150h;
            if (wVar != null) {
                aVar2.e(wVar);
            }
            k kVar = this.f49151i;
            if (kVar != null) {
                aVar2.f(kVar);
            }
            aVar2.a(this.f49148f);
            aVar2.b(this.f49147e);
            this.f49145c.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        public void m(e.a aVar) {
            this.f49149g = aVar;
            Iterator<D.a> it = this.f49145c.values().iterator();
            while (it.hasNext()) {
                it.next().c(aVar);
            }
        }

        public void n(InterfaceC2176g.a aVar) {
            if (aVar != this.f49146d) {
                this.f49146d = aVar;
                this.f49144b.clear();
                this.f49145c.clear();
            }
        }

        public void o(w wVar) {
            this.f49150h = wVar;
            Iterator<D.a> it = this.f49145c.values().iterator();
            while (it.hasNext()) {
                it.next().e(wVar);
            }
        }

        public void p(int i10) {
            u uVar = this.f49143a;
            if (uVar instanceof C0711l) {
                ((C0711l) uVar).m(i10);
            }
        }

        public void q(k kVar) {
            this.f49151i = kVar;
            Iterator<D.a> it = this.f49145c.values().iterator();
            while (it.hasNext()) {
                it.next().f(kVar);
            }
        }

        public void r(boolean z10) {
            this.f49147e = z10;
            this.f49143a.e(z10);
            Iterator<D.a> it = this.f49145c.values().iterator();
            while (it.hasNext()) {
                it.next().b(z10);
            }
        }

        public void s(d2.r.a aVar) {
            this.f49148f = aVar;
            this.f49143a.a(aVar);
            Iterator<D.a> it = this.f49145c.values().iterator();
            while (it.hasNext()) {
                it.next().a(aVar);
            }
        }
    }

    public r(Context context, u uVar) {
        this(new p.a(context), uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ D.a h(Class cls) {
        return n(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ D.a i(Class cls, InterfaceC2176g.a aVar) {
        return o(cls, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ InterfaceC0715p[] k(C1276u c1276u) {
        return new InterfaceC0715p[]{this.f49131e.b(c1276u) ? new n(this.f49131e.a(c1276u), c1276u) : new b(c1276u)};
    }

    private static D l(A a10, D d10) {
        A.d dVar = a10.f11677f;
        if (dVar.f11708b == 0 && dVar.f11710d == Long.MIN_VALUE && !dVar.f11712f) {
            return d10;
        }
        A.d dVar2 = a10.f11677f;
        return new C3266f(d10, dVar2.f11708b, dVar2.f11710d, !dVar2.f11713g, dVar2.f11711e, dVar2.f11712f);
    }

    private D m(A a10, D d10) {
        C1774a.f(a10.f11673b);
        A.b bVar = a10.f11673b.f11774d;
        if (bVar == null) {
            return d10;
        }
        p371y1.a.InterfaceC0589a interfaceC0589a = this.f49134h;
        InterfaceC1258b interfaceC1258b = this.f49135i;
        if (interfaceC0589a == null || interfaceC1258b == null) {
            p037c1.r.i("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d10;
        }
        interfaceC0589a.a(bVar);
        p037c1.r.i("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static D.a n(Class<? extends D.a> cls) {
        try {
            return cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static D.a o(Class<? extends D.a> cls, InterfaceC2176g.a aVar) {
        try {
            return cls.getConstructor(InterfaceC2176g.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // x1.D.a
    public D d(A a10) {
        C1774a.f(a10.f11673b);
        String scheme = a10.f11673b.f11771a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((D.a) C1774a.f(this.f49132f)).d(a10);
        }
        if (Objects.equals(a10.f11673b.f11772b, "application/x-image-uri")) {
            return new C3281v.b(S.c1(a10.f11673b.f11780j), (InterfaceC3279t) C1774a.f(this.f49133g)).d(a10);
        }
        A.h hVar = a10.f11673b;
        int iJ0 = S.J0(hVar.f11771a, hVar.f11772b);
        if (a10.f11673b.f11780j != -9223372036854775807L) {
            this.f49129c.p(1);
        }
        try {
            D.a aVarF = this.f49129c.f(iJ0);
            A.g.a aVarA = a10.f11675d.a();
            if (a10.f11675d.f11753a == -9223372036854775807L) {
                aVarA.k(this.f49137k);
            }
            if (a10.f11675d.f11756d == -3.4028235E38f) {
                aVarA.j(this.f49140n);
            }
            if (a10.f11675d.f11757e == -3.4028235E38f) {
                aVarA.h(this.f49141o);
            }
            if (a10.f11675d.f11754b == -9223372036854775807L) {
                aVarA.i(this.f49138l);
            }
            if (a10.f11675d.f11755c == -9223372036854775807L) {
                aVarA.g(this.f49139m);
            }
            A.g gVarF = aVarA.f();
            if (!gVarF.equals(a10.f11675d)) {
                a10 = a10.a().b(gVarF).a();
            }
            D d10 = aVarF.d(a10);
            AbstractC1093y<A.k> abstractC1093y = ((A.h) S.l(a10.f11673b)).f11777g;
            if (!abstractC1093y.isEmpty()) {
                D[] dArr = new D[abstractC1093y.size() + 1];
                dArr[0] = d10;
                for (int i10 = 0; i10 < abstractC1093y.size(); i10++) {
                    if (this.f49142p) {
                        final C1276u c1276uK = new C1276u.b().o0(abstractC1093y.get(i10).f11799b).e0(abstractC1093y.get(i10).f11800c).q0(abstractC1093y.get(i10).f11801d).m0(abstractC1093y.get(i10).f11802e).c0(abstractC1093y.get(i10).f11803f).a0(abstractC1093y.get(i10).f11804g).K();
                        W.b bVar = new W.b(this.f49130d, new u() { // from class: x1.l
                            @Override // G1.u
                            public final InterfaceC0715p[] d() {
                                return this.f49109b.k(c1276uK);
                            }
                        });
                        k kVar = this.f49136j;
                        if (kVar != null) {
                            bVar.f(kVar);
                        }
                        dArr[i10 + 1] = bVar.d(A.d(abstractC1093y.get(i10).f11798a.toString()));
                    } else {
                        g0.b bVar2 = new g0.b(this.f49130d);
                        k kVar2 = this.f49136j;
                        if (kVar2 != null) {
                            bVar2.b(kVar2);
                        }
                        dArr[i10 + 1] = bVar2.a(abstractC1093y.get(i10), -9223372036854775807L);
                    }
                }
                d10 = new O(dArr);
            }
            return m(a10, l(a10, d10));
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // x1.D.a
    @Deprecated
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public r b(boolean z10) {
        this.f49142p = z10;
        this.f49129c.r(z10);
        return this;
    }

    @Override // x1.D.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public r c(e.a aVar) {
        this.f49129c.m((e.a) C1774a.f(aVar));
        return this;
    }

    public r q(InterfaceC2176g.a aVar) {
        this.f49130d = aVar;
        this.f49129c.n(aVar);
        return this;
    }

    @Override // x1.D.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public r e(w wVar) {
        this.f49129c.o((w) C1774a.g(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // x1.D.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public r f(k kVar) {
        this.f49136j = (k) C1774a.g(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f49129c.q(kVar);
        return this;
    }

    public r t(p371y1.a.InterfaceC0589a interfaceC0589a, InterfaceC1258b interfaceC1258b) {
        this.f49134h = (p371y1.a.InterfaceC0589a) C1774a.f(interfaceC0589a);
        this.f49135i = (InterfaceC1258b) C1774a.f(interfaceC1258b);
        return this;
    }

    @Override // x1.D.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public r a(d2.r.a aVar) {
        this.f49131e = (d2.r.a) C1774a.f(aVar);
        this.f49129c.s(aVar);
        return this;
    }

    public r(InterfaceC2176g.a aVar) {
        this(aVar, new C0711l());
    }

    public r(InterfaceC2176g.a aVar, u uVar) {
        this.f49130d = aVar;
        g gVar = new g();
        this.f49131e = gVar;
        a aVar2 = new a(uVar, gVar);
        this.f49129c = aVar2;
        aVar2.n(aVar);
        this.f49137k = -9223372036854775807L;
        this.f49138l = -9223372036854775807L;
        this.f49139m = -9223372036854775807L;
        this.f49140n = -3.4028235E38f;
        this.f49141o = -3.4028235E38f;
        this.f49142p = true;
    }

    /* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
    private static final class b implements InterfaceC0715p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1276u f49152a;

        public b(C1276u c1276u) {
            this.f49152a = c1276u;
        }

        @Override // G1.InterfaceC0715p
        public void b(G1.r rVar) {
            O oE = rVar.e(0, 3);
            rVar.o(new J.b(-9223372036854775807L));
            rVar.g();
            oE.f(this.f49152a.a().o0("text/x-unknown").O(this.f49152a.f12337n).K());
        }

        @Override // G1.InterfaceC0715p
        public int g(InterfaceC0716q interfaceC0716q, I i10) {
            return interfaceC0716q.b(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // G1.InterfaceC0715p
        public boolean h(InterfaceC0716q interfaceC0716q) {
            return true;
        }

        @Override // G1.InterfaceC0715p
        public void release() {
        }

        @Override // G1.InterfaceC0715p
        public void c(long j10, long j11) {
        }
    }
}
