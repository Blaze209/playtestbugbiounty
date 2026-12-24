package M;

import L.RunnableC0830k;
import L.RunnableC0832m;
import L.S;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import p354x.B;
import p354x.C;
import p354x.C3236g0;
import p354x.J0;
import p354x.y0;

/* JADX INFO: compiled from: DualSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements S, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Map<y0, Surface> f5731A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private SurfaceTexture f5732B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private SurfaceTexture f5733C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f5734q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final HandlerThread f5735u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Executor f5736v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Handler f5737w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f5738x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5739y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicBoolean f5740z;

    /* JADX INFO: compiled from: DualSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Fc.p<C, B, B, S> f5741a = new Fc.p() { // from class: M.n
            @Override // Fc.p
            public final Object j(Object obj, Object obj2, Object obj3) {
                return new o((C) obj, (B) obj2, (B) obj3);
            }
        };

        public static S a(C c10, B b10, B b11) {
            return f5741a.j(c10, b10, b11);
        }
    }

    o(C c10, B b10, B b11) {
        this(c10, Collections.emptyMap(), b10, b11);
    }

    private void m() {
        if (this.f5739y && this.f5738x == 0) {
            Iterator<y0> it = this.f5731A.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f5731A.clear();
            this.f5734q.k();
            this.f5735u.quit();
        }
    }

    private void n(Runnable runnable) {
        o(runnable, new Runnable() { // from class: M.l
            @Override // java.lang.Runnable
            public final void run() {
                o.q();
            }
        });
    }

    private void o(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f5736v.execute(new Runnable() { // from class: M.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5725q.r(runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            C3236g0.m("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void p(final C c10, final Map<N.d.e, L.C> map) {
        try {
            androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: M.g
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return this.f5714a.t(c10, map, aVar);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Runnable runnable, Runnable runnable2) {
        if (this.f5739y) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(C c10, Map map, androidx.concurrent.futures.c.a aVar) throws Throwable {
        try {
            this.f5734q.h(c10, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object t(final C c10, final Map map, final androidx.concurrent.futures.c.a aVar) {
        n(new Runnable() { // from class: M.i
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f5719q.s(c10, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(SurfaceTexture surfaceTexture, Surface surface, J0.g gVar) {
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        this.f5738x--;
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(J0 j10) {
        this.f5738x++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(this.f5734q.t(j10.s()));
        surfaceTexture.setDefaultBufferSize(j10.p().getWidth(), j10.p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        j10.D(surface, this.f5736v, new p340w0.a() { // from class: M.m
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f5728a.u(surfaceTexture, surface, (J0.g) obj);
            }
        });
        if (j10.s()) {
            this.f5732B = surfaceTexture;
        } else {
            this.f5733C = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(this, this.f5737w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(y0 y0Var, y0.b bVar) {
        y0Var.close();
        Surface surfaceRemove = this.f5731A.remove(y0Var);
        if (surfaceRemove != null) {
            this.f5734q.r(surfaceRemove);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(final y0 y0Var) {
        Surface surfaceL1 = y0Var.l1(this.f5736v, new p340w0.a() { // from class: M.j
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f5723a.w(y0Var, (y0.b) obj);
            }
        });
        this.f5734q.j(surfaceL1);
        this.f5731A.put(y0Var, surfaceL1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f5739y = true;
        m();
    }

    @Override // p354x.z0
    public void a(final y0 y0Var) {
        if (this.f5740z.get()) {
            y0Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: M.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f5717q.x(y0Var);
            }
        };
        Objects.requireNonNull(y0Var);
        o(runnable, new RunnableC0830k(y0Var));
    }

    @Override // p354x.z0
    public void b(final J0 j10) {
        if (this.f5740z.get()) {
            j10.G();
            return;
        }
        Runnable runnable = new Runnable() { // from class: M.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f5712q.v(j10);
            }
        };
        Objects.requireNonNull(j10);
        o(runnable, new RunnableC0832m(j10));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f5740z.get() || (surfaceTexture2 = this.f5732B) == null || this.f5733C == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f5733C.updateTexImage();
        for (Map.Entry<y0, Surface> entry : this.f5731A.entrySet()) {
            Surface value = entry.getValue();
            y0 key = entry.getKey();
            if (key.f() == 34) {
                try {
                    this.f5734q.v(surfaceTexture.getTimestamp(), value, key, this.f5732B, this.f5733C);
                } catch (RuntimeException e10) {
                    C3236g0.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            }
        }
    }

    @Override // L.S
    public void release() {
        if (this.f5740z.getAndSet(true)) {
            return;
        }
        n(new Runnable() { // from class: M.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f5711q.y();
            }
        });
    }

    o(C c10, Map<N.d.e, L.C> map, B b10, B b11) {
        this.f5738x = 0;
        this.f5739y = false;
        this.f5740z = new AtomicBoolean(false);
        this.f5731A = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f5735u = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f5737w = handler;
        this.f5736v = E.c.f(handler);
        this.f5734q = new c(b10, b11);
        try {
            p(c10, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q() {
    }
}
