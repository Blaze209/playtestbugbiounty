package A;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p354x.C3236g0;

/* JADX INFO: compiled from: UseCaseAttachState.java */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b> f302b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UseCaseAttachState.java */
    interface a {
        boolean a(b bVar);
    }

    /* JADX INFO: compiled from: UseCaseAttachState.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z0 f303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q1<?> f304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e1 f305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<r1.b> f306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f307e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f308f = false;

        b(Z0 z10, q1<?> q1Var, e1 e1Var, List<r1.b> list) {
            this.f303a = z10;
            this.f304b = q1Var;
            this.f305c = e1Var;
            this.f306d = list;
        }

        boolean a() {
            return this.f308f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f307e;
        }

        public List<r1.b> c() {
            return this.f306d;
        }

        public Z0 d() {
            return this.f303a;
        }

        public e1 e() {
            return this.f305c;
        }

        public q1<?> f() {
            return this.f304b;
        }

        void g(boolean z10) {
            this.f308f = z10;
        }

        void h(boolean z10) {
            this.f307e = z10;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f303a + ", mUseCaseConfig=" + this.f304b + ", mStreamSpec=" + this.f305c + ", mCaptureTypes=" + this.f306d + ", mAttached=" + this.f307e + ", mActive=" + this.f308f + '}';
        }
    }

    public p1(String str) {
        this.f301a = str;
    }

    private b k(String str, Z0 z10, q1<?> q1Var, e1 e1Var, List<r1.b> list) {
        b bVar = this.f302b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(z10, q1Var, e1Var, list);
        this.f302b.put(str, bVar2);
        return bVar2;
    }

    private Collection<Z0> l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f302b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().d());
            }
        }
        return arrayList;
    }

    private Collection<q1<?>> m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f302b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().f());
            }
        }
        return arrayList;
    }

    private Collection<b> n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f302b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean p(b bVar) {
        return bVar.a() && bVar.b();
    }

    public Z0.h e() {
        Z0.h hVar = new Z0.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f302b.entrySet()) {
            b value = entry.getValue();
            if (value.a() && value.b()) {
                String key = entry.getKey();
                hVar.b(value.d());
                arrayList.add(key);
            }
        }
        C3236g0.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f301a);
        return hVar;
    }

    public Collection<Z0> f() {
        return Collections.unmodifiableCollection(l(new a() { // from class: A.n1
            @Override // A.p1.a
            public final boolean a(p1.b bVar) {
                return p1.p(bVar);
            }
        }));
    }

    public Z0.h g() {
        Z0.h hVar = new Z0.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f302b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                hVar.b(value.d());
                arrayList.add(entry.getKey());
            }
        }
        C3236g0.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f301a);
        return hVar;
    }

    public Collection<Z0> h() {
        return Collections.unmodifiableCollection(l(new a() { // from class: A.l1
            @Override // A.p1.a
            public final boolean a(p1.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<q1<?>> i() {
        return Collections.unmodifiableCollection(m(new a() { // from class: A.m1
            @Override // A.p1.a
            public final boolean a(p1.b bVar) {
                return bVar.b();
            }
        }));
    }

    public Collection<b> j() {
        return Collections.unmodifiableCollection(n(new a() { // from class: A.o1
            @Override // A.p1.a
            public final boolean a(p1.b bVar) {
                return bVar.b();
            }
        }));
    }

    public boolean o(String str) {
        if (this.f302b.containsKey(str)) {
            return this.f302b.get(str).b();
        }
        return false;
    }

    public void t(String str) {
        this.f302b.remove(str);
    }

    public void u(String str, Z0 z10, q1<?> q1Var, e1 e1Var, List<r1.b> list) {
        k(str, z10, q1Var, e1Var, list).g(true);
    }

    public void v(String str, Z0 z10, q1<?> q1Var, e1 e1Var, List<r1.b> list) {
        k(str, z10, q1Var, e1Var, list).h(true);
        y(str, z10, q1Var, e1Var, list);
    }

    public void w(String str) {
        if (this.f302b.containsKey(str)) {
            b bVar = this.f302b.get(str);
            bVar.h(false);
            if (bVar.a()) {
                return;
            }
            this.f302b.remove(str);
        }
    }

    public void x(String str) {
        if (this.f302b.containsKey(str)) {
            b bVar = this.f302b.get(str);
            bVar.g(false);
            if (bVar.b()) {
                return;
            }
            this.f302b.remove(str);
        }
    }

    public void y(String str, Z0 z10, q1<?> q1Var, e1 e1Var, List<r1.b> list) {
        if (this.f302b.containsKey(str)) {
            b bVar = new b(z10, q1Var, e1Var, list);
            b bVar2 = this.f302b.get(str);
            bVar.h(bVar2.b());
            bVar.g(bVar2.a());
            this.f302b.put(str, bVar);
        }
    }
}
