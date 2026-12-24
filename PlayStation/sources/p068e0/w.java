package p068e0;

import F.n;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.google.common.util.concurrent.q;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p340w0.f;
import p354x.C3236g0;
import p354x.J0;

/* JADX INFO: compiled from: SurfaceViewImplementation.java */
/* JADX INFO: loaded from: classes.dex */
final class w extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    SurfaceView f31782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f31783f;

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    private static class a {
        static void a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    class b implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Size f31785q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private J0 f31786u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private J0 f31787v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private n.a f31788w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Size f31789x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f31790y = false;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f31791z = false;

        b() {
        }

        private boolean b() {
            return (this.f31790y || this.f31786u == null || !Objects.equals(this.f31785q, this.f31789x)) ? false : true;
        }

        private void c() {
            if (this.f31786u != null) {
                C3236g0.a("SurfaceViewImpl", "Request canceled: " + this.f31786u);
                this.f31786u.G();
            }
        }

        private void d() {
            if (this.f31786u != null) {
                C3236g0.a("SurfaceViewImpl", "Surface closed " + this.f31786u);
                this.f31786u.m().d();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(n.a aVar, J0.g gVar) {
            C3236g0.a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.a();
            }
        }

        private boolean g() {
            Surface surface = w.this.f31782e.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            C3236g0.a("SurfaceViewImpl", "Surface set on Preview.");
            final n.a aVar = this.f31788w;
            J0 j10 = this.f31786u;
            Objects.requireNonNull(j10);
            j10.D(surface, androidx.core.content.b.h(w.this.f31782e.getContext()), new p340w0.a() { // from class: e0.x
                @Override // p340w0.a
                public final void accept(Object obj) {
                    w.b.e(aVar, (J0.g) obj);
                }
            });
            this.f31790y = true;
            w.this.f();
            return true;
        }

        void f(J0 j10, n.a aVar) {
            c();
            if (this.f31791z) {
                this.f31791z = false;
                j10.r();
                return;
            }
            this.f31786u = j10;
            this.f31788w = aVar;
            Size sizeP = j10.p();
            this.f31785q = sizeP;
            this.f31790y = false;
            if (g()) {
                return;
            }
            C3236g0.a("SurfaceViewImpl", "Wait for new Surface creation.");
            w.this.f31782e.getHolder().setFixedSize(sizeP.getWidth(), sizeP.getHeight());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            C3236g0.a("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
            this.f31789x = new Size(i11, i12);
            g();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            J0 j10;
            C3236g0.a("SurfaceViewImpl", "Surface created.");
            if (!this.f31791z || (j10 = this.f31787v) == null) {
                return;
            }
            j10.r();
            this.f31787v = null;
            this.f31791z = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C3236g0.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f31790y) {
                d();
            } else {
                c();
            }
            this.f31791z = true;
            J0 j10 = this.f31786u;
            if (j10 != null) {
                this.f31787v = j10;
            }
            this.f31790y = false;
            this.f31786u = null;
            this.f31788w = null;
            this.f31789x = null;
            this.f31785q = null;
        }
    }

    w(FrameLayout frameLayout, f fVar) {
        super(frameLayout, fVar);
        this.f31783f = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(Semaphore semaphore, int i10) {
        if (i10 == 0) {
            C3236g0.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            C3236g0.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
        }
        semaphore.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(J0 j10, n.a aVar) {
        this.f31783f.f(j10, aVar);
    }

    private static boolean o(SurfaceView surfaceView, Size size, J0 j10) {
        return surfaceView != null && Objects.equals(size, j10.p());
    }

    @Override // p068e0.n
    View b() {
        return this.f31782e;
    }

    @Override // p068e0.n
    Bitmap c() {
        SurfaceView surfaceView = this.f31782e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f31782e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f31782e.getWidth(), this.f31782e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        a.a(this.f31782e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: e0.v
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                w.m(semaphore, i10);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            try {
                if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                    C3236g0.c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
                }
            } catch (InterruptedException e10) {
                C3236g0.d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e10);
            }
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // p068e0.n
    void g(final J0 j10, final n.a aVar) {
        if (!o(this.f31782e, this.f31757a, j10)) {
            this.f31757a = j10.p();
            l();
        }
        if (aVar != null) {
            j10.j(androidx.core.content.b.h(this.f31782e.getContext()), new Runnable() { // from class: e0.t
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a();
                }
            });
        }
        this.f31782e.post(new Runnable() { // from class: e0.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f31778q.n(j10, aVar);
            }
        });
    }

    @Override // p068e0.n
    q<Void> i() {
        return n.p(null);
    }

    void l() {
        f.g(this.f31758b);
        f.g(this.f31757a);
        SurfaceView surfaceView = new SurfaceView(this.f31758b.getContext());
        this.f31782e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f31757a.getWidth(), this.f31757a.getHeight()));
        this.f31758b.removeAllViews();
        this.f31758b.addView(this.f31782e);
        this.f31782e.getHolder().addCallback(this.f31783f);
    }

    @Override // p068e0.n
    void d() {
    }

    @Override // p068e0.n
    void e() {
    }
}
