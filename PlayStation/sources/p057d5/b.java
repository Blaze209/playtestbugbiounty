package p057d5;

import L4.i;
import L4.k;
import L4.n;
import android.content.Context;
import android.graphics.drawable.Animatable;
import com.facebook.datasource.f;
import com.facebook.datasource.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p057d5.b;
import p150j5.d;

/* JADX INFO: compiled from: AbstractDraweeControllerBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<BUILDER extends b<BUILDER, REQUEST, IMAGE, INFO>, REQUEST, IMAGE, INFO> implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final d<Object> f30976q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final NullPointerException f30977r = new NullPointerException("No image request was specified!");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final AtomicLong f30978s = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<d> f30980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<p345w5.b> f30981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f30982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private REQUEST f30983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private REQUEST f30984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private REQUEST[] f30985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f30986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n<com.facebook.datasource.c<IMAGE>> f30987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d<? super INFO> f30988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f30989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30992n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f30993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p150j5.a f30994p;

    /* JADX INFO: compiled from: AbstractDraweeControllerBuilder.java */
    class a extends p057d5.c<Object> {
        a() {
        }

        @Override // p057d5.c, p057d5.d
        public void g(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    /* JADX INFO: renamed from: d5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractDraweeControllerBuilder.java */
    class C0381b implements n<com.facebook.datasource.c<IMAGE>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p150j5.a f30995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f30996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f30997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f30998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f30999e;

        C0381b(p150j5.a aVar, String str, Object obj, Object obj2, c cVar) {
            this.f30995a = aVar;
            this.f30996b = str;
            this.f30997c = obj;
            this.f30998d = obj2;
            this.f30999e = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // L4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.datasource.c<IMAGE> get() {
            return b.this.j(this.f30995a, this.f30996b, this.f30997c, this.f30998d, this.f30999e);
        }

        public String toString() {
            return i.b(this).b("request", this.f30997c.toString()).toString();
        }
    }

    /* JADX INFO: compiled from: AbstractDraweeControllerBuilder.java */
    public enum c {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    protected b(Context context, Set<d> set, Set<p345w5.b> set2) {
        this.f30979a = context;
        this.f30980b = set;
        this.f30981c = set2;
        t();
    }

    protected static String f() {
        return String.valueOf(f30978s.getAndIncrement());
    }

    private void t() {
        this.f30982d = null;
        this.f30983e = null;
        this.f30984f = null;
        this.f30985g = null;
        this.f30986h = true;
        this.f30988j = null;
        this.f30989k = false;
        this.f30990l = false;
        this.f30992n = false;
        this.f30994p = null;
        this.f30993o = null;
    }

    public BUILDER A() {
        t();
        return (BUILDER) s();
    }

    public BUILDER B(boolean z10) {
        this.f30990l = z10;
        return (BUILDER) s();
    }

    public BUILDER C(Object obj) {
        this.f30982d = obj;
        return (BUILDER) s();
    }

    public BUILDER D(d<? super INFO> dVar) {
        this.f30988j = dVar;
        return (BUILDER) s();
    }

    public BUILDER E(REQUEST request) {
        this.f30983e = request;
        return (BUILDER) s();
    }

    public BUILDER F(REQUEST request) {
        this.f30984f = request;
        return (BUILDER) s();
    }

    @Override // p150j5.d
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public BUILDER a(p150j5.a aVar) {
        this.f30994p = aVar;
        return (BUILDER) s();
    }

    protected void H() {
        boolean z10 = true;
        k.j(this.f30985g == null || this.f30983e == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.f30987i != null && (this.f30985g != null || this.f30983e != null || this.f30984f != null)) {
            z10 = false;
        }
        k.j(z10, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    @Override // p150j5.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public p057d5.a b() {
        REQUEST request;
        H();
        if (this.f30983e == null && this.f30985g == null && (request = this.f30984f) != null) {
            this.f30983e = request;
            this.f30984f = null;
        }
        return e();
    }

    protected p057d5.a e() {
        if (V5.b.d()) {
            V5.b.a("AbstractDraweeControllerBuilder#buildController");
        }
        p057d5.a aVarY = y();
        aVarY.d0(u());
        aVarY.e0(r());
        aVarY.Z(h());
        i();
        aVarY.b0(null);
        x(aVarY);
        v(aVarY);
        if (V5.b.d()) {
            V5.b.b();
        }
        return aVarY;
    }

    public Object g() {
        return this.f30982d;
    }

    public String h() {
        return this.f30993o;
    }

    public e i() {
        return null;
    }

    protected abstract com.facebook.datasource.c<IMAGE> j(p150j5.a aVar, String str, REQUEST request, Object obj, c cVar);

    protected n<com.facebook.datasource.c<IMAGE>> k(p150j5.a aVar, String str, REQUEST request) {
        return l(aVar, str, request, c.FULL_FETCH);
    }

    protected n<com.facebook.datasource.c<IMAGE>> l(p150j5.a aVar, String str, REQUEST request, c cVar) {
        return new C0381b(aVar, str, request, g(), cVar);
    }

    protected n<com.facebook.datasource.c<IMAGE>> m(p150j5.a aVar, String str, REQUEST[] requestArr, boolean z10) {
        ArrayList arrayList = new ArrayList(requestArr.length * 2);
        if (z10) {
            for (REQUEST request : requestArr) {
                arrayList.add(l(aVar, str, request, c.BITMAP_MEMORY_CACHE));
            }
        }
        for (REQUEST request2 : requestArr) {
            arrayList.add(k(aVar, str, request2));
        }
        return f.b(arrayList);
    }

    public REQUEST[] n() {
        return this.f30985g;
    }

    public REQUEST o() {
        return this.f30983e;
    }

    public REQUEST p() {
        return this.f30984f;
    }

    public p150j5.a q() {
        return this.f30994p;
    }

    public boolean r() {
        return this.f30991m;
    }

    public boolean u() {
        return this.f30992n;
    }

    protected void v(p057d5.a aVar) {
        Set<d> set = this.f30980b;
        if (set != null) {
            Iterator<d> it = set.iterator();
            while (it.hasNext()) {
                aVar.j(it.next());
            }
        }
        Set<p345w5.b> set2 = this.f30981c;
        if (set2 != null) {
            Iterator<p345w5.b> it2 = set2.iterator();
            while (it2.hasNext()) {
                aVar.k(it2.next());
            }
        }
        d<? super INFO> dVar = this.f30988j;
        if (dVar != null) {
            aVar.j(dVar);
        }
        if (this.f30990l) {
            aVar.j(f30976q);
        }
    }

    protected void w(p057d5.a aVar) {
        if (aVar.u() == null) {
            aVar.c0(p135i5.a.c(this.f30979a));
        }
    }

    protected void x(p057d5.a aVar) {
        if (this.f30989k) {
            aVar.A().d(this.f30989k);
            w(aVar);
        }
    }

    protected abstract p057d5.a y();

    protected n<com.facebook.datasource.c<IMAGE>> z(p150j5.a aVar, String str) {
        n<com.facebook.datasource.c<IMAGE>> nVarM;
        n<com.facebook.datasource.c<IMAGE>> nVar = this.f30987i;
        if (nVar != null) {
            return nVar;
        }
        REQUEST request = this.f30983e;
        if (request != null) {
            nVarM = k(aVar, str, request);
        } else {
            REQUEST[] requestArr = this.f30985g;
            nVarM = requestArr != null ? m(aVar, str, requestArr, this.f30986h) : null;
        }
        if (nVarM != null && this.f30984f != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(nVarM);
            arrayList.add(k(aVar, str, this.f30984f));
            nVarM = h.c(arrayList, false);
        }
        return nVarM == null ? com.facebook.datasource.d.a(f30977r) : nVarM;
    }

    protected final BUILDER s() {
        return this;
    }
}
