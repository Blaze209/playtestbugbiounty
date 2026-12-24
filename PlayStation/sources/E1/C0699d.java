package E1;

import T8.AbstractC1093y;
import Z0.C1266j;
import Z0.C1276u;
import Z0.C1278w;
import Z0.InterfaceC1269m;
import Z0.InterfaceC1272p;
import Z0.O;
import Z0.U;
import Z0.i0;
import Z0.j0;
import Z0.k0;
import Z0.l0;
import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.exoplayer.C1457h;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p037c1.C1774a;
import p037c1.E;
import p037c1.InterfaceC1778e;
import p037c1.InterfaceC1787n;
import p037c1.S;

/* JADX INFO: renamed from: E1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0699d implements D, k0.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Executor f1812p = new Executor() { // from class: E1.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C0699d.E(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f1814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f1815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f1816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final O.a f1817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC1778e f1818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArraySet<InterfaceC0032d> f1819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C1276u f1820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m f1821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private InterfaceC1787n f1822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private O f1823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Pair<Surface, E> f1824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f1827o;

    /* JADX INFO: renamed from: E1.d$b */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f1829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j0.a f1830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private O.a f1831d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC1778e f1832e = InterfaceC1778e.f22468a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1833f;

        public b(Context context, n nVar) {
            this.f1828a = context.getApplicationContext();
            this.f1829b = nVar;
        }

        public C0699d e() {
            C1774a.h(!this.f1833f);
            if (this.f1831d == null) {
                if (this.f1830c == null) {
                    this.f1830c = new e();
                }
                this.f1831d = new f(this.f1830c);
            }
            C0699d c0699d = new C0699d(this);
            this.f1833f = true;
            return c0699d;
        }

        public b f(InterfaceC1778e interfaceC1778e) {
            this.f1832e = interfaceC1778e;
            return this;
        }
    }

    /* JADX INFO: renamed from: E1.d$c */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private final class c implements q.a {
        private c() {
        }

        @Override // E1.q.a
        public void a(l0 l0Var) {
            C0699d.this.f1820h = new C1276u.b().v0(l0Var.f12248a).Y(l0Var.f12249b).o0("video/raw").K();
            Iterator it = C0699d.this.f1819g.iterator();
            while (it.hasNext()) {
                ((InterfaceC0032d) it.next()).b(C0699d.this, l0Var);
            }
        }

        @Override // E1.q.a
        public void b(long j10, long j11, long j12, boolean z10) {
            if (z10 && C0699d.this.f1824l != null) {
                Iterator it = C0699d.this.f1819g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0032d) it.next()).c(C0699d.this);
                }
            }
            if (C0699d.this.f1821i != null) {
                C0699d.this.f1821i.d(j11, C0699d.this.f1818f.c(), C0699d.this.f1820h == null ? new C1276u.b().K() : C0699d.this.f1820h, null);
            }
            ((O) C1774a.j(C0699d.this.f1823k)).c(j10);
        }

        @Override // E1.q.a
        public void c() {
            Iterator it = C0699d.this.f1819g.iterator();
            while (it.hasNext()) {
                ((InterfaceC0032d) it.next()).a(C0699d.this);
            }
            ((O) C1774a.j(C0699d.this.f1823k)).c(-2L);
        }
    }

    /* JADX INFO: renamed from: E1.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    public interface InterfaceC0032d {
        void a(C0699d c0699d);

        void b(C0699d c0699d, l0 l0Var);

        void c(C0699d c0699d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E1.d$e */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    static final class e implements j0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final S8.s<j0.a> f1835a = S8.t.a(new S8.s() { // from class: E1.e
            @Override // S8.s
            public final Object get() {
                return C0699d.e.b();
            }
        });

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j0.a b() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (j0.a) C1774a.f(cls.getMethod("build", new Class[0]).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]));
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: E1.d$f */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private static final class f implements O.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j0.a f1836a;

        public f(j0.a aVar) {
            this.f1836a = aVar;
        }

        @Override // Z0.O.a
        public O a(Context context, C1266j c1266j, InterfaceC1269m interfaceC1269m, k0.a aVar, Executor executor, List<InterfaceC1272p> list, long j10) throws i0 {
            try {
                try {
                    return ((O.a) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(j0.a.class).newInstance(this.f1836a)).a(context, c1266j, interfaceC1269m, aVar, executor, list, j10);
                } catch (Exception e10) {
                    e = e10;
                    throw i0.a(e);
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
    }

    /* JADX INFO: renamed from: E1.d$g */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Constructor<?> f1837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f1838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f1839c;

        public static InterfaceC1272p a(float f10) {
            try {
                b();
                Object objNewInstance = f1837a.newInstance(new Object[0]);
                f1838b.invoke(objNewInstance, Float.valueOf(f10));
                return (InterfaceC1272p) C1774a.f(f1839c.invoke(objNewInstance, new Object[0]));
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }

        private static void b() throws ClassNotFoundException {
            if (f1837a == null || f1838b == null || f1839c == null) {
                Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                f1837a = cls.getConstructor(new Class[0]);
                f1838b = cls.getMethod("setRotationDegrees", Float.TYPE);
                f1839c = cls.getMethod("build", new Class[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E1.d$h */
    /* JADX INFO: compiled from: CompositingVideoSinkProvider.java */
    final class h implements C, InterfaceC0032d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1841b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InterfaceC1272p f1843d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private j0 f1844e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private C1276u f1845f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1846g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f1847h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f1848i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f1849j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f1852m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f1853n;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList<InterfaceC1272p> f1842c = new ArrayList<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f1850k = -9223372036854775807L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f1851l = -9223372036854775807L;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private C.a f1854o = C.a.f1808a;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Executor f1855p = C0699d.f1812p;

        public h(Context context) {
            this.f1840a = context;
            this.f1841b = S.l0(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void C(C.a aVar) {
            aVar.c(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void D(C.a aVar) {
            aVar.a((C) C1774a.j(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void E(C.a aVar, l0 l0Var) {
            aVar.b(this, l0Var);
        }

        private void F() {
            if (this.f1845f == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            InterfaceC1272p interfaceC1272p = this.f1843d;
            if (interfaceC1272p != null) {
                arrayList.add(interfaceC1272p);
            }
            arrayList.addAll(this.f1842c);
            C1276u c1276u = (C1276u) C1774a.f(this.f1845f);
            ((j0) C1774a.j(this.f1844e)).c(this.f1846g, arrayList, new C1278w.b(C0699d.z(c1276u.f12312A), c1276u.f12343t, c1276u.f12344u).b(c1276u.f12347x).a());
            this.f1850k = -9223372036854775807L;
        }

        private void G(long j10) {
            if (this.f1849j) {
                C0699d.this.G(this.f1848i, j10, this.f1847h);
                this.f1849j = false;
            }
        }

        public void H(List<InterfaceC1272p> list) {
            this.f1842c.clear();
            this.f1842c.addAll(list);
        }

        @Override // E1.C0699d.InterfaceC0032d
        public void a(C0699d c0699d) {
            final C.a aVar = this.f1854o;
            this.f1855p.execute(new Runnable() { // from class: E1.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1860q.D(aVar);
                }
            });
        }

        @Override // E1.C0699d.InterfaceC0032d
        public void b(C0699d c0699d, final l0 l0Var) {
            final C.a aVar = this.f1854o;
            this.f1855p.execute(new Runnable() { // from class: E1.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1857q.E(aVar, l0Var);
                }
            });
        }

        @Override // E1.C0699d.InterfaceC0032d
        public void c(C0699d c0699d) {
            final C.a aVar = this.f1854o;
            this.f1855p.execute(new Runnable() { // from class: E1.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1862q.C(aVar);
                }
            });
        }

        @Override // E1.C
        public void d(float f10) {
            C0699d.this.K(f10);
        }

        @Override // E1.C
        public boolean f() {
            if (h()) {
                long j10 = this.f1850k;
                if (j10 != -9223372036854775807L && C0699d.this.A(j10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // E1.C
        public boolean g() {
            return h() && C0699d.this.D();
        }

        @Override // E1.C
        public boolean h() {
            return this.f1844e != null;
        }

        @Override // E1.C
        public Surface i() {
            C1774a.h(h());
            return ((j0) C1774a.j(this.f1844e)).i();
        }

        @Override // E1.C
        public void j() {
            C0699d.this.f1815c.a();
        }

        @Override // E1.C
        public void k(long j10, long j11) throws C.b {
            try {
                C0699d.this.I(j10, j11);
            } catch (C1457h e10) {
                C1276u c1276uK = this.f1845f;
                if (c1276uK == null) {
                    c1276uK = new C1276u.b().K();
                }
                throw new C.b(e10, c1276uK);
            }
        }

        @Override // E1.C
        public void l() {
            C0699d.this.f1815c.k();
        }

        @Override // E1.C
        public void m(Surface surface, E e10) {
            C0699d.this.J(surface, e10);
        }

        @Override // E1.C
        public void n(int i10, C1276u c1276u) {
            int i11;
            C1276u c1276u2;
            C1774a.h(h());
            if (i10 != 1 && i10 != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i10);
            }
            C0699d.this.f1815c.p(c1276u.f12345v);
            if (i10 != 1 || S.f22447a >= 21 || (i11 = c1276u.f12346w) == -1 || i11 == 0) {
                this.f1843d = null;
            } else if (this.f1843d == null || (c1276u2 = this.f1845f) == null || c1276u2.f12346w != i11) {
                this.f1843d = g.a(i11);
            }
            this.f1846g = i10;
            this.f1845f = c1276u;
            if (this.f1852m) {
                C1774a.h(this.f1851l != -9223372036854775807L);
                this.f1853n = this.f1851l;
            } else {
                F();
                this.f1852m = true;
                this.f1853n = -9223372036854775807L;
            }
        }

        @Override // E1.C
        public void o(C1276u c1276u) {
            C1774a.h(!h());
            this.f1844e = C0699d.this.B(c1276u);
        }

        @Override // E1.C
        public void p() {
            C0699d.this.f1815c.g();
        }

        @Override // E1.C
        public void q() {
            C0699d.this.w();
        }

        @Override // E1.C
        public void r(m mVar) {
            C0699d.this.L(mVar);
        }

        @Override // E1.C
        public void release() {
            C0699d.this.H();
        }

        @Override // E1.C
        public long s(long j10, boolean z10) {
            C1774a.h(h());
            C1774a.h(this.f1841b != -1);
            long j11 = this.f1853n;
            if (j11 != -9223372036854775807L) {
                if (!C0699d.this.A(j11)) {
                    return -9223372036854775807L;
                }
                F();
                this.f1853n = -9223372036854775807L;
            }
            if (((j0) C1774a.j(this.f1844e)).b() >= this.f1841b || !((j0) C1774a.j(this.f1844e)).a()) {
                return -9223372036854775807L;
            }
            long j12 = j10 - this.f1848i;
            G(j12);
            this.f1851l = j12;
            if (z10) {
                this.f1850k = j12;
            }
            return j10 * 1000;
        }

        @Override // E1.C
        public void t(boolean z10) {
            if (h()) {
                this.f1844e.flush();
            }
            this.f1852m = false;
            this.f1850k = -9223372036854775807L;
            this.f1851l = -9223372036854775807L;
            C0699d.this.x();
            if (z10) {
                C0699d.this.f1815c.m();
            }
        }

        @Override // E1.C
        public void u() {
            C0699d.this.f1815c.l();
        }

        @Override // E1.C
        public void v(List<InterfaceC1272p> list) {
            if (this.f1842c.equals(list)) {
                return;
            }
            H(list);
            F();
        }

        @Override // E1.C
        public void w(long j10, long j11) {
            this.f1849j |= (this.f1847h == j10 && this.f1848i == j11) ? false : true;
            this.f1847h = j10;
            this.f1848i = j11;
        }

        @Override // E1.C
        public boolean x() {
            return S.Q0(this.f1840a);
        }

        @Override // E1.C
        public void y(C.a aVar, Executor executor) {
            this.f1854o = aVar;
            this.f1855p = executor;
        }

        @Override // E1.C
        public void z(boolean z10) {
            C0699d.this.f1815c.h(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A(long j10) {
        return this.f1825m == 0 && this.f1816d.d(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j0 B(C1276u c1276u) throws C.b {
        C1774a.h(this.f1826n == 0);
        C1266j c1266jZ = z(c1276u.f12312A);
        if (c1266jZ.f12232c == 7 && S.f22447a < 34) {
            c1266jZ = c1266jZ.a().e(6).a();
        }
        C1266j c1266j = c1266jZ;
        final InterfaceC1787n interfaceC1787nE = this.f1818f.e((Looper) C1774a.j(Looper.myLooper()), null);
        this.f1822j = interfaceC1787nE;
        try {
            O.a aVar = this.f1817e;
            Context context = this.f1813a;
            InterfaceC1269m interfaceC1269m = InterfaceC1269m.f12252a;
            Objects.requireNonNull(interfaceC1787nE);
            this.f1823k = aVar.a(context, c1266j, interfaceC1269m, this, new Executor() { // from class: E1.a
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    interfaceC1787nE.c(runnable);
                }
            }, AbstractC1093y.z(), 0L);
            Pair<Surface, E> pair = this.f1824l;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                E e10 = (E) pair.second;
                F(surface, e10.b(), e10.a());
            }
            this.f1823k.b(0);
            this.f1826n = 1;
            return this.f1823k.a(0);
        } catch (i0 e11) {
            throw new C.b(e11, c1276u);
        }
    }

    private boolean C() {
        return this.f1826n == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean D() {
        return this.f1825m == 0 && this.f1816d.e();
    }

    private void F(Surface surface, int i10, int i11) {
        if (this.f1823k != null) {
            this.f1823k.d(surface != null ? new U(surface, i10, i11) : null);
            this.f1815c.q(surface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(long j10, long j11, long j12) {
        this.f1827o = j10;
        this.f1816d.h(j11, j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(float f10) {
        this.f1816d.k(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(m mVar) {
        this.f1821i = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (C()) {
            this.f1825m++;
            this.f1816d.b();
            ((InterfaceC1787n) C1774a.j(this.f1822j)).c(new Runnable() { // from class: E1.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1811q.y();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        int i10 = this.f1825m - 1;
        this.f1825m = i10;
        if (i10 > 0) {
            return;
        }
        if (i10 < 0) {
            throw new IllegalStateException(String.valueOf(this.f1825m));
        }
        this.f1816d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C1266j z(C1266j c1266j) {
        return (c1266j == null || !c1266j.h()) ? C1266j.f12222h : c1266j;
    }

    public void H() {
        if (this.f1826n == 2) {
            return;
        }
        InterfaceC1787n interfaceC1787n = this.f1822j;
        if (interfaceC1787n != null) {
            interfaceC1787n.k(null);
        }
        O o10 = this.f1823k;
        if (o10 != null) {
            o10.release();
        }
        this.f1824l = null;
        this.f1826n = 2;
    }

    public void I(long j10, long j11) {
        if (this.f1825m == 0) {
            this.f1816d.i(j10, j11);
        }
    }

    public void J(Surface surface, E e10) {
        Pair<Surface, E> pair = this.f1824l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((E) this.f1824l.second).equals(e10)) {
            return;
        }
        this.f1824l = Pair.create(surface, e10);
        F(surface, e10.b(), e10.a());
    }

    @Override // E1.D
    public n a() {
        return this.f1815c;
    }

    @Override // E1.D
    public C b() {
        return this.f1814b;
    }

    public void v(InterfaceC0032d interfaceC0032d) {
        this.f1819g.add(interfaceC0032d);
    }

    public void w() {
        E e10 = E.f22422c;
        F(null, e10.b(), e10.a());
        this.f1824l = null;
    }

    private C0699d(b bVar) {
        Context context = bVar.f1828a;
        this.f1813a = context;
        h hVar = new h(context);
        this.f1814b = hVar;
        InterfaceC1778e interfaceC1778e = bVar.f1832e;
        this.f1818f = interfaceC1778e;
        n nVar = bVar.f1829b;
        this.f1815c = nVar;
        nVar.o(interfaceC1778e);
        this.f1816d = new q(new c(), nVar);
        this.f1817e = (O.a) C1774a.j(bVar.f1831d);
        this.f1819g = new CopyOnWriteArraySet<>();
        this.f1826n = 0;
        v(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E(Runnable runnable) {
    }
}
