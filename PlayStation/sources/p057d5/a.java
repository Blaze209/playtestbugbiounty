package p057d5;

import L4.g;
import L4.i;
import L4.k;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import java.util.Map;
import java.util.concurrent.Executor;
import p041c5.d;
import p150j5.c;

/* JADX INFO: compiled from: AbstractDraweeController.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T, INFO> implements p150j5.a, p041c5.a.InterfaceC0284a, p135i5.a.InterfaceC0417a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Map<String, Object> f30948w = g.of("component_tag", "drawee");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map<String, Object> f30949x = g.of("origin", "memory_bitmap", "origin_sub", "shortcut");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Class<?> f30950y = a.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p041c5.a f30952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f30953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f30954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p135i5.a f30955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected d<INFO> f30956f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f30958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f30959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f30960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Object f30961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30965o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f30966p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f30967q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.facebook.datasource.c<T> f30968r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private T f30969s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Drawable f30972v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p041c5.c f30951a = p041c5.c.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected p345w5.d<INFO> f30957g = new p345w5.d<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f30970t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f30971u = false;

    /* JADX INFO: renamed from: d5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractDraweeController.java */
    class C0380a extends com.facebook.datasource.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f30973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f30974b;

        C0380a(String str, boolean z10) {
            this.f30973a = str;
            this.f30974b = z10;
        }

        @Override // com.facebook.datasource.b
        public void onFailureImpl(com.facebook.datasource.c<T> cVar) {
            a.this.L(this.f30973a, cVar, cVar.c(), true);
        }

        @Override // com.facebook.datasource.b
        public void onNewResultImpl(com.facebook.datasource.c<T> cVar) {
            boolean zB = cVar.b();
            boolean zE = cVar.e();
            float fD = cVar.d();
            T result = cVar.getResult();
            if (result != null) {
                a.this.N(this.f30973a, cVar, result, fD, zB, this.f30974b, zE);
            } else if (zB) {
                a.this.L(this.f30973a, cVar, new NullPointerException(), true);
            }
        }

        @Override // com.facebook.datasource.b, com.facebook.datasource.e
        public void onProgressUpdate(com.facebook.datasource.c<T> cVar) {
            boolean zB = cVar.b();
            a.this.O(this.f30973a, cVar, cVar.d(), zB);
        }
    }

    /* JADX INFO: compiled from: AbstractDraweeController.java */
    private static class b<INFO> extends f<INFO> {
        private b() {
        }

        public static <INFO> b<INFO> e(d<? super INFO> dVar, d<? super INFO> dVar2) {
            if (V5.b.d()) {
                V5.b.a("AbstractDraweeController#createInternal");
            }
            b<INFO> bVar = new b<>();
            bVar.a(dVar);
            bVar.a(dVar2);
            if (V5.b.d()) {
                V5.b.b();
            }
            return bVar;
        }
    }

    public a(p041c5.a aVar, Executor executor, String str, Object obj) {
        this.f30952b = aVar;
        this.f30953c = executor;
        C(str, obj);
    }

    private c B() {
        c cVar = this.f30958h;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.f30961k);
    }

    private synchronized void C(String str, Object obj) {
        p041c5.a aVar;
        try {
            if (V5.b.d()) {
                V5.b.a("AbstractDraweeController#init");
            }
            this.f30951a.b(c5.c.a.ON_INIT_CONTROLLER);
            if (!this.f30970t && (aVar = this.f30952b) != null) {
                aVar.a(this);
            }
            this.f30962l = false;
            this.f30964n = false;
            Q();
            this.f30966p = false;
            d dVar = this.f30954d;
            if (dVar != null) {
                dVar.a();
            }
            p135i5.a aVar2 = this.f30955e;
            if (aVar2 != null) {
                aVar2.a();
                this.f30955e.f(this);
            }
            d<INFO> dVar2 = this.f30956f;
            if (dVar2 instanceof b) {
                ((b) dVar2).c();
            } else {
                this.f30956f = null;
            }
            c cVar = this.f30958h;
            if (cVar != null) {
                cVar.reset();
                this.f30958h.a(null);
                this.f30958h = null;
            }
            this.f30959i = null;
            if (M4.a.w(2)) {
                M4.a.A(f30950y, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f30960j, str);
            }
            this.f30960j = str;
            this.f30961k = obj;
            if (V5.b.d()) {
                V5.b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean E(String str, com.facebook.datasource.c<T> cVar) {
        if (cVar == null && this.f30968r == null) {
            return true;
        }
        return str.equals(this.f30960j) && cVar == this.f30968r && this.f30963m;
    }

    private void G(String str, Throwable th) {
        if (M4.a.w(2)) {
            M4.a.B(f30950y, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.f30960j, str, th);
        }
    }

    private void H(String str, T t10) {
        if (M4.a.w(2)) {
            M4.a.C(f30950y, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.f30960j, str, w(t10), Integer.valueOf(x(t10)));
        }
    }

    private w5.b.a I(com.facebook.datasource.c<T> cVar, INFO info, Uri uri) {
        return J(cVar == null ? null : cVar.getExtras(), K(info), uri);
    }

    private w5.b.a J(Map<String, Object> map, Map<String, Object> map2, Uri uri) {
        String str;
        PointF pointFL;
        c cVar = this.f30958h;
        if (cVar instanceof p120h5.a) {
            p120h5.a aVar = (p120h5.a) cVar;
            String strValueOf = String.valueOf(aVar.m());
            pointFL = aVar.l();
            str = strValueOf;
        } else {
            str = null;
            pointFL = null;
        }
        return p330v5.b.a(f30948w, f30949x, map, null, t(), str, pointFL, map2, o(), F(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(String str, com.facebook.datasource.c<T> cVar, Throwable th, boolean z10) {
        Drawable drawable;
        if (V5.b.d()) {
            V5.b.a("AbstractDraweeController#onFailureInternal");
        }
        if (!E(str, cVar)) {
            G("ignore_old_datasource @ onFailure", th);
            cVar.close();
            if (V5.b.d()) {
                V5.b.b();
                return;
            }
            return;
        }
        this.f30951a.b(z10 ? c5.c.a.ON_DATASOURCE_FAILURE : c5.c.a.ON_DATASOURCE_FAILURE_INT);
        if (z10) {
            G("final_failed @ onFailure", th);
            this.f30968r = null;
            this.f30965o = true;
            c cVar2 = this.f30958h;
            if (cVar2 != null) {
                if (this.f30966p && (drawable = this.f30972v) != null) {
                    cVar2.f(drawable, 1.0f, true);
                } else if (g0()) {
                    cVar2.b(th);
                } else {
                    cVar2.c(th);
                }
            }
            T(th, cVar);
        } else {
            G("intermediate_failed @ onFailure", th);
            U(th);
        }
        if (V5.b.d()) {
            V5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(String str, com.facebook.datasource.c<T> cVar, T t10, float f10, boolean z10, boolean z11, boolean z12) {
        try {
            if (V5.b.d()) {
                V5.b.a("AbstractDraweeController#onNewResultInternal");
            }
            if (!E(str, cVar)) {
                H("ignore_old_datasource @ onNewResult", t10);
                R(t10);
                cVar.close();
                if (V5.b.d()) {
                    V5.b.b();
                    return;
                }
                return;
            }
            this.f30951a.b(z10 ? c5.c.a.ON_DATASOURCE_RESULT : c5.c.a.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableL = l(t10);
                T t11 = this.f30969s;
                Drawable drawable = this.f30972v;
                this.f30969s = t10;
                this.f30972v = drawableL;
                try {
                    if (z10) {
                        H("set_final_result @ onNewResult", t10);
                        this.f30968r = null;
                        B().f(drawableL, 1.0f, z11);
                        Y(str, t10, cVar);
                    } else if (z12) {
                        H("set_temporary_result @ onNewResult", t10);
                        B().f(drawableL, 1.0f, z11);
                        Y(str, t10, cVar);
                    } else {
                        H("set_intermediate_result @ onNewResult", t10);
                        B().f(drawableL, f10, z11);
                        V(str, t10);
                    }
                    if (drawable != null && drawable != drawableL) {
                        P(drawable);
                    }
                    if (t11 != null && t11 != t10) {
                        H("release_previous_result @ onNewResult", t11);
                        R(t11);
                    }
                    if (V5.b.d()) {
                        V5.b.b();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableL) {
                        P(drawable);
                    }
                    if (t11 != null && t11 != t10) {
                        H("release_previous_result @ onNewResult", t11);
                        R(t11);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                H("drawable_failed @ onNewResult", t10);
                R(t10);
                L(str, cVar, e10, z10);
                if (V5.b.d()) {
                    V5.b.b();
                }
            }
        } catch (Throwable th2) {
            if (V5.b.d()) {
                V5.b.b();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(String str, com.facebook.datasource.c<T> cVar, float f10, boolean z10) {
        if (!E(str, cVar)) {
            G("ignore_old_datasource @ onProgress", null);
            cVar.close();
        } else {
            if (z10) {
                return;
            }
            this.f30958h.d(f10, false);
        }
    }

    private void Q() {
        Map<String, Object> extras;
        boolean z10 = this.f30963m;
        this.f30963m = false;
        this.f30965o = false;
        com.facebook.datasource.c<T> cVar = this.f30968r;
        Map<String, Object> map = null;
        if (cVar != null) {
            extras = cVar.getExtras();
            this.f30968r.close();
            this.f30968r = null;
        } else {
            extras = null;
        }
        Drawable drawable = this.f30972v;
        if (drawable != null) {
            P(drawable);
        }
        if (this.f30967q != null) {
            this.f30967q = null;
        }
        this.f30972v = null;
        T t10 = this.f30969s;
        if (t10 != null) {
            Map<String, Object> mapK = K(y(t10));
            H("release", this.f30969s);
            R(this.f30969s);
            this.f30969s = null;
            map = mapK;
        }
        if (z10) {
            W(extras, map);
        }
    }

    private void T(Throwable th, com.facebook.datasource.c<T> cVar) {
        w5.b.a aVarI = I(cVar, null, null);
        p().k(this.f30960j, th);
        q().A(this.f30960j, th, aVarI);
    }

    private void U(Throwable th) {
        p().q(this.f30960j, th);
        q().t(this.f30960j);
    }

    private void V(String str, T t10) {
        INFO infoY = y(t10);
        p().b(str, infoY);
        q().b(str, infoY);
    }

    private void W(Map<String, Object> map, Map<String, Object> map2) {
        p().m(this.f30960j);
        q().I(this.f30960j, J(map, map2, null));
    }

    private void Y(String str, T t10, com.facebook.datasource.c<T> cVar) {
        INFO infoY = y(t10);
        p().g(str, infoY, m());
        q().D(str, infoY, I(cVar, infoY, null));
    }

    private boolean g0() {
        d dVar;
        return this.f30965o && (dVar = this.f30954d) != null && dVar.e();
    }

    private Rect t() {
        c cVar = this.f30958h;
        if (cVar == null) {
            return null;
        }
        return cVar.getBounds();
    }

    protected d A() {
        if (this.f30954d == null) {
            this.f30954d = new d();
        }
        return this.f30954d;
    }

    protected void D(String str, Object obj) {
        C(str, obj);
        this.f30970t = false;
        this.f30971u = false;
    }

    protected boolean F() {
        return this.f30971u;
    }

    public abstract Map<String, Object> K(INFO info);

    protected abstract void P(Drawable drawable);

    protected abstract void R(T t10);

    public void S(p345w5.b<INFO> bVar) {
        this.f30957g.T(bVar);
    }

    protected void X(com.facebook.datasource.c<T> cVar, INFO info) {
        p().p(this.f30960j, this.f30961k);
        q().p(this.f30960j, this.f30961k, I(cVar, info, z()));
    }

    public void Z(String str) {
        this.f30967q = str;
    }

    @Override // p150j5.a
    public void a() {
        if (V5.b.d()) {
            V5.b.a("AbstractDraweeController#onDetach");
        }
        if (M4.a.w(2)) {
            M4.a.z(f30950y, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.f30960j);
        }
        this.f30951a.b(c5.c.a.ON_DETACH_CONTROLLER);
        this.f30962l = false;
        this.f30952b.d(this);
        if (V5.b.d()) {
            V5.b.b();
        }
    }

    protected void a0(Drawable drawable) {
        this.f30959i = drawable;
        c cVar = this.f30958h;
        if (cVar != null) {
            cVar.a(drawable);
        }
    }

    @Override // p150j5.a
    public p150j5.b b() {
        return this.f30958h;
    }

    @Override // p150j5.a
    public boolean c(MotionEvent motionEvent) {
        if (M4.a.w(2)) {
            M4.a.A(f30950y, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.f30960j, motionEvent);
        }
        p135i5.a aVar = this.f30955e;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b() && !f0()) {
            return false;
        }
        this.f30955e.d(motionEvent);
        return true;
    }

    protected void c0(p135i5.a aVar) {
        this.f30955e = aVar;
        if (aVar != null) {
            aVar.f(this);
        }
    }

    @Override // p135i5.a.InterfaceC0417a
    public boolean d() {
        if (M4.a.w(2)) {
            M4.a.z(f30950y, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.f30960j);
        }
        if (!g0()) {
            return false;
        }
        this.f30954d.b();
        this.f30958h.reset();
        h0();
        return true;
    }

    protected void d0(boolean z10) {
        this.f30971u = z10;
    }

    @Override // p150j5.a
    public void e() {
        if (V5.b.d()) {
            V5.b.a("AbstractDraweeController#onAttach");
        }
        if (M4.a.w(2)) {
            M4.a.A(f30950y, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.f30960j, this.f30963m ? "request already submitted" : "request needs submit");
        }
        this.f30951a.b(c5.c.a.ON_ATTACH_CONTROLLER);
        k.g(this.f30958h);
        this.f30952b.a(this);
        this.f30962l = true;
        if (!this.f30963m) {
            h0();
        }
        if (V5.b.d()) {
            V5.b.b();
        }
    }

    protected void e0(boolean z10) {
        this.f30966p = z10;
    }

    @Override // p150j5.a
    public void f(p150j5.b bVar) {
        if (M4.a.w(2)) {
            M4.a.A(f30950y, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f30960j, bVar);
        }
        this.f30951a.b(bVar != null ? c5.c.a.ON_SET_HIERARCHY : c5.c.a.ON_CLEAR_HIERARCHY);
        if (this.f30963m) {
            this.f30952b.a(this);
            release();
        }
        c cVar = this.f30958h;
        if (cVar != null) {
            cVar.a(null);
            this.f30958h = null;
        }
        if (bVar != null) {
            k.b(Boolean.valueOf(bVar instanceof c));
            c cVar2 = (c) bVar;
            this.f30958h = cVar2;
            cVar2.a(this.f30959i);
        }
    }

    protected boolean f0() {
        return g0();
    }

    protected void h0() {
        if (V5.b.d()) {
            V5.b.a("AbstractDraweeController#submitRequest");
        }
        T tN = n();
        if (tN != null) {
            if (V5.b.d()) {
                V5.b.a("AbstractDraweeController#submitRequest->cache");
            }
            this.f30968r = null;
            this.f30963m = true;
            this.f30965o = false;
            this.f30951a.b(c5.c.a.ON_SUBMIT_CACHE_HIT);
            X(this.f30968r, y(tN));
            M(this.f30960j, tN);
            N(this.f30960j, this.f30968r, tN, 1.0f, true, true, true);
            if (V5.b.d()) {
                V5.b.b();
            }
            if (V5.b.d()) {
                V5.b.b();
                return;
            }
            return;
        }
        this.f30951a.b(c5.c.a.ON_DATASOURCE_SUBMIT);
        this.f30958h.d(0.0f, true);
        this.f30963m = true;
        this.f30965o = false;
        com.facebook.datasource.c<T> cVarS = s();
        this.f30968r = cVarS;
        X(cVarS, null);
        if (M4.a.w(2)) {
            M4.a.A(f30950y, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.f30960j, Integer.valueOf(System.identityHashCode(this.f30968r)));
        }
        this.f30968r.f(new C0380a(this.f30960j, this.f30968r.a()), this.f30953c);
        if (V5.b.d()) {
            V5.b.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(d<? super INFO> dVar) {
        k.g(dVar);
        d<INFO> dVar2 = this.f30956f;
        if (dVar2 instanceof b) {
            ((b) dVar2).a(dVar);
        } else if (dVar2 != null) {
            this.f30956f = b.e(dVar2, dVar);
        } else {
            this.f30956f = dVar;
        }
    }

    public void k(p345w5.b<INFO> bVar) {
        this.f30957g.S(bVar);
    }

    protected abstract Drawable l(T t10);

    public Animatable m() {
        Object obj = this.f30972v;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    protected T n() {
        return null;
    }

    public Object o() {
        return this.f30961k;
    }

    protected d<INFO> p() {
        d<INFO> dVar = this.f30956f;
        return dVar == null ? c.a() : dVar;
    }

    protected p345w5.b<INFO> q() {
        return this.f30957g;
    }

    protected Drawable r() {
        return this.f30959i;
    }

    @Override // p041c5.a.InterfaceC0284a
    public void release() {
        this.f30951a.b(c5.c.a.ON_RELEASE_CONTROLLER);
        d dVar = this.f30954d;
        if (dVar != null) {
            dVar.c();
        }
        p135i5.a aVar = this.f30955e;
        if (aVar != null) {
            aVar.e();
        }
        c cVar = this.f30958h;
        if (cVar != null) {
            cVar.reset();
        }
        Q();
    }

    protected abstract com.facebook.datasource.c<T> s();

    public String toString() {
        return i.b(this).c("isAttached", this.f30962l).c("isRequestSubmitted", this.f30963m).c("hasFetchFailed", this.f30965o).a("fetchedImage", x(this.f30969s)).b("events", this.f30951a.toString()).toString();
    }

    protected p135i5.a u() {
        return this.f30955e;
    }

    public String v() {
        return this.f30960j;
    }

    protected String w(T t10) {
        return t10 != null ? t10.getClass().getSimpleName() : "<null>";
    }

    protected int x(T t10) {
        return System.identityHashCode(t10);
    }

    protected abstract INFO y(T t10);

    protected Uri z() {
        return null;
    }

    public void b0(e eVar) {
    }

    protected void M(String str, T t10) {
    }
}
