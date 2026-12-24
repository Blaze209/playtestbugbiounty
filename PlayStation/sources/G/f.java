package G;

import A.AbstractC0603a;
import A.AbstractC0636q0;
import A.B;
import A.C0639s0;
import A.F;
import A.G;
import A.G0;
import A.I;
import A.J;
import A.O0;
import A.W0;
import A.X0;
import A.Z;
import A.Z0;
import A.e1;
import A.q1;
import A.r1;
import D.t;
import L.a0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p354x.AbstractC3243k;
import p354x.C;
import p354x.C3236g0;
import p354x.InterfaceC3239i;
import p354x.InterfaceC3241j;
import p354x.InterfaceC3250o;
import p354x.J0;
import p354x.K0;
import p354x.L0;
import p354x.X;
import p354x.r0;

/* JADX INFO: compiled from: CameraUseCaseAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC3239i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p369y.a f2630A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private L0 f2631B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final B f2633D;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private K0 f2637H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private P.h f2638I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final W0 f2639J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final X0 f2640K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final X0 f2641L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final p354x.B f2642M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final p354x.B f2643N;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final J f2645q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final J f2646u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final G f2647v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final r1 f2648w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b f2649x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List<K0> f2650y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List<K0> f2651z = new ArrayList();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List<AbstractC3243k> f2632C = Collections.emptyList();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Object f2634E = new Object();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f2635F = true;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Z f2636G = null;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final J.e f2644O = new J.e();

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    public static final class a extends Exception {
        public a(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    public static abstract class b {
        public static b a(String str, AbstractC0636q0 abstractC0636q0) {
            return new G.a(str, abstractC0636q0);
        }

        public abstract AbstractC0636q0 b();

        public abstract String c();
    }

    /* JADX INFO: compiled from: CameraUseCaseAdapter.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        q1<?> f2652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        q1<?> f2653b;

        c(q1<?> q1Var, q1<?> q1Var2) {
            this.f2652a = q1Var;
            this.f2653b = q1Var2;
        }
    }

    public f(J j10, J j11, X0 x10, X0 x11, p354x.B b10, p354x.B b11, p369y.a aVar, G g10, r1 r1Var) {
        this.f2645q = j10;
        this.f2646u = j11;
        this.f2642M = b10;
        this.f2643N = b11;
        this.f2630A = aVar;
        this.f2647v = g10;
        this.f2648w = r1Var;
        B bY = x10.y();
        this.f2633D = bY;
        this.f2639J = new W0(j10.h(), bY.T(null));
        this.f2640K = x10;
        this.f2641L = x11;
        this.f2649x = B(x10, x11);
    }

    public static b B(X0 x10, X0 x11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(x10.e());
        sb2.append(x11 == null ? "" : x11.e());
        return b.a(sb2.toString(), x10.y().Q());
    }

    private static q1<?> C(r1 r1Var, P.h hVar) {
        q1<?> q1VarL = new r0.a().e().l(false, r1Var);
        if (q1VarL == null) {
            return null;
        }
        G0 g10 = G0.g0(q1VarL);
        g10.h0(m.f2671I);
        return hVar.A(g10).c();
    }

    private int E() {
        synchronized (this.f2634E) {
            try {
                return this.f2630A.a() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Map<K0, c> F(Collection<K0> collection, r1 r1Var, r1 r1Var2) {
        HashMap map = new HashMap();
        for (K0 k10 : collection) {
            map.put(k10, new c(P.h.u0(k10) ? C(r1Var, (P.h) k10) : k10.l(false, r1Var), k10.l(true, r1Var2)));
        }
        return map;
    }

    private int H(boolean z10) {
        int iG;
        synchronized (this.f2634E) {
            try {
                Iterator<AbstractC3243k> it = this.f2632C.iterator();
                AbstractC3243k abstractC3243k = null;
                while (true) {
                    iG = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC3243k next = it.next();
                    if (a0.b(next.g()) > 1) {
                        p340w0.f.j(abstractC3243k == null, "Can only have one sharing effect.");
                        abstractC3243k = next;
                    }
                }
                if (abstractC3243k != null) {
                    iG = abstractC3243k.g();
                }
                if (z10) {
                    iG |= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iG;
    }

    private Set<K0> I(Collection<K0> collection, boolean z10) {
        HashSet hashSet = new HashSet();
        int iH = H(z10);
        for (K0 k10 : collection) {
            p340w0.f.b(!P.h.u0(k10), "Only support one level of sharing for now.");
            if (k10.C(iH)) {
                hashSet.add(k10);
            }
        }
        return hashSet;
    }

    private boolean K() {
        boolean z10;
        synchronized (this.f2634E) {
            z10 = this.f2633D.T(null) != null;
        }
        return z10;
    }

    private static boolean L(e1 e1Var, Z0 z10) {
        Z zD = e1Var.d();
        Z zF = z10.f();
        if (zD.c().size() != z10.f().c().size()) {
            return true;
        }
        for (Z.a<?> aVar : zD.c()) {
            if (!zF.b(aVar) || !Objects.equals(zF.f(aVar), zD.f(aVar))) {
                return true;
            }
        }
        return false;
    }

    private static boolean M(Collection<K0> collection) {
        Iterator<K0> it = collection.iterator();
        while (it.hasNext()) {
            if (U(it.next().k().k())) {
                return true;
            }
        }
        return false;
    }

    private static boolean N(Collection<K0> collection) {
        for (K0 k10 : collection) {
            if (T(k10)) {
                q1<?> q1VarK = k10.k();
                Z.a<?> aVar = C0639s0.f353P;
                if (q1VarK.b(aVar) && ((Integer) p340w0.f.g((Integer) q1VarK.f(aVar))).intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean O(Collection<K0> collection) {
        for (K0 k10 : collection) {
            if (T(k10)) {
                q1<?> q1VarK = k10.k();
                Z.a<?> aVar = C0639s0.f353P;
                if (q1VarK.b(aVar) && ((Integer) p340w0.f.g((Integer) q1VarK.f(aVar))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean P(Collection<K0> collection) {
        Iterator<K0> it = collection.iterator();
        while (it.hasNext()) {
            if (X(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean Q() {
        boolean z10;
        synchronized (this.f2634E) {
            z10 = true;
            if (this.f2633D.E() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    private static boolean R(Collection<K0> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (K0 k10 : collection) {
            if (V(k10) || P.h.u0(k10)) {
                z10 = true;
            } else if (T(k10)) {
                z11 = true;
            }
        }
        return z10 && !z11;
    }

    private static boolean S(Collection<K0> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (K0 k10 : collection) {
            if (V(k10) || P.h.u0(k10)) {
                z11 = true;
            } else if (T(k10)) {
                z10 = true;
            }
        }
        return z10 && !z11;
    }

    private static boolean T(K0 k10) {
        return k10 instanceof X;
    }

    private static boolean U(C c10) {
        return (c10.a() == 10) || (c10.b() != 1 && c10.b() != 0);
    }

    private static boolean V(K0 k10) {
        return k10 instanceof r0;
    }

    static boolean W(Collection<K0> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (K0 k10 : collection) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (k10.C(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    private static boolean X(K0 k10) {
        if (k10 != null) {
            if (k10.k().b(q1.f312C)) {
                return k10.k().F() == r1.b.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", k10 + " UseCase does not have capture type.");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y(Surface surface, SurfaceTexture surfaceTexture, J0.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z(J0 j10) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(j10.p().getWidth(), j10.p().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        j10.D(surface, E.c.b(), new p340w0.a() { // from class: G.e
            @Override // p340w0.a
            public final void accept(Object obj) {
                f.Y(surface, surfaceTexture, (J0.g) obj);
            }
        });
    }

    private void b0() {
        synchronized (this.f2634E) {
            try {
                if (this.f2636G != null) {
                    this.f2645q.h().h(this.f2636G);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static List<AbstractC3243k> d0(List<AbstractC3243k> list, Collection<K0> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (K0 k10 : collection) {
            k10.T(null);
            for (AbstractC3243k abstractC3243k : list) {
                if (k10.C(abstractC3243k.g())) {
                    p340w0.f.j(k10.m() == null, k10 + " already has effect" + k10.m());
                    k10.T(abstractC3243k);
                    arrayList.remove(abstractC3243k);
                }
            }
        }
        return arrayList;
    }

    private boolean f0(Collection<K0> collection) {
        if (K() && P(collection)) {
            return true;
        }
        return this.f2644O.a(this.f2645q.q().e(), collection);
    }

    static void g0(List<AbstractC3243k> list, Collection<K0> collection, Collection<K0> collection2) {
        List<AbstractC3243k> listD0 = d0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<AbstractC3243k> listD1 = d0(listD0, arrayList);
        if (listD1.size() > 0) {
            C3236g0.l("CameraUseCaseAdapter", "Unused effects: " + listD1);
        }
    }

    private void i0(Map<K0, e1> map, Collection<K0> collection) {
        synchronized (this.f2634E) {
            try {
                if (this.f2631B != null && !collection.isEmpty()) {
                    Map<K0, Rect> mapA = o.a(this.f2645q.h().e(), this.f2645q.q().k() == 0, this.f2631B.a(), this.f2645q.q().p(this.f2631B.c()), this.f2631B.d(), this.f2631B.b(), map);
                    for (K0 k10 : collection) {
                        k10.W((Rect) p340w0.f.g(mapA.get(k10)));
                    }
                }
                for (K0 k11 : collection) {
                    k11.U(u(this.f2645q.h().e(), ((e1) p340w0.f.g(map.get(k11))).e()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p() {
        synchronized (this.f2634E) {
            F fH = this.f2645q.h();
            this.f2636G = fH.l();
            fH.n();
        }
    }

    static Collection<K0> s(Collection<K0> collection, K0 k10, P.h hVar) {
        ArrayList arrayList = new ArrayList(collection);
        if (k10 != null) {
            arrayList.add(k10);
        }
        if (hVar != null) {
            arrayList.add(hVar);
            arrayList.removeAll(hVar.l0());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    private K0 t(Collection<K0> collection, P.h hVar) {
        K0 k0X;
        synchronized (this.f2634E) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (hVar != null) {
                    arrayList.add(hVar);
                    arrayList.removeAll(hVar.l0());
                }
                if (!Q()) {
                    k0X = null;
                } else if (S(arrayList)) {
                    k0X = V(this.f2637H) ? this.f2637H : y();
                } else if (R(arrayList)) {
                    k0X = T(this.f2637H) ? this.f2637H : x();
                } else {
                    k0X = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k0X;
    }

    private static Matrix u(Rect rect, Size size) {
        p340w0.f.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    private Map<K0, e1> v(int i10, I i11, Collection<K0> collection, Collection<K0> collection2, Map<K0, c> map) {
        Rect rectE;
        k kVar;
        Iterator<K0> it;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        String strE = i11.e();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator<K0> it2 = collection2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            K0 next = it2.next();
            AbstractC0603a abstractC0603aA = AbstractC0603a.a(this.f2647v.a(i10, strE, next.n(), next.g()), next.n(), next.g(), ((e1) p340w0.f.g(next.f())).b(), P.h.j0(next), next.f().d(), next.k().I(null));
            arrayList.add(abstractC0603aA);
            map3.put(abstractC0603aA, next);
            map2.put(next, next.f());
        }
        if (!collection.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectE = this.f2645q.h().e();
                loop1: while (true) {
                    z10 = false;
                    while (true) {
                        if (!it.hasNext()) {
                            break loop1;
                        }
                        K0 next2 = it.next();
                        c cVar = map.get(next2);
                        q1<?> q1VarE = next2.E(i11, cVar.f2652a, cVar.f2653b);
                        map4.put(q1VarE, next2);
                        map5.put(q1VarE, kVar.m(q1VarE));
                        if (next2.k() instanceof O0) {
                            if (((O0) next2.k()).P() == 2) {
                                z10 = true;
                            }
                        }
                    }
                }
            } catch (NullPointerException unused) {
                rectE = null;
            }
            kVar = new k(i11, rectE != null ? t.m(rectE) : null);
            it = collection.iterator();
            Pair<Map<q1<?>, e1>, Map<AbstractC0603a, e1>> pairB = this.f2647v.b(i10, strE, arrayList, map5, z10, P(collection));
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((K0) entry.getValue(), (e1) ((Map) pairB.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairB.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((K0) map3.get(entry2.getKey()), (e1) entry2.getValue());
                }
            }
        }
        return map2;
    }

    private void w(Collection<K0> collection) {
        if (K()) {
            if (M(collection)) {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
            if (O(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Ultra HDR image capture.");
            }
            if (N(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Raw image capture.");
            }
        }
        synchronized (this.f2634E) {
            try {
                if (!this.f2632C.isEmpty() && (O(collection) || N(collection))) {
                    throw new IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private X x() {
        return new X.b().p("ImageCapture-Extra").e();
    }

    private r0 y() {
        r0 r0VarE = new r0.a().p("Preview-Extra").e();
        r0VarE.p0(new r0.c() { // from class: G.d
            @Override // x.r0.c
            public final void a(J0 j10) {
                f.Z(j10);
            }
        });
        return r0VarE;
    }

    private P.h z(Collection<K0> collection, boolean z10) {
        synchronized (this.f2634E) {
            try {
                Set<K0> setI = I(collection, z10);
                if (setI.size() >= 2 || (K() && P(setI))) {
                    P.h hVar = this.f2638I;
                    if (hVar != null && hVar.l0().equals(setI)) {
                        P.h hVar2 = this.f2638I;
                        Objects.requireNonNull(hVar2);
                        return hVar2;
                    }
                    if (!W(setI)) {
                        return null;
                    }
                    return new P.h(this.f2645q, this.f2646u, this.f2642M, this.f2643N, setI, this.f2648w);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void A() {
        synchronized (this.f2634E) {
            try {
                if (this.f2635F) {
                    this.f2645q.l(new ArrayList(this.f2651z));
                    J j10 = this.f2646u;
                    if (j10 != null) {
                        j10.l(new ArrayList(this.f2651z));
                    }
                    p();
                    this.f2635F = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b D() {
        return this.f2649x;
    }

    public InterfaceC3250o G() {
        return this.f2641L;
    }

    public List<K0> J() {
        ArrayList arrayList;
        synchronized (this.f2634E) {
            arrayList = new ArrayList(this.f2650y);
        }
        return arrayList;
    }

    @Override // p354x.InterfaceC3239i
    public InterfaceC3241j a() {
        return this.f2639J;
    }

    public void a0(Collection<K0> collection) {
        synchronized (this.f2634E) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f2650y);
            linkedHashSet.removeAll(collection);
            J j10 = this.f2646u;
            h0(linkedHashSet, j10 != null, j10 != null);
        }
    }

    public void c0(List<AbstractC3243k> list) {
        synchronized (this.f2634E) {
            this.f2632C = list;
        }
    }

    @Override // p354x.InterfaceC3239i
    public InterfaceC3250o d() {
        return this.f2640K;
    }

    public void e0(L0 l10) {
        synchronized (this.f2634E) {
            this.f2631B = l10;
        }
    }

    public void g(Collection<K0> collection) {
        synchronized (this.f2634E) {
            try {
                this.f2645q.r(this.f2633D);
                J j10 = this.f2646u;
                if (j10 != null) {
                    j10.r(this.f2633D);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f2650y);
                linkedHashSet.addAll(collection);
                try {
                    J j11 = this.f2646u;
                    h0(linkedHashSet, j11 != null, j11 != null);
                } catch (IllegalArgumentException e10) {
                    throw new a(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void h0(Collection<K0> collection, boolean z10, boolean z11) {
        e1 e1Var;
        Z zD;
        synchronized (this.f2634E) {
            try {
                w(collection);
                if (!z10 && f0(collection)) {
                    h0(collection, true, z11);
                    return;
                }
                P.h hVarZ = z(collection, z10);
                K0 k0T = t(collection, hVarZ);
                Collection<K0> collectionS = s(collection, k0T, hVarZ);
                ArrayList<K0> arrayList = new ArrayList(collectionS);
                arrayList.removeAll(this.f2651z);
                ArrayList<K0> arrayList2 = new ArrayList(collectionS);
                arrayList2.retainAll(this.f2651z);
                ArrayList<K0> arrayList3 = new ArrayList(this.f2651z);
                arrayList3.removeAll(collectionS);
                Map<K0, c> mapF = F(arrayList, this.f2633D.j(), this.f2648w);
                Map<K0, e1> mapEmptyMap = Collections.emptyMap();
                try {
                    Map<K0, c> map = mapF;
                    Map<K0, e1> mapV = v(E(), this.f2645q.q(), arrayList, arrayList2, map);
                    if (this.f2646u != null) {
                        int iE = E();
                        J j10 = this.f2646u;
                        Objects.requireNonNull(j10);
                        mapEmptyMap = v(iE, j10.q(), arrayList, arrayList2, map);
                    }
                    Map<K0, e1> map2 = mapEmptyMap;
                    i0(mapV, collectionS);
                    g0(this.f2632C, collectionS, collection);
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        ((K0) it.next()).X(this.f2645q);
                    }
                    this.f2645q.l(arrayList3);
                    if (this.f2646u != null) {
                        for (K0 k10 : arrayList3) {
                            J j11 = this.f2646u;
                            Objects.requireNonNull(j11);
                            k10.X(j11);
                        }
                        J j12 = this.f2646u;
                        Objects.requireNonNull(j12);
                        j12.l(arrayList3);
                    }
                    if (arrayList3.isEmpty()) {
                        for (K0 k11 : arrayList2) {
                            if (mapV.containsKey(k11) && (zD = (e1Var = mapV.get(k11)).d()) != null && L(e1Var, k11.x())) {
                                k11.a0(zD);
                                if (this.f2635F) {
                                    this.f2645q.b(k11);
                                    J j13 = this.f2646u;
                                    if (j13 != null) {
                                        Objects.requireNonNull(j13);
                                        j13.b(k11);
                                    }
                                }
                            }
                        }
                    }
                    for (K0 k12 : arrayList) {
                        Map<K0, c> map3 = map;
                        c cVar = map3.get(k12);
                        Objects.requireNonNull(cVar);
                        J j14 = this.f2646u;
                        if (j14 != null) {
                            J j15 = this.f2645q;
                            Objects.requireNonNull(j14);
                            k12.c(j15, j14, cVar.f2652a, cVar.f2653b);
                            k12.Z((e1) p340w0.f.g(mapV.get(k12)), map2.get(k12));
                        } else {
                            k12.c(this.f2645q, null, cVar.f2652a, cVar.f2653b);
                            k12.Z((e1) p340w0.f.g(mapV.get(k12)), null);
                        }
                        map = map3;
                    }
                    if (this.f2635F) {
                        this.f2645q.k(arrayList);
                        J j16 = this.f2646u;
                        if (j16 != null) {
                            Objects.requireNonNull(j16);
                            j16.k(arrayList);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((K0) it2.next()).I();
                    }
                    this.f2650y.clear();
                    this.f2650y.addAll(collection);
                    this.f2651z.clear();
                    this.f2651z.addAll(collectionS);
                    this.f2637H = k0T;
                    this.f2638I = hVarZ;
                } catch (IllegalArgumentException e10) {
                    if (z10 || K() || this.f2630A.a() == 2) {
                        throw e10;
                    }
                    h0(collection, true, z11);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(boolean z10) {
        this.f2645q.j(z10);
    }

    public void n() {
        synchronized (this.f2634E) {
            try {
                if (!this.f2635F) {
                    if (!this.f2651z.isEmpty()) {
                        this.f2645q.r(this.f2633D);
                        J j10 = this.f2646u;
                        if (j10 != null) {
                            j10.r(this.f2633D);
                        }
                    }
                    this.f2645q.k(this.f2651z);
                    J j11 = this.f2646u;
                    if (j11 != null) {
                        j11.k(this.f2651z);
                    }
                    b0();
                    Iterator<K0> it = this.f2651z.iterator();
                    while (it.hasNext()) {
                        it.next().I();
                    }
                    this.f2635F = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
