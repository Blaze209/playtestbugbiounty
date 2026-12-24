package A;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: CaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Z.a<Integer> f86i = Z.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Z.a<Integer> f87j = Z.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Z.a<Range<Integer>> f88k = Z.a.a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<AbstractC0616g0> f89a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Z f90b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f91c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f92d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<AbstractC0633p> f93e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f94f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i1 f95g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0652z f96h;

    /* JADX INFO: compiled from: CaptureConfig.java */
    public interface b {
        void a(q1<?> q1Var, a aVar);
    }

    X(List<AbstractC0616g0> list, Z z10, int i10, boolean z11, List<AbstractC0633p> list2, boolean z12, i1 i1Var, InterfaceC0652z interfaceC0652z) {
        this.f89a = list;
        this.f90b = z10;
        this.f91c = i10;
        this.f93e = Collections.unmodifiableList(list2);
        this.f94f = z12;
        this.f95g = i1Var;
        this.f96h = interfaceC0652z;
        this.f92d = z11;
    }

    public static X b() {
        return new a().h();
    }

    public List<AbstractC0633p> c() {
        return this.f93e;
    }

    public InterfaceC0652z d() {
        return this.f96h;
    }

    public Range<Integer> e() {
        Range<Integer> range = (Range) this.f90b.h(f88k, e1.f190a);
        Objects.requireNonNull(range);
        return range;
    }

    public int f() {
        Object objD = this.f95g.d("CAPTURE_CONFIG_ID_KEY");
        if (objD == null) {
            return -1;
        }
        return ((Integer) objD).intValue();
    }

    public Z g() {
        return this.f90b;
    }

    public int h() {
        Integer num = (Integer) this.f90b.h(q1.f313D, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public List<AbstractC0616g0> i() {
        return Collections.unmodifiableList(this.f89a);
    }

    public i1 j() {
        return this.f95g;
    }

    public int k() {
        return this.f91c;
    }

    public int l() {
        Integer num = (Integer) this.f90b.h(q1.f314E, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean m() {
        return this.f92d;
    }

    public boolean n() {
        return this.f94f;
    }

    /* JADX INFO: compiled from: CaptureConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<AbstractC0616g0> f97a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private F0 f98b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f99c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<AbstractC0633p> f101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f102f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private I0 f103g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private InterfaceC0652z f104h;

        public a() {
            this.f97a = new HashSet();
            this.f98b = G0.f0();
            this.f99c = -1;
            this.f100d = false;
            this.f101e = new ArrayList();
            this.f102f = false;
            this.f103g = I0.g();
        }

        public static a j(q1<?> q1Var) {
            b bVarN = q1Var.N(null);
            if (bVarN != null) {
                a aVar = new a();
                bVarN.a(q1Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + q1Var.C(q1Var.toString()));
        }

        public static a k(X x10) {
            return new a(x10);
        }

        public void a(Collection<AbstractC0633p> collection) {
            Iterator<AbstractC0633p> it = collection.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }

        public void b(i1 i1Var) {
            this.f103g.f(i1Var);
        }

        public void c(AbstractC0633p abstractC0633p) {
            if (this.f101e.contains(abstractC0633p)) {
                return;
            }
            this.f101e.add(abstractC0633p);
        }

        public <T> void d(Z.a<T> aVar, T t10) {
            this.f98b.W(aVar, t10);
        }

        public void e(Z z10) {
            for (Z.a<?> aVar : z10.c()) {
                Object objH = this.f98b.h(aVar, null);
                Object objF = z10.f(aVar);
                if (objH instanceof E0) {
                    ((E0) objH).a(((E0) objF).c());
                } else {
                    if (objF instanceof E0) {
                        objF = ((E0) objF).clone();
                    }
                    this.f98b.D(aVar, z10.g(aVar), objF);
                }
            }
        }

        public void f(AbstractC0616g0 abstractC0616g0) {
            this.f97a.add(abstractC0616g0);
        }

        public void g(String str, Object obj) {
            this.f103g.i(str, obj);
        }

        public X h() {
            return new X(new ArrayList(this.f97a), L0.d0(this.f98b), this.f99c, this.f100d, new ArrayList(this.f101e), this.f102f, i1.c(this.f103g), this.f104h);
        }

        public void i() {
            this.f97a.clear();
        }

        public Range<Integer> l() {
            return (Range) this.f98b.h(X.f88k, e1.f190a);
        }

        public Set<AbstractC0616g0> m() {
            return this.f97a;
        }

        public int n() {
            return this.f99c;
        }

        public boolean o(AbstractC0633p abstractC0633p) {
            return this.f101e.remove(abstractC0633p);
        }

        public void p(InterfaceC0652z interfaceC0652z) {
            this.f104h = interfaceC0652z;
        }

        public void q(Range<Integer> range) {
            d(X.f88k, range);
        }

        public void r(int i10) {
            this.f103g.i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i10));
        }

        public void s(Z z10) {
            this.f98b = G0.g0(z10);
        }

        public void t(boolean z10) {
            this.f100d = z10;
        }

        public void u(int i10) {
            if (i10 != 0) {
                d(q1.f313D, Integer.valueOf(i10));
            }
        }

        public void v(int i10) {
            this.f99c = i10;
        }

        public void w(boolean z10) {
            this.f102f = z10;
        }

        public void x(int i10) {
            if (i10 != 0) {
                d(q1.f314E, Integer.valueOf(i10));
            }
        }

        private a(X x10) {
            HashSet hashSet = new HashSet();
            this.f97a = hashSet;
            this.f98b = G0.f0();
            this.f99c = -1;
            this.f100d = false;
            this.f101e = new ArrayList();
            this.f102f = false;
            this.f103g = I0.g();
            hashSet.addAll(x10.f89a);
            this.f98b = G0.g0(x10.f90b);
            this.f99c = x10.f91c;
            this.f101e.addAll(x10.c());
            this.f102f = x10.n();
            this.f103g = I0.h(x10.j());
            this.f100d = x10.f92d;
        }
    }
}
