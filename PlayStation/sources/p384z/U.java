package p384z;

import A.T0;
import E.c;
import L.A;
import L.B;
import L.C0839u;
import L.C0843y;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.n;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p340w0.f;
import p354x.C3236g0;
import p354x.X;
import p354x.Y;

/* JADX INFO: compiled from: ProcessingNode.java */
/* JADX INFO: loaded from: classes.dex */
public class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f50230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C0843y f50231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraCharacteristics f50232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C3346y f50233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f50234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A<b, B<n>> f50235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private A<B.a, B<byte[]>> f50236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private A<C3332j.b, B<byte[]>> f50237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private A<F.a, X.h> f50238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A<B<byte[]>, B<Bitmap>> f50239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private A<B<n>, n> f50240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private A<B<byte[]>, B<n>> f50241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private A<B<n>, Bitmap> f50242m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private A<B<Bitmap>, B<Bitmap>> f50243n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final T0 f50244o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f50245p;

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class a {
        a() {
        }

        static a e(int i10, List<Integer> list) {
            return new C3328f(new C0839u(), new C0839u(), i10, list);
        }

        abstract C0839u<b> a();

        abstract int b();

        abstract List<Integer> c();

        abstract C0839u<b> d();
    }

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class b {
        b() {
        }

        static b c(V v10, n nVar) {
            return new C3329g(v10, nVar);
        }

        abstract n a();

        abstract V b();
    }

    U(Executor executor, CameraCharacteristics cameraCharacteristics, C0843y c0843y) {
        this(executor, cameraCharacteristics, c0843y, androidx.camera.core.internal.compat.quirk.a.c());
    }

    private B<byte[]> i(B<byte[]> b10, int i10) {
        f.i(K.b.j(b10.e()));
        B<Bitmap> bApply = this.f50239j.apply(b10);
        A<B<Bitmap>, B<Bitmap>> a10 = this.f50243n;
        if (a10 != null) {
            bApply = a10.apply(bApply);
        }
        return this.f50237h.apply(C3332j.b.c(bApply, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(final b bVar) {
        if (bVar.b().l()) {
            bVar.a().close();
        } else {
            this.f50230a.execute(new Runnable() { // from class: z.O
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50220q.n(bVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(final b bVar) {
        if (!bVar.b().l()) {
            this.f50230a.execute(new Runnable() { // from class: z.N
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50218q.p(bVar);
                }
            });
        } else {
            C3236g0.l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.a().close();
        }
    }

    private X.h w(B<n> b10, X.g gVar, int i10) {
        B<byte[]> bApply = this.f50236g.apply(B.a.c(b10, i10));
        if (bApply.i() || this.f50243n != null) {
            bApply = i(bApply, i10);
        }
        A<F.a, X.h> a10 = this.f50238i;
        Objects.requireNonNull(gVar);
        return a10.apply(F.a.c(bApply, gVar));
    }

    private X.h x(B<n> b10, X.g gVar) throws Y {
        if (this.f50233d == null) {
            if (this.f50232c == null) {
                throw new Y(0, "CameraCharacteristics is null, DngCreator cannot be created", null);
            }
            if (b10.a().j() == null) {
                throw new Y(0, "CameraCaptureResult is null, DngCreator cannot be created", null);
            }
            CameraCharacteristics cameraCharacteristics = this.f50232c;
            Objects.requireNonNull(cameraCharacteristics);
            CaptureResult captureResultJ = b10.a().j();
            Objects.requireNonNull(captureResultJ);
            this.f50233d = new C3346y(cameraCharacteristics, captureResultJ);
        }
        C3346y c3346y = this.f50233d;
        n nVarC = b10.c();
        int iF = b10.f();
        Objects.requireNonNull(gVar);
        return c3346y.apply(C3346y.a.d(nVarC, iF, gVar));
    }

    private void y(final V v10, final Y y10) {
        c.e().execute(new Runnable() { // from class: z.T
            @Override // java.lang.Runnable
            public final void run() {
                v10.u(y10);
            }
        });
    }

    n r(b bVar) {
        V vB = bVar.b();
        B<n> bApply = this.f50235f.apply(bVar);
        List<Integer> listC = this.f50234e.c();
        f.a(!listC.isEmpty());
        int iIntValue = listC.get(0).intValue();
        if ((bApply.e() == 35 || this.f50243n != null || this.f50245p) && iIntValue == 256) {
            B<byte[]> bApply2 = this.f50236g.apply(B.a.c(bApply, vB.c()));
            if (this.f50243n != null) {
                bApply2 = i(bApply2, vB.c());
            }
            bApply = this.f50241l.apply(bApply2);
        }
        n nVarApply = this.f50240k.apply(bApply);
        if (listC.size() > 1) {
            vB.k().z(nVarApply.f(), true);
        }
        return nVarApply;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void n(b bVar) {
        final V vB = bVar.b();
        try {
            boolean z10 = true;
            if (this.f50234e.c().size() <= 1) {
                z10 = false;
            }
            if (bVar.b().m()) {
                final n nVarR = r(bVar);
                c.e().execute(new Runnable() { // from class: z.P
                    @Override // java.lang.Runnable
                    public final void run() {
                        vB.q(nVarR);
                    }
                });
            } else {
                final X.h hVarT = t(bVar);
                if (!z10 || vB.k().s()) {
                    c.e().execute(new Runnable() { // from class: z.Q
                        @Override // java.lang.Runnable
                        public final void run() {
                            vB.r(hVarT);
                        }
                    });
                }
            }
        } catch (OutOfMemoryError e10) {
            y(vB, new Y(0, "Processing failed due to low memory.", e10));
        } catch (RuntimeException e11) {
            y(vB, new Y(0, "Processing failed.", e11));
        } catch (Y e12) {
            y(vB, e12);
        }
    }

    X.h t(b bVar) throws Y {
        List<Integer> listC = this.f50234e.c();
        f.a(!listC.isEmpty());
        boolean z10 = false;
        Integer num = listC.get(0);
        int iIntValue = num.intValue();
        f.b(K.b.j(iIntValue) || K.b.k(iIntValue), String.format("On-disk capture only support JPEG and JPEG/R and RAW output formats. Output format: %s", num));
        V vB = bVar.b();
        f.b(vB.d() != null, "OutputFileOptions cannot be empty");
        B<n> bApply = this.f50235f.apply(bVar);
        if (listC.size() <= 1) {
            if (iIntValue != 32) {
                X.g gVarD = vB.d();
                Objects.requireNonNull(gVarD);
                return w(bApply, gVarD, vB.c());
            }
            X.g gVarD2 = vB.d();
            Objects.requireNonNull(gVarD2);
            return x(bApply, gVarD2);
        }
        if (vB.d() != null && vB.g() != null) {
            z10 = true;
        }
        f.b(z10, "The number of OutputFileOptions for simultaneous capture should be at least two");
        if (bApply.e() != 32) {
            X.g gVarG = vB.g();
            Objects.requireNonNull(gVarG);
            X.h hVarW = w(bApply, gVarG, vB.c());
            vB.k().z(256, true);
            return hVarW;
        }
        X.g gVarD3 = vB.d();
        Objects.requireNonNull(gVarD3);
        X.h hVarX = x(bApply, gVarD3);
        vB.k().z(32, true);
        return hVarX;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void p(b bVar) {
        List<Integer> listC = this.f50234e.c();
        boolean z10 = true;
        f.a(!listC.isEmpty());
        Integer num = listC.get(0);
        int iIntValue = num.intValue();
        if (iIntValue != 35 && iIntValue != 256) {
            z10 = false;
        }
        f.b(z10, String.format("Postview only support YUV and JPEG output formats. Output format: %s", num));
        final V vB = bVar.b();
        try {
            final Bitmap bitmapApply = this.f50242m.apply(this.f50235f.apply(bVar));
            c.e().execute(new Runnable() { // from class: z.S
                @Override // java.lang.Runnable
                public final void run() {
                    vB.t(bitmapApply);
                }
            });
        } catch (Exception e10) {
            bVar.a().close();
            C3236g0.d("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    public Void z(a aVar) {
        this.f50234e = aVar;
        aVar.a().a(new p340w0.a() { // from class: z.L
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f50216a.o((U.b) obj);
            }
        });
        aVar.d().a(new p340w0.a() { // from class: z.M
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f50217a.q((U.b) obj);
            }
        });
        this.f50235f = new K();
        this.f50236g = new B(this.f50244o);
        this.f50239j = new E();
        this.f50237h = new C3332j();
        this.f50238i = new F();
        this.f50240k = new H();
        this.f50242m = new A();
        if (aVar.b() == 35 || this.f50231b != null || this.f50245p) {
            this.f50241l = new G();
        }
        C0843y c0843y = this.f50231b;
        if (c0843y == null) {
            return null;
        }
        this.f50243n = new C3333k(c0843y);
        return null;
    }

    U(Executor executor, CameraCharacteristics cameraCharacteristics, C0843y c0843y, T0 t10) {
        if (androidx.camera.core.internal.compat.quirk.a.b(LowMemoryQuirk.class) != null) {
            this.f50230a = c.g(executor);
        } else {
            this.f50230a = executor;
        }
        this.f50231b = c0843y;
        this.f50232c = cameraCharacteristics;
        this.f50244o = t10;
        this.f50245p = t10.a(IncorrectJpegMetadataQuirk.class);
    }

    public void v() {
    }
}
