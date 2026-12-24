package p068e0;

import F.n;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.concurrent.futures.c;
import androidx.core.content.b;
import com.google.common.util.concurrent.q;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p340w0.f;
import p354x.C3236g0;
import p354x.J0;

/* JADX INFO: compiled from: TextureViewImplementation.java */
/* JADX INFO: loaded from: classes.dex */
final class D extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextureView f31676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    SurfaceTexture f31677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    q<J0.g> f31678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    J0 f31679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f31680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    SurfaceTexture f31681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    AtomicReference<c.a<Void>> f31682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    n.a f31683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Executor f31684m;

    /* JADX INFO: compiled from: TextureViewImplementation.java */
    class a implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: e0.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextureViewImplementation.java */
        class C0382a implements F.c<J0.g> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SurfaceTexture f31686a;

            C0382a(SurfaceTexture surfaceTexture) {
                this.f31686a = surfaceTexture;
            }

            @Override // F.c
            public void a(Throwable th) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
            }

            @Override // F.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(J0.g gVar) {
                f.j(gVar.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                C3236g0.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f31686a.release();
                D d10 = D.this;
                if (d10.f31681j != null) {
                    d10.f31681j = null;
                }
            }
        }

        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C3236g0.a("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
            D d10 = D.this;
            d10.f31677f = surfaceTexture;
            if (d10.f31678g == null) {
                d10.u();
                return;
            }
            f.g(d10.f31679h);
            C3236g0.a("TextureViewImpl", "Surface invalidated " + D.this.f31679h);
            D.this.f31679h.m().d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            D d10 = D.this;
            d10.f31677f = null;
            q<J0.g> qVar = d10.f31678g;
            if (qVar == null) {
                C3236g0.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            n.j(qVar, new C0382a(surfaceTexture), b.h(D.this.f31676e.getContext()));
            D.this.f31681j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C3236g0.a("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            c.a<Void> andSet = D.this.f31682k.getAndSet(null);
            if (andSet != null) {
                andSet.c(null);
            }
            D.this.getClass();
            Executor executor = D.this.f31684m;
        }
    }

    D(FrameLayout frameLayout, f fVar) {
        super(frameLayout, fVar);
        this.f31680i = false;
        this.f31682k = new AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(J0 j10) {
        J0 j11 = this.f31679h;
        if (j11 != null && j11 == j10) {
            this.f31679h = null;
            this.f31678g = null;
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(Surface surface, final c.a aVar) {
        C3236g0.a("TextureViewImpl", "Surface set on Preview.");
        J0 j10 = this.f31679h;
        Executor executorB = E.c.b();
        Objects.requireNonNull(aVar);
        j10.D(surface, executorB, new p340w0.a() { // from class: e0.y
            @Override // p340w0.a
            public final void accept(Object obj) {
                aVar.c((J0.g) obj);
            }
        });
        return "provideSurface[request=" + this.f31679h + " surface=" + surface + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(Surface surface, q qVar, J0 j10) {
        C3236g0.a("TextureViewImpl", "Safe to release surface.");
        s();
        surface.release();
        if (this.f31678g == qVar) {
            this.f31678g = null;
        }
        if (this.f31679h == j10) {
            this.f31679h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(c.a aVar) {
        this.f31682k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    private void s() {
        n.a aVar = this.f31683l;
        if (aVar != null) {
            aVar.a();
            this.f31683l = null;
        }
    }

    private void t() {
        if (!this.f31680i || this.f31681j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f31676e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f31681j;
        if (surfaceTexture != surfaceTexture2) {
            this.f31676e.setSurfaceTexture(surfaceTexture2);
            this.f31681j = null;
            this.f31680i = false;
        }
    }

    @Override // p068e0.n
    View b() {
        return this.f31676e;
    }

    @Override // p068e0.n
    Bitmap c() {
        TextureView textureView = this.f31676e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f31676e.getBitmap();
    }

    @Override // p068e0.n
    void d() {
        t();
    }

    @Override // p068e0.n
    void e() {
        this.f31680i = true;
    }

    @Override // p068e0.n
    void g(final J0 j10, n.a aVar) {
        this.f31757a = j10.p();
        this.f31683l = aVar;
        n();
        J0 j11 = this.f31679h;
        if (j11 != null) {
            j11.G();
        }
        this.f31679h = j10;
        j10.j(b.h(this.f31676e.getContext()), new Runnable() { // from class: e0.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f31794q.o(j10);
            }
        });
        u();
    }

    @Override // p068e0.n
    q<Void> i() {
        return c.a(new c.InterfaceC0194c() { // from class: e0.A
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f31669a.r(aVar);
            }
        });
    }

    public void n() {
        f.g(this.f31758b);
        f.g(this.f31757a);
        TextureView textureView = new TextureView(this.f31758b.getContext());
        this.f31676e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f31757a.getWidth(), this.f31757a.getHeight()));
        this.f31676e.setSurfaceTextureListener(new a());
        this.f31758b.removeAllViews();
        this.f31758b.addView(this.f31676e);
    }

    void u() {
        SurfaceTexture surfaceTexture;
        Size size = this.f31757a;
        if (size == null || (surfaceTexture = this.f31677f) == null || this.f31679h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f31757a.getHeight());
        final Surface surface = new Surface(this.f31677f);
        final J0 j10 = this.f31679h;
        final q<J0.g> qVarA = c.a(new c.InterfaceC0194c() { // from class: e0.B
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(c.a aVar) {
                return this.f31670a.p(surface, aVar);
            }
        });
        this.f31678g = qVarA;
        qVarA.d(new Runnable() { // from class: e0.C
            @Override // java.lang.Runnable
            public final void run() {
                this.f31672q.q(surface, qVarA, j10);
            }
        }, b.h(this.f31676e.getContext()));
        f();
    }
}
