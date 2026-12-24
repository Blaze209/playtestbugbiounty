package A;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p354x.C3236g0;

/* JADX INFO: compiled from: SessionConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List<Integer> f117j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f> f118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<AbstractC0633p> f122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final X f124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputConfiguration f126i;

    /* JADX INFO: compiled from: SessionConfig.java */
    static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f132f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        InputConfiguration f133g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        f f135i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<f> f127a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final X.a f128b = new X.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<CameraDevice.StateCallback> f129c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f130d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<AbstractC0633p> f131e = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f134h = 0;

        a() {
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static class b extends a {
        public static b q(q1<?> q1Var, Size size) {
            e eVarV = q1Var.V(null);
            if (eVarV != null) {
                b bVar = new b();
                eVarV.a(size, q1Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + q1Var.C(q1Var.toString()));
        }

        public b A(int i10) {
            if (i10 != 0) {
                this.f128b.x(i10);
            }
            return this;
        }

        public b a(Collection<AbstractC0633p> collection) {
            for (AbstractC0633p abstractC0633p : collection) {
                this.f128b.c(abstractC0633p);
                if (!this.f131e.contains(abstractC0633p)) {
                    this.f131e.add(abstractC0633p);
                }
            }
            return this;
        }

        public b b(Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            return this;
        }

        public b c(Collection<AbstractC0633p> collection) {
            this.f128b.a(collection);
            return this;
        }

        public b d(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                k(it.next());
            }
            return this;
        }

        public b e(AbstractC0633p abstractC0633p) {
            this.f128b.c(abstractC0633p);
            if (!this.f131e.contains(abstractC0633p)) {
                this.f131e.add(abstractC0633p);
            }
            return this;
        }

        public b f(CameraDevice.StateCallback stateCallback) {
            if (this.f129c.contains(stateCallback)) {
                return this;
            }
            this.f129c.add(stateCallback);
            return this;
        }

        public b g(Z z10) {
            this.f128b.e(z10);
            return this;
        }

        public b h(AbstractC0616g0 abstractC0616g0) {
            return i(abstractC0616g0, p354x.C.f48430d);
        }

        public b i(AbstractC0616g0 abstractC0616g0, p354x.C c10) {
            this.f127a.add(f.a(abstractC0616g0).b(c10).a());
            return this;
        }

        public b j(AbstractC0633p abstractC0633p) {
            this.f128b.c(abstractC0633p);
            return this;
        }

        public b k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f130d.contains(stateCallback)) {
                return this;
            }
            this.f130d.add(stateCallback);
            return this;
        }

        public b l(AbstractC0616g0 abstractC0616g0) {
            return m(abstractC0616g0, p354x.C.f48430d, null, -1);
        }

        public b m(AbstractC0616g0 abstractC0616g0, p354x.C c10, String str, int i10) {
            this.f127a.add(f.a(abstractC0616g0).d(str).b(c10).c(i10).a());
            this.f128b.f(abstractC0616g0);
            return this;
        }

        public b n(String str, Object obj) {
            this.f128b.g(str, obj);
            return this;
        }

        public Z0 o() {
            return new Z0(new ArrayList(this.f127a), new ArrayList(this.f129c), new ArrayList(this.f130d), new ArrayList(this.f131e), this.f128b.h(), this.f132f, this.f133g, this.f134h, this.f135i);
        }

        public b p() {
            this.f127a.clear();
            this.f128b.i();
            return this;
        }

        public List<AbstractC0633p> r() {
            return Collections.unmodifiableList(this.f131e);
        }

        public boolean s(AbstractC0633p abstractC0633p) {
            return this.f128b.o(abstractC0633p) || this.f131e.remove(abstractC0633p);
        }

        public b t(d dVar) {
            this.f132f = dVar;
            return this;
        }

        public b u(Range<Integer> range) {
            this.f128b.q(range);
            return this;
        }

        public b v(Z z10) {
            this.f128b.s(z10);
            return this;
        }

        public b w(InputConfiguration inputConfiguration) {
            this.f133g = inputConfiguration;
            return this;
        }

        public b x(AbstractC0616g0 abstractC0616g0) {
            this.f135i = f.a(abstractC0616g0).a();
            return this;
        }

        public b y(int i10) {
            if (i10 != 0) {
                this.f128b.u(i10);
            }
            return this;
        }

        public b z(int i10) {
            this.f128b.v(i10);
            return this;
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f136a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f137b;

        public c(d dVar) {
            this.f137b = dVar;
        }

        @Override // A.Z0.d
        public void a(Z0 z10, g gVar) {
            if (this.f136a.get()) {
                return;
            }
            this.f137b.a(z10, gVar);
        }

        public void b() {
            this.f136a.set(true);
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface d {
        void a(Z0 z10, g gVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface e {
        void a(Size size, q1<?> q1Var, b bVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static abstract class f {

        /* JADX INFO: compiled from: SessionConfig.java */
        public static abstract class a {
            public abstract f a();

            public abstract a b(p354x.C c10);

            public abstract a c(int i10);

            public abstract a d(String str);

            public abstract a e(List<AbstractC0616g0> list);

            public abstract a f(int i10);
        }

        public static a a(AbstractC0616g0 abstractC0616g0) {
            return new C0623k.b().g(abstractC0616g0).e(Collections.emptyList()).d(null).c(-1).f(-1).b(p354x.C.f48430d);
        }

        public abstract p354x.C b();

        public abstract int c();

        public abstract String d();

        public abstract List<AbstractC0616g0> e();

        public abstract AbstractC0616g0 f();

        public abstract int g();
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public enum g {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class h extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final J.g f141j = new J.g();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f142k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f143l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<d> f144m = new ArrayList();

        private List<AbstractC0616g0> e() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f127a) {
                arrayList.add(fVar.f());
                Iterator<AbstractC0616g0> it = fVar.e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(Z0 z10, g gVar) {
            Iterator<d> it = this.f144m.iterator();
            while (it.hasNext()) {
                it.next().a(z10, gVar);
            }
        }

        private void h(Range<Integer> range) {
            Range<Integer> range2 = e1.f190a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f128b.l().equals(range2)) {
                this.f128b.q(range);
            } else {
                if (this.f128b.l().equals(range)) {
                    return;
                }
                this.f142k = false;
                C3236g0.a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }

        private void i(int i10) {
            if (i10 != 0) {
                this.f128b.u(i10);
            }
        }

        private void j(int i10) {
            if (i10 != 0) {
                this.f128b.x(i10);
            }
        }

        public void b(Z0 z10) {
            X xK = z10.k();
            if (xK.k() != -1) {
                this.f143l = true;
                this.f128b.v(Z0.e(xK.k(), this.f128b.n()));
            }
            h(xK.e());
            i(xK.h());
            j(xK.l());
            this.f128b.b(z10.k().j());
            this.f129c.addAll(z10.c());
            this.f130d.addAll(z10.l());
            this.f128b.a(z10.j());
            this.f131e.addAll(z10.n());
            if (z10.d() != null) {
                this.f144m.add(z10.d());
            }
            if (z10.g() != null) {
                this.f133g = z10.g();
            }
            this.f127a.addAll(z10.h());
            this.f128b.m().addAll(xK.i());
            if (!e().containsAll(this.f128b.m())) {
                C3236g0.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f142k = false;
            }
            if (z10.m() != this.f134h && z10.m() != 0 && this.f134h != 0) {
                C3236g0.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f142k = false;
            } else if (z10.m() != 0) {
                this.f134h = z10.m();
            }
            if (z10.f119b != null) {
                if (this.f135i == z10.f119b || this.f135i == null) {
                    this.f135i = z10.f119b;
                } else {
                    C3236g0.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f142k = false;
                }
            }
            this.f128b.e(xK.g());
        }

        public Z0 c() {
            if (!this.f142k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f127a);
            this.f141j.d(arrayList);
            return new Z0(arrayList, new ArrayList(this.f129c), new ArrayList(this.f130d), new ArrayList(this.f131e), this.f128b.h(), !this.f144m.isEmpty() ? new d() { // from class: A.a1
                @Override // A.Z0.d
                public final void a(Z0 z10, Z0.g gVar) {
                    this.f147a.g(z10, gVar);
                }
            } : null, this.f133g, this.f134h, this.f135i);
        }

        public void d() {
            this.f127a.clear();
            this.f128b.i();
        }

        public boolean f() {
            return this.f143l && this.f142k;
        }
    }

    Z0(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<AbstractC0633p> list4, X x10, d dVar, InputConfiguration inputConfiguration, int i10, f fVar) {
        this.f118a = list;
        this.f120c = Collections.unmodifiableList(list2);
        this.f121d = Collections.unmodifiableList(list3);
        this.f122e = Collections.unmodifiableList(list4);
        this.f123f = dVar;
        this.f124g = x10;
        this.f126i = inputConfiguration;
        this.f125h = i10;
        this.f119b = fVar;
    }

    public static Z0 b() {
        return new Z0(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new X.a().h(), null, null, 0, null);
    }

    public static int e(int i10, int i11) {
        List<Integer> list = f117j;
        return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
    }

    public List<CameraDevice.StateCallback> c() {
        return this.f120c;
    }

    public d d() {
        return this.f123f;
    }

    public Z f() {
        return this.f124g.g();
    }

    public InputConfiguration g() {
        return this.f126i;
    }

    public List<f> h() {
        return this.f118a;
    }

    public f i() {
        return this.f119b;
    }

    public List<AbstractC0633p> j() {
        return this.f124g.c();
    }

    public X k() {
        return this.f124g;
    }

    public List<CameraCaptureSession.StateCallback> l() {
        return this.f121d;
    }

    public int m() {
        return this.f125h;
    }

    public List<AbstractC0633p> n() {
        return this.f122e;
    }

    public List<AbstractC0616g0> o() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f118a) {
            arrayList.add(fVar.f());
            Iterator<AbstractC0616g0> it = fVar.e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int p() {
        return this.f124g.k();
    }
}
