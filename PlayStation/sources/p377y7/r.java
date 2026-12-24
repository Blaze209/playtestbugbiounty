package p377y7;

import A7.b;
import B7.a;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p272r7.h;
import p272r7.i;
import p272r7.o;
import p287s7.e;
import p287s7.f;
import p287s7.g;
import p287s7.m;
import p317u7.c;
import p392z7.AbstractC3358k;
import p392z7.InterfaceC3350c;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f49944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f49945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC3351d f49946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f49947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f49948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f49949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f49950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f49951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC3350c f49952i;

    public r(Context context, e eVar, InterfaceC3351d interfaceC3351d, x xVar, Executor executor, b bVar, a aVar, a aVar2, InterfaceC3350c interfaceC3350c) {
        this.f49944a = context;
        this.f49945b = eVar;
        this.f49946c = interfaceC3351d;
        this.f49947d = xVar;
        this.f49948e = executor;
        this.f49949f = bVar;
        this.f49950g = aVar;
        this.f49951h = aVar2;
        this.f49952i = interfaceC3350c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean l(o oVar) {
        return Boolean.valueOf(this.f49946c.z(oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable m(o oVar) {
        return this.f49946c.P0(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable, o oVar, long j10) {
        this.f49946c.y1(iterable);
        this.f49946c.G(oVar, this.f49950g.a() + j10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Iterable iterable) {
        this.f49946c.w(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p() {
        this.f49952i.c();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f49952i.t(((Integer) entry.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(o oVar, long j10) {
        this.f49946c.G(oVar, this.f49950g.a() + j10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s(o oVar, int i10) {
        this.f49947d.a(oVar, i10 + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(final o oVar, final int i10, Runnable runnable) {
        try {
            try {
                b bVar = this.f49949f;
                final InterfaceC3351d interfaceC3351d = this.f49946c;
                Objects.requireNonNull(interfaceC3351d);
                bVar.b(new b.a() { // from class: y7.i
                    @Override // A7.b.a
                    public final Object c() {
                        return Integer.valueOf(interfaceC3351d.g());
                    }
                });
                if (k()) {
                    u(oVar, i10);
                } else {
                    this.f49949f.b(new b.a() { // from class: y7.j
                        @Override // A7.b.a
                        public final Object c() {
                            return this.f49925a.s(oVar, i10);
                        }
                    });
                }
            } catch (A7.a unused) {
                this.f49947d.a(oVar, i10 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    public i j(m mVar) {
        b bVar = this.f49949f;
        final InterfaceC3350c interfaceC3350c = this.f49952i;
        Objects.requireNonNull(interfaceC3350c);
        return mVar.b(i.a().i(this.f49950g.a()).k(this.f49951h.a()).j("GDT_CLIENT_METRICS").h(new h(p242p7.c.b("proto"), ((p317u7.a) bVar.b(new b.a() { // from class: y7.h
            @Override // A7.b.a
            public final Object c() {
                return interfaceC3350c.p();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f49944a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public g u(final o oVar, int i10) {
        g gVarA;
        m mVarA = this.f49945b.a(oVar.b());
        long jMax = 0;
        g gVarE = g.e(0L);
        while (true) {
            final long j10 = jMax;
            while (true) {
                if (!((Boolean) this.f49949f.b(new b.a() { // from class: y7.k
                    @Override // A7.b.a
                    public final Object c() {
                        return this.f49928a.l(oVar);
                    }
                })).booleanValue()) {
                    this.f49949f.b(new b.a() { // from class: y7.q
                        @Override // A7.b.a
                        public final Object c() {
                            return this.f49941a.r(oVar, j10);
                        }
                    });
                    return gVarE;
                }
                final Iterable iterable = (Iterable) this.f49949f.b(new b.a() { // from class: y7.l
                    @Override // A7.b.a
                    public final Object c() {
                        return this.f49930a.m(oVar);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return gVarE;
                }
                if (mVarA == null) {
                    p332v7.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                    gVarA = g.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((AbstractC3358k) it.next()).b());
                    }
                    if (oVar.e()) {
                        arrayList.add(j(mVarA));
                    }
                    gVarA = mVarA.a(f.a().b(arrayList).c(oVar.c()).a());
                }
                gVarE = gVarA;
                if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                    this.f49949f.b(new b.a() { // from class: y7.m
                        @Override // A7.b.a
                        public final Object c() {
                            return this.f49932a.n(iterable, oVar, j10);
                        }
                    });
                    this.f49947d.b(oVar, i10 + 1, true);
                    return gVarE;
                }
                this.f49949f.b(new b.a() { // from class: y7.n
                    @Override // A7.b.a
                    public final Object c() {
                        return this.f49936a.o(iterable);
                    }
                });
                if (gVarE.c() == g.a.OK) {
                    break;
                }
                if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String strJ = ((AbstractC3358k) it2.next()).b().j();
                        if (map.containsKey(strJ)) {
                            map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                        } else {
                            map.put(strJ, 1);
                        }
                    }
                    this.f49949f.b(new b.a() { // from class: y7.p
                        @Override // A7.b.a
                        public final Object c() {
                            return this.f49939a.q(map);
                        }
                    });
                }
            }
            jMax = Math.max(j10, gVarE.b());
            if (oVar.e()) {
                this.f49949f.b(new b.a() { // from class: y7.o
                    @Override // A7.b.a
                    public final Object c() {
                        return this.f49938a.p();
                    }
                });
            }
        }
    }

    public void v(final o oVar, final int i10, final Runnable runnable) {
        this.f49948e.execute(new Runnable() { // from class: y7.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f49919q.t(oVar, i10, runnable);
            }
        });
    }
}
