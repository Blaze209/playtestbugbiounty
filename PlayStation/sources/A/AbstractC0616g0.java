package A;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
import p354x.C3236g0;

/* JADX INFO: renamed from: A.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeferrableSurface.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0616g0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f208k = new Size(0, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final boolean f209l = C3236g0.f("DeferrableSurface");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicInteger f210m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AtomicInteger f211n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.common.util.concurrent.q<Void> f216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.common.util.concurrent.q<Void> f218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Size f219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Class<?> f221j;

    /* JADX INFO: renamed from: A.g0$a */
    /* JADX INFO: compiled from: DeferrableSurface.java */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        AbstractC0616g0 f222q;

        public a(String str, AbstractC0616g0 abstractC0616g0) {
            super(str);
            this.f222q = abstractC0616g0;
        }

        public AbstractC0616g0 a() {
            return this.f222q;
        }
    }

    /* JADX INFO: renamed from: A.g0$b */
    /* JADX INFO: compiled from: DeferrableSurface.java */
    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public AbstractC0616g0() {
        this(f208k, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(androidx.concurrent.futures.c.a aVar) {
        synchronized (this.f212a) {
            this.f215d = aVar;
        }
        return "DeferrableSurface-termination(" + this + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(androidx.concurrent.futures.c.a aVar) {
        synchronized (this.f212a) {
            this.f217f = aVar;
        }
        return "DeferrableSurface-close(" + this + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str) {
        try {
            this.f216e.get();
            q("Surface terminated", f211n.decrementAndGet(), f210m.get());
        } catch (Exception e10) {
            C3236g0.c("DeferrableSurface", "Unexpected surface termination for " + this + "\nStack Trace:\n" + str);
            synchronized (this.f212a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", this, Boolean.valueOf(this.f214c), Integer.valueOf(this.f213b)), e10);
            }
        }
    }

    private void q(String str, int i10, int i11) {
        if (!f209l && C3236g0.f("DeferrableSurface")) {
            C3236g0.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        C3236g0.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public void d() {
        androidx.concurrent.futures.c.a<Void> aVar;
        synchronized (this.f212a) {
            try {
                if (this.f214c) {
                    aVar = null;
                } else {
                    this.f214c = true;
                    this.f217f.c(null);
                    if (this.f213b == 0) {
                        aVar = this.f215d;
                        this.f215d = null;
                    } else {
                        aVar = null;
                    }
                    if (C3236g0.f("DeferrableSurface")) {
                        C3236g0.a("DeferrableSurface", "surface closed,  useCount=" + this.f213b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void e() {
        androidx.concurrent.futures.c.a<Void> aVar;
        synchronized (this.f212a) {
            try {
                int i10 = this.f213b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.f213b = i11;
                if (i11 == 0 && this.f214c) {
                    aVar = this.f215d;
                    this.f215d = null;
                } else {
                    aVar = null;
                }
                if (C3236g0.f("DeferrableSurface")) {
                    C3236g0.a("DeferrableSurface", "use count-1,  useCount=" + this.f213b + " closed=" + this.f214c + " " + this);
                    if (this.f213b == 0) {
                        q("Surface no longer in use", f211n.get(), f210m.decrementAndGet());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public com.google.common.util.concurrent.q<Void> f() {
        return F.n.B(this.f218g);
    }

    public Class<?> g() {
        return this.f221j;
    }

    public Size h() {
        return this.f219h;
    }

    public int i() {
        return this.f220i;
    }

    public final com.google.common.util.concurrent.q<Surface> j() {
        synchronized (this.f212a) {
            try {
                if (this.f214c) {
                    return F.n.n(new a("DeferrableSurface already closed.", this));
                }
                return r();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.common.util.concurrent.q<Void> k() {
        return F.n.B(this.f216e);
    }

    public void l() {
        synchronized (this.f212a) {
            try {
                int i10 = this.f213b;
                if (i10 == 0 && this.f214c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
                this.f213b = i10 + 1;
                if (C3236g0.f("DeferrableSurface")) {
                    if (this.f213b == 1) {
                        q("New surface in use", f211n.get(), f210m.incrementAndGet());
                    }
                    C3236g0.a("DeferrableSurface", "use count+1, useCount=" + this.f213b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f212a) {
            z10 = this.f214c;
        }
        return z10;
    }

    protected abstract com.google.common.util.concurrent.q<Surface> r();

    public void s(Class<?> cls) {
        this.f221j = cls;
    }

    public AbstractC0616g0(Size size, int i10) {
        this.f212a = new Object();
        this.f213b = 0;
        this.f214c = false;
        this.f219h = size;
        this.f220i = i10;
        com.google.common.util.concurrent.q<Void> qVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: A.d0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f168a.n(aVar);
            }
        });
        this.f216e = qVarA;
        this.f218g = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: A.e0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f189a.o(aVar);
            }
        });
        if (C3236g0.f("DeferrableSurface")) {
            q("Surface created", f211n.incrementAndGet(), f210m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            qVarA.d(new Runnable() { // from class: A.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f195q.p(stackTraceString);
                }
            }, E.c.b());
        }
    }
}
