package p354x;

import A.C0639s0;
import A.F0;
import A.G0;
import A.I;
import A.InterfaceC0641t0;
import A.InterfaceC0643u0;
import A.InterfaceC0645v0;
import A.J;
import A.L0;
import A.Z;
import A.Z0;
import A.b1;
import A.e1;
import A.q1;
import A.r1;
import D.s;
import D.t;
import G.k;
import G.m;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.location.Location;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.camera.core.n;
import com.google.common.util.concurrent.q;
import java.io.File;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p384z.C;
import p384z.D;
import p384z.b0;
import p384z.l0;

/* JADX INFO: compiled from: ImageCapture.java */
/* JADX INFO: loaded from: classes.dex */
public final class X extends K0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final c f48527C = new c();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final J.b f48528D = new J.b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Z0.c f48529A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C f48530B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0645v0.a f48531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f48532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicReference<Integer> f48533s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f48534t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f48535u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Rational f48536v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private G.j f48537w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Z0.b f48538x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private D f48539y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b0 f48540z;

    /* JADX INFO: compiled from: ImageCapture.java */
    class a implements C {
        a() {
        }

        @Override // p384z.C
        public q<Void> a(List<A.X> list) {
            return X.this.K0(list);
        }

        @Override // p384z.C
        public void b() {
            X.this.D0();
        }

        @Override // p384z.C
        public void c() {
            X.this.O0();
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class b implements q1.b<X, C0639s0, b>, InterfaceC0643u0.a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G0 f48542a;

        public b() {
            this(G0.f0());
        }

        public static b f(Z z10) {
            return new b(G0.g0(z10));
        }

        @Override // p354x.E
        public F0 b() {
            return this.f48542a;
        }

        public X e() {
            Integer num = (Integer) b().h(C0639s0.f352O, null);
            if (num != null) {
                b().W(InterfaceC0641t0.f370h, num);
            } else if (X.v0(b())) {
                b().W(InterfaceC0641t0.f370h, 32);
            } else if (X.w0(b())) {
                b().W(InterfaceC0641t0.f370h, 32);
                b().W(InterfaceC0641t0.f371i, 256);
            } else if (X.x0(b())) {
                b().W(InterfaceC0641t0.f370h, 4101);
                b().W(InterfaceC0641t0.f372j, C.f48429c);
            } else {
                b().W(InterfaceC0641t0.f370h, 256);
            }
            C0639s0 c0639s0C = c();
            InterfaceC0643u0.m(c0639s0C);
            X x10 = new X(c0639s0C);
            Size size = (Size) b().h(InterfaceC0643u0.f382o, null);
            if (size != null) {
                x10.F0(new Rational(size.getWidth(), size.getHeight()));
            }
            p340w0.f.h((Executor) b().h(G.h.f2654G, E.c.d()), "The IO executor can't be null");
            F0 f0B = b();
            Z.a<Integer> aVar = C0639s0.f350M;
            if (f0B.b(aVar)) {
                Integer num2 = (Integer) b().f(aVar);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3 && b().h(C0639s0.f359V, null) == null) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                }
            }
            return x10;
        }

        @Override // A.q1.b
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C0639s0 c() {
            return new C0639s0(L0.d0(this.f48542a));
        }

        public b h(int i10) {
            b().W(C0639s0.f349L, Integer.valueOf(i10));
            return this;
        }

        public b i(r1.b bVar) {
            b().W(q1.f312C, bVar);
            return this;
        }

        public b j(C c10) {
            b().W(InterfaceC0641t0.f372j, c10);
            return this;
        }

        public b k(int i10) {
            b().W(C0639s0.f353P, Integer.valueOf(i10));
            return this;
        }

        public b l(O.c cVar) {
            b().W(InterfaceC0643u0.f386s, cVar);
            return this;
        }

        public b m(int i10) {
            b().W(q1.f320y, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public b n(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            b().W(InterfaceC0643u0.f378k, Integer.valueOf(i10));
            return this;
        }

        public b o(Class<X> cls) {
            b().W(m.f2671I, cls);
            if (b().h(m.f2670H, null) == null) {
                p(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public b p(String str) {
            b().W(m.f2670H, str);
            return this;
        }

        @Override // A.InterfaceC0643u0.a
        @Deprecated
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b a(Size size) {
            b().W(InterfaceC0643u0.f382o, size);
            return this;
        }

        @Override // A.InterfaceC0643u0.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d(int i10) {
            b().W(InterfaceC0643u0.f379l, Integer.valueOf(i10));
            return this;
        }

        private b(G0 g10) {
            this.f48542a = g10;
            Class cls = (Class) g10.h(m.f2671I, null);
            if (cls == null || cls.equals(X.class)) {
                i(r1.b.IMAGE_CAPTURE);
                o(X.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final O.c f48543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final C0639s0 f48544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final C f48545c;

        static {
            O.c cVarA = new O.c.a().d(O.a.f6378c).f(O.d.f6390c).a();
            f48543a = cVarA;
            C c10 = C.f48430d;
            f48545c = c10;
            f48544b = new b().m(4).n(0).l(cVarA).k(0).j(c10).c();
        }

        public C0639s0 a() {
            return f48544b;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f48546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f48547b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f48548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Location f48549d;

        public Location a() {
            return this.f48549d;
        }

        public boolean b() {
            return this.f48546a;
        }

        public boolean c() {
            return this.f48548c;
        }

        public void d(Location location) {
            this.f48549d = location;
        }

        public void e(boolean z10) {
            this.f48546a = z10;
            this.f48547b = true;
        }

        public String toString() {
            return "Metadata{mIsReversedHorizontal=" + this.f48546a + ", mIsReversedVertical=" + this.f48548c + ", mLocation=" + this.f48549d + "}";
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static abstract class e {
        public abstract void a(int i10);

        public abstract void b();

        public abstract void c(n nVar);

        public abstract void d(Y y10);

        public abstract void e(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f48550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ContentResolver f48551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f48552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ContentValues f48553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final OutputStream f48554e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final d f48555f;

        /* JADX INFO: compiled from: ImageCapture.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private File f48556a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private ContentResolver f48557b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Uri f48558c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private ContentValues f48559d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private OutputStream f48560e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private d f48561f;

            public a(File file) {
                this.f48556a = file;
            }

            public g a() {
                return new g(this.f48556a, this.f48557b, this.f48558c, this.f48559d, this.f48560e, this.f48561f);
            }

            public a b(d dVar) {
                this.f48561f = dVar;
                return this;
            }
        }

        g(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, d dVar) {
            this.f48550a = file;
            this.f48551b = contentResolver;
            this.f48552c = uri;
            this.f48553d = contentValues;
            this.f48554e = outputStream;
            this.f48555f = dVar == null ? new d() : dVar;
        }

        public ContentResolver a() {
            return this.f48551b;
        }

        public ContentValues b() {
            return this.f48553d;
        }

        public File c() {
            return this.f48550a;
        }

        public d d() {
            return this.f48555f;
        }

        public OutputStream e() {
            return this.f48554e;
        }

        public Uri f() {
            return this.f48552c;
        }

        public String toString() {
            return "OutputFileOptions{mFile=" + this.f48550a + ", mContentResolver=" + this.f48551b + ", mSaveCollection=" + this.f48552c + ", mContentValues=" + this.f48553d + ", mOutputStream=" + this.f48554e + ", mMetadata=" + this.f48555f + "}";
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f48562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f48563b;

        public h(Uri uri, int i10) {
            this.f48562a = uri;
            this.f48563b = i10;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface i {
        void a(long j10, j jVar);

        void clear();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface j {
        void a();
    }

    X(C0639s0 c0639s0) {
        super(c0639s0);
        this.f48531q = new InterfaceC0645v0.a() { // from class: x.U
            @Override // A.InterfaceC0645v0.a
            public final void a(InterfaceC0645v0 interfaceC0645v0) {
                X.A0(interfaceC0645v0);
            }
        };
        this.f48533s = new AtomicReference<>(null);
        this.f48535u = -1;
        this.f48536v = null;
        this.f48530B = new a();
        C0639s0 c0639s1 = (C0639s0) k();
        if (c0639s1.b(C0639s0.f349L)) {
            this.f48532r = c0639s1.c0();
        } else {
            this.f48532r = 1;
        }
        this.f48534t = c0639s1.e0(0);
        this.f48537w = G.j.g(c0639s1.i0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A0(InterfaceC0645v0 interfaceC0645v0) {
        try {
            n nVarB = interfaceC0645v0.b();
            try {
                Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + nVarB);
                if (nVarB != null) {
                    nVarB.close();
                }
            } catch (Throwable th) {
                if (nVarB != null) {
                    try {
                        nVarB.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IllegalStateException e10) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void B0(List list) {
        return null;
    }

    private void E0(Executor executor, e eVar, f fVar) {
        Y y10 = new Y(4, "Not bound to a valid Camera [" + this + "]", null);
        if (fVar == null) {
            throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
        }
        fVar.d(y10);
    }

    private void H0() {
        I0(this.f48537w);
    }

    private void I0(i iVar) {
        i().f(iVar);
    }

    private void M0(Executor executor, e eVar, f fVar, g gVar, g gVar2) {
        s.b();
        if (p0() == 3 && this.f48537w.getScreenFlash() == null) {
            throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
        }
        Log.d("ImageCapture", "takePictureInternal");
        J jH = h();
        if (jH == null) {
            E0(executor, eVar, fVar);
            return;
        }
        boolean z10 = k().H() != 0;
        if (z10 && gVar2 == null) {
            throw new IllegalArgumentException("Simultaneous capture RAW and JPEG needs two output file options");
        }
        if (!z10 && gVar2 != null) {
            throw new IllegalArgumentException("Non simultaneous capture cannot have two output file options");
        }
        b0 b0Var = this.f48540z;
        Objects.requireNonNull(b0Var);
        b0Var.g(l0.A(executor, eVar, fVar, gVar, gVar2, s0(), w(), r(jH), q0(), o0(), z10, this.f48538x.r()));
    }

    private void N0() {
        synchronized (this.f48533s) {
            try {
                if (this.f48533s.get() != null) {
                    return;
                }
                i().g(p0());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f0() {
        this.f48537w.f();
        b0 b0Var = this.f48540z;
        if (b0Var != null) {
            b0Var.e();
        }
    }

    private void j0() {
        k0(false);
    }

    private void k0(boolean z10) {
        b0 b0Var;
        Log.d("ImageCapture", "clearPipeline");
        s.b();
        Z0.c cVar = this.f48529A;
        if (cVar != null) {
            cVar.b();
            this.f48529A = null;
        }
        D d10 = this.f48539y;
        if (d10 != null) {
            d10.a();
            this.f48539y = null;
        }
        if (z10 || (b0Var = this.f48540z) == null) {
            return;
        }
        b0Var.e();
        this.f48540z = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ec A[PHI: r5
      0x00ec: PHI (r5v2 int) = (r5v1 int), (r5v1 int), (r5v5 int), (r5v5 int) binds: [B:6:0x004d, B:8:0x0053, B:16:0x0088, B:18:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    private Z0.b l0(String str, C0639s0 c0639s0, e1 e1Var) {
        int i10;
        Size size;
        b1 b1VarR0;
        List<Size> list;
        Size size2;
        s.b();
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, e1Var));
        Size sizeE = e1Var.e();
        J jH = h();
        Objects.requireNonNull(jH);
        boolean z10 = !jH.m();
        if (this.f48539y != null) {
            p340w0.f.i(z10);
            this.f48539y.a();
        }
        int i11 = 35;
        CameraCharacteristics cameraCharacteristics = null;
        if (!((Boolean) k().h(C0639s0.f361X, Boolean.FALSE)).booleanValue() || (b1VarR0 = r0()) == null) {
            i10 = i11;
            size = null;
        } else {
            O.c cVar = (O.c) k().h(C0639s0.f360W, null);
            Map<Integer, List<Size>> mapK = b1VarR0.k(sizeE);
            List<Size> list2 = mapK.get(35);
            if (list2 == null || list2.isEmpty()) {
                i11 = 256;
                list = mapK.get(256);
            } else {
                list = list2;
            }
            if (list == null || list.isEmpty()) {
                i10 = i11;
                size = null;
            } else {
                if (cVar != null) {
                    Collections.sort(list, new D.e(true));
                    J jH2 = h();
                    Rect rectE = jH2.h().e();
                    I iQ = jH2.q();
                    List<Size> listP = k.p(cVar, list, null, t0(), new Rational(rectE.width(), rectE.height()), iQ.a(), iQ.k());
                    if (listP.isEmpty()) {
                        throw new IllegalArgumentException("The postview ResolutionSelector cannot select a valid size for the postview.");
                    }
                    size2 = listP.get(0);
                } else {
                    size2 = (Size) Collections.max(list, new D.e());
                }
                size = size2;
                i10 = i11;
            }
        }
        if (h() != null) {
            try {
                Object objQ = h().q().q();
                if (objQ instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objQ;
                }
            } catch (Exception e10) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e10);
            }
        }
        this.f48539y = new D(c0639s0, sizeE, cameraCharacteristics, m(), z10, size, i10);
        if (this.f48540z == null) {
            this.f48540z = k().t().a(this.f48530B);
        }
        this.f48540z.b(this.f48539y);
        Z0.b bVarF = this.f48539y.f(e1Var.e());
        if (o0() == 2 && !e1Var.f()) {
            i().a(bVarF);
        }
        if (e1Var.d() != null) {
            bVarF.g(e1Var.d());
        }
        Z0.c cVar2 = this.f48529A;
        if (cVar2 != null) {
            cVar2.b();
        }
        Z0.c cVar3 = new Z0.c(new Z0.d() { // from class: x.V
            @Override // A.Z0.d
            public final void a(Z0 z11, Z0.g gVar) {
                this.f48526a.z0(z11, gVar);
            }
        });
        this.f48529A = cVar3;
        bVarF.t(cVar3);
        return bVarF;
    }

    private int n0() {
        J jH = h();
        if (jH != null) {
            return jH.d().k();
        }
        return -1;
    }

    private int q0() {
        C0639s0 c0639s0 = (C0639s0) k();
        if (c0639s0.b(C0639s0.f358U)) {
            return c0639s0.h0();
        }
        int i10 = this.f48532r;
        if (i10 == 0) {
            return 100;
        }
        if (i10 == 1 || i10 == 2) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.f48532r + " is invalid");
    }

    private b1 r0() {
        return h().i().T(null);
    }

    private Rect s0() {
        Rect rectB = B();
        Size sizeG = g();
        Objects.requireNonNull(sizeG);
        if (rectB != null) {
            return rectB;
        }
        if (!K.b.i(this.f48536v)) {
            return new Rect(0, 0, sizeG.getWidth(), sizeG.getHeight());
        }
        J jH = h();
        Objects.requireNonNull(jH);
        int iR = r(jH);
        Rational rational = new Rational(this.f48536v.getDenominator(), this.f48536v.getNumerator());
        if (!t.i(iR)) {
            rational = this.f48536v;
        }
        Rect rectA = K.b.a(sizeG, rational);
        Objects.requireNonNull(rectA);
        return rectA;
    }

    private static boolean u0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean v0(F0 f10) {
        return Objects.equals(f10.h(C0639s0.f353P, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean w0(F0 f10) {
        return Objects.equals(f10.h(C0639s0.f353P, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean x0(F0 f10) {
        return Objects.equals(f10.h(C0639s0.f353P, null), 1);
    }

    private boolean y0() {
        return (h() == null || h().i().T(null) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(Z0 z10, Z0.g gVar) {
        if (h() == null) {
            return;
        }
        this.f48540z.a();
        k0(true);
        Z0.b bVarL0 = l0(j(), (C0639s0) k(), (e1) p340w0.f.g(f()));
        this.f48538x = bVarL0;
        Y(J.a(new Object[]{bVarL0.o()}));
        H();
        this.f48540z.d();
    }

    @Override // p354x.K0
    public q1.b<?, ?, ?> A(Z z10) {
        return b.f(z10);
    }

    void D0() {
        synchronized (this.f48533s) {
            try {
                if (this.f48533s.get() != null) {
                    return;
                }
                this.f48533s.set(Integer.valueOf(p0()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void F0(Rational rational) {
        this.f48536v = rational;
    }

    public void G0(int i10) {
        C3236g0.a("ImageCapture", "setFlashMode: flashMode = " + i10);
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                throw new IllegalArgumentException("Invalid flash mode: " + i10);
            }
            if (this.f48537w.getScreenFlash() == null) {
                throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
            }
            if (h() != null && n0() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
        }
        synchronized (this.f48533s) {
            this.f48535u = i10;
            N0();
        }
    }

    public void J0(int i10) {
        int iT0 = t0();
        if (!V(i10) || this.f48536v == null) {
            return;
        }
        this.f48536v = K.b.g(Math.abs(D.c.b(i10) - D.c.b(iT0)), this.f48536v);
    }

    @Override // p354x.K0
    public void K() {
        p340w0.f.h(h(), "Attached camera cannot be null");
        if (p0() == 3 && n0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    q<Void> K0(List<A.X> list) {
        s.b();
        return F.n.G(i().c(list, this.f48532r, this.f48534t), new p189m.a() { // from class: x.W
            @Override // p189m.a
            public final Object apply(Object obj) {
                return X.B0((List) obj);
            }
        }, E.c.b());
    }

    @Override // p354x.K0
    public void L() {
        C3236g0.a("ImageCapture", "onCameraControlReady");
        N0();
        H0();
    }

    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public void C0(final g gVar, final Executor executor, final f fVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            E.c.e().execute(new Runnable() { // from class: x.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f48522q.C0(gVar, executor, fVar);
                }
            });
        } else {
            M0(executor, null, fVar, gVar, null);
        }
    }

    @Override // p354x.K0
    protected q1<?> M(I i10, q1.b<?, ?, ?> bVar) {
        if (i10.t().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            F0 f0B = bVar.b();
            Z.a<Boolean> aVar = C0639s0.f356S;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(f0B.h(aVar, bool2))) {
                C3236g0.l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                C3236g0.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                bVar.b().W(aVar, bool2);
            }
        }
        boolean zM0 = m0(bVar.b());
        Integer num = (Integer) bVar.b().h(C0639s0.f352O, null);
        if (num != null) {
            p340w0.f.b(!y0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            bVar.b().W(InterfaceC0641t0.f370h, Integer.valueOf(zM0 ? 35 : num.intValue()));
        } else if (v0(bVar.b())) {
            bVar.b().W(InterfaceC0641t0.f370h, 32);
        } else if (w0(bVar.b())) {
            bVar.b().W(InterfaceC0641t0.f370h, 32);
            bVar.b().W(InterfaceC0641t0.f371i, 256);
        } else if (x0(bVar.b())) {
            bVar.b().W(InterfaceC0641t0.f370h, 4101);
            bVar.b().W(InterfaceC0641t0.f372j, C.f48429c);
        } else if (zM0) {
            bVar.b().W(InterfaceC0641t0.f370h, 35);
        } else {
            List list = (List) bVar.b().h(InterfaceC0643u0.f385r, null);
            if (list == null || u0(list, 256)) {
                bVar.b().W(InterfaceC0641t0.f370h, 256);
            } else if (u0(list, 35)) {
                bVar.b().W(InterfaceC0641t0.f370h, 35);
            }
        }
        return bVar.c();
    }

    @Override // p354x.K0
    public void O() {
        f0();
    }

    void O0() {
        synchronized (this.f48533s) {
            try {
                Integer andSet = this.f48533s.getAndSet(null);
                if (andSet == null) {
                    return;
                }
                if (andSet.intValue() != p0()) {
                    N0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p354x.K0
    protected e1 P(Z z10) {
        this.f48538x.g(z10);
        Y(J.a(new Object[]{this.f48538x.o()}));
        return f().g().d(z10).a();
    }

    @Override // p354x.K0
    protected e1 Q(e1 e1Var, e1 e1Var2) {
        Z0.b bVarL0 = l0(j(), (C0639s0) k(), e1Var);
        this.f48538x = bVarL0;
        Y(J.a(new Object[]{bVarL0.o()}));
        F();
        return e1Var;
    }

    @Override // p354x.K0
    public void R() {
        f0();
        j0();
        I0(null);
    }

    @Override // p354x.K0
    public q1<?> l(boolean z10, r1 r1Var) {
        c cVar = f48527C;
        Z zA = r1Var.a(cVar.a().F(), o0());
        if (z10) {
            zA = Z.a0(zA, cVar.a());
        }
        if (zA == null) {
            return null;
        }
        return A(zA).c();
    }

    boolean m0(F0 f10) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        Z.a<Boolean> aVar = C0639s0.f356S;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(f10.h(aVar, bool2))) {
            if (y0()) {
                C3236g0.l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) f10.h(C0639s0.f352O, null);
            if (num == null || num.intValue() == 256) {
                z11 = z10;
            } else {
                C3236g0.l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z11) {
                C3236g0.l("ImageCapture", "Unable to support software JPEG. Disabling.");
                f10.W(aVar, bool2);
            }
        }
        return z11;
    }

    public int o0() {
        return this.f48532r;
    }

    public int p0() {
        int iD0;
        synchronized (this.f48533s) {
            iD0 = this.f48535u;
            if (iD0 == -1) {
                iD0 = ((C0639s0) k()).d0(2);
            }
        }
        return iD0;
    }

    public int t0() {
        return z();
    }

    public String toString() {
        return "ImageCapture:" + p();
    }

    @Override // p354x.K0
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface f {
        void c(h hVar);

        void d(Y y10);

        default void b() {
        }

        default void a(Bitmap bitmap) {
        }

        default void onCaptureProcessProgressed(int i10) {
        }
    }
}
