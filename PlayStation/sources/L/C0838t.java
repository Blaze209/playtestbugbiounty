package L;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import p354x.C3236g0;
import p354x.J0;
import p354x.y0;

/* JADX INFO: renamed from: L.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class C0838t implements S, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Map<y0, Surface> f5339A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f5340B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f5341C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final List<b> f5342D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0844z f5343q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final HandlerThread f5344u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Executor f5345v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Handler f5346w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicBoolean f5347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float[] f5348y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float[] f5349z;

    /* JADX INFO: renamed from: L.t$a */
    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static p189m.a<p354x.C, S> f5350a = new p189m.a() { // from class: L.s
            @Override // p189m.a
            public final Object apply(Object obj) {
                return new C0838t((p354x.C) obj);
            }
        };

        public static S a(p354x.C c10) {
            return f5350a.apply(c10);
        }
    }

    /* JADX INFO: renamed from: L.t$b */
    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    static abstract class b {
        b() {
        }

        static C0820a d(int i10, int i11, androidx.concurrent.futures.c.a<Void> aVar) {
            return new C0820a(i10, i11, aVar);
        }

        abstract androidx.concurrent.futures.c.a<Void> a();

        abstract int b();

        abstract int c();
    }

    C0838t(p354x.C c10) {
        this(c10, Collections.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(J0 j10, J0.h hVar) {
        N.d.e eVar = N.d.e.DEFAULT;
        if (j10.n().d() && hVar.e()) {
            eVar = N.d.e.YUV;
        }
        this.f5343q.o(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(J0 j10, SurfaceTexture surfaceTexture, Surface surface, J0.g gVar) {
        j10.k();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        this.f5340B--;
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(final J0 j10) {
        this.f5340B++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(this.f5343q.g());
        surfaceTexture.setDefaultBufferSize(j10.p().getWidth(), j10.p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        j10.E(this.f5345v, new J0.i() { // from class: L.p
            @Override // x.J0.i
            public final void a(J0.h hVar) {
                this.f5329a.A(j10, hVar);
            }
        });
        j10.D(surface, this.f5345v, new p340w0.a() { // from class: L.q
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f5331a.B(j10, surfaceTexture, surface, (J0.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(this, this.f5346w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(y0 y0Var, y0.b bVar) {
        y0Var.close();
        Surface surfaceRemove = this.f5339A.remove(y0Var);
        if (surfaceRemove != null) {
            this.f5343q.r(surfaceRemove);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(final y0 y0Var) {
        Surface surfaceL1 = y0Var.l1(this.f5345v, new p340w0.a() { // from class: L.o
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f5327a.D(y0Var, (y0.b) obj);
            }
        });
        this.f5343q.j(surfaceL1);
        this.f5339A.put(y0Var, surfaceL1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.f5341C = true;
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(b bVar) {
        this.f5342D.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(androidx.concurrent.futures.c.a aVar) {
        aVar.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object I(int i10, int i11, final androidx.concurrent.futures.c.a aVar) {
        final C0820a c0820aD = b.d(i10, i11, aVar);
        s(new Runnable() { // from class: L.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f5317q.G(c0820aD);
            }
        }, new Runnable() { // from class: L.i
            @Override // java.lang.Runnable
            public final void run() {
                C0838t.H(aVar);
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    private void J(p262qc.s<Surface, Size, float[]> sVar) {
        if (this.f5342D.isEmpty()) {
            return;
        }
        if (sVar == null) {
            t(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator<b> it = this.f5342D.iterator();
                int iC = -1;
                int iB = -1;
                Bitmap bitmapU = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b next = it.next();
                    if (iC != next.c() || bitmapU == null) {
                        iC = next.c();
                        if (bitmapU != null) {
                            bitmapU.recycle();
                        }
                        bitmapU = u(sVar.e(), sVar.f(), iC);
                        iB = -1;
                    }
                    if (iB != next.b()) {
                        byteArrayOutputStream.reset();
                        iB = next.b();
                        bitmapU.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surfaceD = sVar.d();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.q(surfaceD, byteArray);
                    next.a().c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            t(e10);
        }
    }

    private void q() {
        if (this.f5341C && this.f5340B == 0) {
            Iterator<y0> it = this.f5339A.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            Iterator<b> it2 = this.f5342D.iterator();
            while (it2.hasNext()) {
                it2.next().a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f5339A.clear();
            this.f5343q.k();
            this.f5344u.quit();
        }
    }

    private void r(Runnable runnable) {
        s(runnable, new Runnable() { // from class: L.e
            @Override // java.lang.Runnable
            public final void run() {
                C0838t.w();
            }
        });
    }

    private void s(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f5345v.execute(new Runnable() { // from class: L.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5311q.x(runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            C3236g0.m("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void t(Throwable th) {
        Iterator<b> it = this.f5342D.iterator();
        while (it.hasNext()) {
            it.next().a().f(th);
        }
        this.f5342D.clear();
    }

    private Bitmap u(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        D.o.c(fArr2, i10, 0.5f, 0.5f);
        D.o.d(fArr2, 0.5f);
        return this.f5343q.p(D.t.p(size, i10), fArr2);
    }

    private void v(final p354x.C c10, final Map<N.d.e, C> map) {
        try {
            androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: L.d
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return this.f5308a.y(c10, map, aVar);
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
    public /* synthetic */ void x(Runnable runnable, Runnable runnable2) {
        if (this.f5341C) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object y(final p354x.C c10, final Map map, final androidx.concurrent.futures.c.a aVar) {
        r(new Runnable() { // from class: L.r
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f5335q.z(c10, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(p354x.C c10, Map map, androidx.concurrent.futures.c.a aVar) throws Throwable {
        try {
            this.f5343q.h(c10, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    @Override // p354x.z0
    public void a(final y0 y0Var) {
        if (this.f5347x.get()) {
            y0Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: L.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f5320q.E(y0Var);
            }
        };
        Objects.requireNonNull(y0Var);
        s(runnable, new RunnableC0830k(y0Var));
    }

    @Override // p354x.z0
    public void b(final J0 j10) {
        if (this.f5347x.get()) {
            j10.G();
            return;
        }
        Runnable runnable = new Runnable() { // from class: L.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f5323q.C(j10);
            }
        };
        Objects.requireNonNull(j10);
        s(runnable, new RunnableC0832m(j10));
    }

    @Override // L.S
    public com.google.common.util.concurrent.q<Void> c(final int i10, final int i11) {
        return F.n.B(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: L.g
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f5314a.I(i10, i11, aVar);
            }
        }));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f5347x.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f5348y);
        p262qc.s<Surface, Size, float[]> sVar = null;
        for (Map.Entry<y0, Surface> entry : this.f5339A.entrySet()) {
            Surface value = entry.getValue();
            y0 key = entry.getKey();
            key.J(this.f5349z, this.f5348y);
            if (key.f() == 34) {
                try {
                    this.f5343q.n(surfaceTexture.getTimestamp(), this.f5349z, value);
                } catch (RuntimeException e10) {
                    C3236g0.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                p340w0.f.j(key.f() == 256, "Unsupported format: " + key.f());
                p340w0.f.j(sVar == null, "Only one JPEG output is supported.");
                sVar = new p262qc.s<>(value, key.a(), (float[]) this.f5349z.clone());
            }
        }
        try {
            J(sVar);
        } catch (RuntimeException e11) {
            t(e11);
        }
    }

    @Override // L.S
    public void release() {
        if (this.f5347x.getAndSet(true)) {
            return;
        }
        r(new Runnable() { // from class: L.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f5326q.F();
            }
        });
    }

    C0838t(p354x.C c10, Map<N.d.e, C> map) {
        this.f5347x = new AtomicBoolean(false);
        this.f5348y = new float[16];
        this.f5349z = new float[16];
        this.f5339A = new LinkedHashMap();
        this.f5340B = 0;
        this.f5341C = false;
        this.f5342D = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f5344u = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f5346w = handler;
        this.f5345v = E.c.f(handler);
        this.f5343q = new C0844z();
        try {
            v(c10, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w() {
    }
}
