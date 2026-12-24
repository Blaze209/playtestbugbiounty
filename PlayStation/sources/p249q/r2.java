package p249q;

import F.n;
import G.g;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.concurrent.futures.c;
import androidx.p018lifecycle.AbstractC1449t;
import androidx.p018lifecycle.w;
import com.google.common.util.concurrent.q;
import java.util.concurrent.Executor;
import p264r.B;
import p354x.C3236g0;
import p354x.InterfaceC3241j;
import p354x.M0;

/* JADX INFO: compiled from: ZoomControl.java */
/* JADX INFO: loaded from: classes.dex */
final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3123v f44489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f44490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s2 f44491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<M0> f44492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f44493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44494f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C3123v.c f44495g = new a();

    /* JADX INFO: compiled from: ZoomControl.java */
    class a implements C3123v.c {
        a() {
        }

        @Override // p249q.C3123v.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            r2.this.f44493e.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: compiled from: ZoomControl.java */
    interface b {
        void a(TotalCaptureResult totalCaptureResult);

        void b(float f10, c.a<Void> aVar);

        float c();

        float d();

        Rect e();

        void f(p234p.a.C0479a c0479a);

        void g();
    }

    r2(C3123v c3123v, B b10, Executor executor) {
        this.f44489a = c3123v;
        this.f44490b = executor;
        b bVarD = d(b10);
        this.f44493e = bVarD;
        s2 s2Var = new s2(bVarD.c(), bVarD.d());
        this.f44491c = s2Var;
        s2Var.f(1.0f);
        this.f44492d = new w<>(g.f(s2Var));
        c3123v.z(this.f44495g);
    }

    private static b d(B b10) {
        return i(b10) ? new C3067c(b10) : new C3087i1(b10);
    }

    static M0 f(B b10) {
        b bVarD = d(b10);
        s2 s2Var = new s2(bVarD.c(), bVarD.d());
        s2Var.f(1.0f);
        return g.f(s2Var);
    }

    private static Range<Float> g(B b10) {
        try {
            return (Range) b10.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            C3236g0.m("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    static boolean i(B b10) {
        return Build.VERSION.SDK_INT >= 30 && g(b10) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object k(final M0 m10, final c.a aVar) {
        this.f44490b.execute(new Runnable() { // from class: q.q2
            @Override // java.lang.Runnable
            public final void run() {
                this.f44481q.j(aVar, m10);
            }
        });
        return "setZoomRatio";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(c.a<Void> aVar, M0 m10) {
        M0 m0F;
        if (this.f44494f) {
            this.f44493e.b(m10.c(), aVar);
            this.f44489a.u0();
            return;
        }
        synchronized (this.f44491c) {
            this.f44491c.f(1.0f);
            m0F = g.f(this.f44491c);
        }
        o(m0F);
        aVar.f(new InterfaceC3241j.a("Camera is not active."));
    }

    private void o(M0 m10) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f44492d.o(m10);
        } else {
            this.f44492d.m(m10);
        }
    }

    void c(p234p.a.C0479a c0479a) {
        this.f44493e.f(c0479a);
    }

    Rect e() {
        return this.f44493e.e();
    }

    AbstractC1449t<M0> h() {
        return this.f44492d;
    }

    void l(boolean z10) {
        M0 m0F;
        if (this.f44494f == z10) {
            return;
        }
        this.f44494f = z10;
        if (z10) {
            return;
        }
        synchronized (this.f44491c) {
            this.f44491c.f(1.0f);
            m0F = g.f(this.f44491c);
        }
        o(m0F);
        this.f44493e.g();
        this.f44489a.u0();
    }

    q<Void> m(float f10) {
        final M0 m0F;
        synchronized (this.f44491c) {
            try {
                this.f44491c.f(f10);
                m0F = g.f(this.f44491c);
            } catch (IllegalArgumentException e10) {
                return n.n(e10);
            }
        }
        o(m0F);
        return c.a(new c.InterfaceC0194c() { // from class: q.p2
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f44475a.k(m0F, aVar);
            }
        });
    }
}
