package p358x3;

import D3.h;
import G3.c;
import I3.v;
import K3.d;
import K3.e;
import K3.g;
import K3.i;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class L extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final boolean f49232m0 = false;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final List<String> f49233n0 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Executor f49234o0 = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new e());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C3.b f49235A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f49236B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private C3.a f49237C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Map<String, Typeface> f49238D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    String f49239E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    C3287b f49240F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    d0 f49241G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final N f49242H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f49243I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f49244J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private c f49245K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f49246L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f49247M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f49248N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f49249O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f49250P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private b0 f49251Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f49252R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final Matrix f49253S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Bitmap f49254T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private Canvas f49255U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Rect f49256V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private RectF f49257W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Paint f49258X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Rect f49259Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Rect f49260Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private RectF f49261a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private RectF f49262b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Matrix f49263c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Matrix f49264d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f49265e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private EnumC3286a f49266f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f49267g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Semaphore f49268h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Handler f49269i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Runnable f49270j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Runnable f49271k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f49272l0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C3296k f49273q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f49274u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f49275v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f49276w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f49277x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f49278y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ArrayList<a> f49279z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LottieDrawable.java */
    interface a {
        void a(C3296k c3296k);
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    public L() {
        g gVar = new g();
        this.f49274u = gVar;
        this.f49275v = true;
        this.f49276w = false;
        this.f49277x = false;
        this.f49278y = b.NONE;
        this.f49279z = new ArrayList<>();
        this.f49242H = new N();
        this.f49243I = false;
        this.f49244J = true;
        this.f49246L = 255;
        this.f49250P = false;
        this.f49251Q = b0.AUTOMATIC;
        this.f49252R = false;
        this.f49253S = new Matrix();
        this.f49265e0 = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: x3.F
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f49223a.i0(valueAnimator);
            }
        };
        this.f49267g0 = animatorUpdateListener;
        this.f49268h0 = new Semaphore(1);
        this.f49271k0 = new Runnable() { // from class: x3.G
            @Override // java.lang.Runnable
            public final void run() {
                this.f49224q.k0();
            }
        };
        this.f49272l0 = -3.4028235E38f;
        gVar.addUpdateListener(animatorUpdateListener);
    }

    private void C(int i10, int i11) {
        Bitmap bitmap = this.f49254T;
        if (bitmap == null || bitmap.getWidth() < i10 || this.f49254T.getHeight() < i11) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.f49254T = bitmapCreateBitmap;
            this.f49255U.setBitmap(bitmapCreateBitmap);
            this.f49265e0 = true;
            return;
        }
        if (this.f49254T.getWidth() > i10 || this.f49254T.getHeight() > i11) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f49254T, 0, 0, i10, i11);
            this.f49254T = bitmapCreateBitmap2;
            this.f49255U.setBitmap(bitmapCreateBitmap2);
            this.f49265e0 = true;
        }
    }

    private void D() {
        if (this.f49255U != null) {
            return;
        }
        this.f49255U = new Canvas();
        this.f49262b0 = new RectF();
        this.f49263c0 = new Matrix();
        this.f49264d0 = new Matrix();
        this.f49256V = new Rect();
        this.f49257W = new RectF();
        this.f49258X = new p373y3.a();
        this.f49259Y = new Rect();
        this.f49260Z = new Rect();
        this.f49261a0 = new RectF();
    }

    private void D0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    private Context K() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private C3.a L() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f49237C == null) {
            C3.a aVar = new C3.a(getCallback(), this.f49240F);
            this.f49237C = aVar;
            String str = this.f49239E;
            if (str != null) {
                aVar.c(str);
            }
        }
        return this.f49237C;
    }

    private C3.b N() {
        C3.b bVar = this.f49235A;
        if (bVar != null && !bVar.b(K())) {
            this.f49235A = null;
        }
        if (this.f49235A == null) {
            this.f49235A = new C3.b(getCallback(), this.f49236B, null, this.f49273q.j());
        }
        return this.f49235A;
    }

    private boolean c0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(D3.e eVar, Object obj, L3.c cVar, C3296k c3296k) {
        r(eVar, obj, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(ValueAnimator valueAnimator) {
        if (F()) {
            invalidateSelf();
            return;
        }
        c cVar = this.f49245K;
        if (cVar != null) {
            cVar.N(this.f49274u.l());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0() {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    private boolean j1() {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            return false;
        }
        float f10 = this.f49272l0;
        float fL = this.f49274u.l();
        this.f49272l0 = fL;
        return Math.abs(fL - f10) * c3296k.d() >= 50.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0() {
        c cVar = this.f49245K;
        if (cVar == null) {
            return;
        }
        try {
            this.f49268h0.acquire();
            cVar.N(this.f49274u.l());
            if (f49232m0 && this.f49265e0) {
                if (this.f49269i0 == null) {
                    this.f49269i0 = new Handler(Looper.getMainLooper());
                    this.f49270j0 = new Runnable() { // from class: x3.B
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f49217q.j0();
                        }
                    };
                }
                this.f49269i0.post(this.f49270j0);
            }
        } catch (InterruptedException unused) {
        } finally {
            this.f49268h0.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(C3296k c3296k) {
        y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(C3296k c3296k) {
        B0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(int i10, C3296k c3296k) {
        M0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(String str, C3296k c3296k) {
        S0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(int i10, C3296k c3296k) {
        R0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(float f10, C3296k c3296k) {
        T0(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(String str, C3296k c3296k) {
        V0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(int i10, int i11, C3296k c3296k) {
        U0(i10, i11);
    }

    private void t() {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            return;
        }
        c cVar = new c(this, v.b(c3296k), c3296k.k(), c3296k);
        this.f49245K = cVar;
        if (this.f49248N) {
            cVar.L(true);
        }
        this.f49245K.R(this.f49244J);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(int i10, C3296k c3296k) {
        W0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(String str, C3296k c3296k) {
        X0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(float f10, C3296k c3296k) {
        Y0(f10);
    }

    private void w() {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            return;
        }
        this.f49252R = this.f49251Q.d(Build.VERSION.SDK_INT, c3296k.q(), c3296k.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(float f10, C3296k c3296k) {
        b1(f10);
    }

    private void x(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void y(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void z(Canvas canvas) {
        c cVar = this.f49245K;
        C3296k c3296k = this.f49273q;
        if (cVar == null || c3296k == null) {
            return;
        }
        this.f49253S.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.f49253S.preScale(bounds.width() / c3296k.b().width(), bounds.height() / c3296k.b().height());
            this.f49253S.preTranslate(bounds.left, bounds.top);
        }
        cVar.h(canvas, this.f49253S, this.f49246L);
    }

    private void z0(Canvas canvas, c cVar) {
        if (this.f49273q == null || cVar == null) {
            return;
        }
        D();
        canvas.getMatrix(this.f49263c0);
        canvas.getClipBounds(this.f49256V);
        x(this.f49256V, this.f49257W);
        this.f49263c0.mapRect(this.f49257W);
        y(this.f49257W, this.f49256V);
        if (this.f49244J) {
            this.f49262b0.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.f(this.f49262b0, null, false);
        }
        this.f49263c0.mapRect(this.f49262b0);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        D0(this.f49262b0, fWidth, fHeight);
        if (!c0()) {
            RectF rectF = this.f49262b0;
            Rect rect = this.f49256V;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f49262b0.width());
        int iCeil2 = (int) Math.ceil(this.f49262b0.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        C(iCeil, iCeil2);
        if (this.f49265e0) {
            this.f49253S.set(this.f49263c0);
            this.f49253S.preScale(fWidth, fHeight);
            Matrix matrix = this.f49253S;
            RectF rectF2 = this.f49262b0;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f49254T.eraseColor(0);
            cVar.h(this.f49255U, this.f49253S, this.f49246L);
            this.f49263c0.invert(this.f49264d0);
            this.f49264d0.mapRect(this.f49261a0, this.f49262b0);
            y(this.f49261a0, this.f49260Z);
        }
        this.f49259Y.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f49254T, this.f49259Y, this.f49260Z, this.f49258X);
    }

    public void A(M m10, boolean z10) {
        boolean zA = this.f49242H.a(m10, z10);
        if (this.f49273q == null || !zA) {
            return;
        }
        t();
    }

    public List<D3.e> A0(D3.e eVar) {
        if (this.f49245K == null) {
            d.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f49245K.e(eVar, 0, arrayList, new D3.e(new String[0]));
        return arrayList;
    }

    public void B() {
        this.f49279z.clear();
        this.f49274u.k();
        if (isVisible()) {
            return;
        }
        this.f49278y = b.NONE;
    }

    public void B0() {
        if (this.f49245K == null) {
            this.f49279z.add(new a() { // from class: x3.C
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49218a.m0(c3296k);
                }
            });
            return;
        }
        w();
        if (s(K()) || X() == 0) {
            if (isVisible()) {
                this.f49274u.z();
                this.f49278y = b.NONE;
            } else {
                this.f49278y = b.RESUME;
            }
        }
        if (s(K())) {
            return;
        }
        M0((int) (Z() < 0.0f ? T() : S()));
        this.f49274u.k();
        if (isVisible()) {
            return;
        }
        this.f49278y = b.NONE;
    }

    public void C0() {
        this.f49274u.B();
    }

    public EnumC3286a E() {
        EnumC3286a enumC3286a = this.f49266f0;
        return enumC3286a != null ? enumC3286a : C3290e.d();
    }

    public void E0(boolean z10) {
        this.f49249O = z10;
    }

    public boolean F() {
        return E() == EnumC3286a.ENABLED;
    }

    public void F0(EnumC3286a enumC3286a) {
        this.f49266f0 = enumC3286a;
    }

    public Bitmap G(String str) {
        C3.b bVarN = N();
        if (bVarN != null) {
            return bVarN.a(str);
        }
        return null;
    }

    public void G0(boolean z10) {
        if (z10 != this.f49250P) {
            this.f49250P = z10;
            invalidateSelf();
        }
    }

    public boolean H() {
        return this.f49250P;
    }

    public void H0(boolean z10) {
        if (z10 != this.f49244J) {
            this.f49244J = z10;
            c cVar = this.f49245K;
            if (cVar != null) {
                cVar.R(z10);
            }
            invalidateSelf();
        }
    }

    public boolean I() {
        return this.f49244J;
    }

    public boolean I0(C3296k c3296k) {
        if (this.f49273q == c3296k) {
            return false;
        }
        this.f49265e0 = true;
        v();
        this.f49273q = c3296k;
        t();
        this.f49274u.C(c3296k);
        b1(this.f49274u.getAnimatedFraction());
        Iterator it = new ArrayList(this.f49279z).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.a(c3296k);
            }
            it.remove();
        }
        this.f49279z.clear();
        c3296k.v(this.f49247M);
        w();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public C3296k J() {
        return this.f49273q;
    }

    public void J0(String str) {
        this.f49239E = str;
        C3.a aVarL = L();
        if (aVarL != null) {
            aVarL.c(str);
        }
    }

    public void K0(C3287b c3287b) {
        this.f49240F = c3287b;
        C3.a aVar = this.f49237C;
        if (aVar != null) {
            aVar.d(c3287b);
        }
    }

    public void L0(Map<String, Typeface> map) {
        if (map == this.f49238D) {
            return;
        }
        this.f49238D = map;
        invalidateSelf();
    }

    public int M() {
        return (int) this.f49274u.m();
    }

    public void M0(final int i10) {
        if (this.f49273q == null) {
            this.f49279z.add(new a() { // from class: x3.K
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49230a.n0(i10, c3296k);
                }
            });
        } else {
            this.f49274u.E(i10);
        }
    }

    @Deprecated
    public void N0(boolean z10) {
        this.f49276w = z10;
    }

    public String O() {
        return this.f49236B;
    }

    public void O0(InterfaceC3288c interfaceC3288c) {
        C3.b bVar = this.f49235A;
        if (bVar != null) {
            bVar.d(interfaceC3288c);
        }
    }

    public O P(String str) {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            return null;
        }
        return c3296k.j().get(str);
    }

    public void P0(String str) {
        this.f49236B = str;
    }

    public boolean Q() {
        return this.f49243I;
    }

    public void Q0(boolean z10) {
        this.f49243I = z10;
    }

    public h R() {
        Iterator<String> it = f49233n0.iterator();
        h hVarL = null;
        while (it.hasNext()) {
            hVarL = this.f49273q.l(it.next());
            if (hVarL != null) {
                break;
            }
        }
        return hVarL;
    }

    public void R0(final int i10) {
        if (this.f49273q == null) {
            this.f49279z.add(new a() { // from class: x3.w
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49478a.p0(i10, c3296k);
                }
            });
        } else {
            this.f49274u.F(i10 + 0.99f);
        }
    }

    public float S() {
        return this.f49274u.o();
    }

    public void S0(final String str) {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            this.f49279z.add(new a() { // from class: x3.D
                @Override // x3.L.a
                public final void a(C3296k c3296k2) {
                    this.f49219a.o0(str, c3296k2);
                }
            });
            return;
        }
        h hVarL = c3296k.l(str);
        if (hVarL != null) {
            R0((int) (hVarL.f1593b + hVarL.f1594c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public float T() {
        return this.f49274u.q();
    }

    public void T0(final float f10) {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            this.f49279z.add(new a() { // from class: x3.y
                @Override // x3.L.a
                public final void a(C3296k c3296k2) {
                    this.f49482a.q0(f10, c3296k2);
                }
            });
        } else {
            this.f49274u.F(i.i(c3296k.p(), this.f49273q.f(), f10));
        }
    }

    public Y U() {
        C3296k c3296k = this.f49273q;
        if (c3296k != null) {
            return c3296k.n();
        }
        return null;
    }

    public void U0(final int i10, final int i11) {
        if (this.f49273q == null) {
            this.f49279z.add(new a() { // from class: x3.z
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49484a.s0(i10, i11, c3296k);
                }
            });
        } else {
            this.f49274u.G(i10, i11 + 0.99f);
        }
    }

    public float V() {
        return this.f49274u.l();
    }

    public void V0(final String str) {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            this.f49279z.add(new a() { // from class: x3.v
                @Override // x3.L.a
                public final void a(C3296k c3296k2) {
                    this.f49476a.r0(str, c3296k2);
                }
            });
            return;
        }
        h hVarL = c3296k.l(str);
        if (hVarL != null) {
            int i10 = (int) hVarL.f1593b;
            U0(i10, ((int) hVarL.f1594c) + i10);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public b0 W() {
        return this.f49252R ? b0.SOFTWARE : b0.HARDWARE;
    }

    public void W0(final int i10) {
        if (this.f49273q == null) {
            this.f49279z.add(new a() { // from class: x3.x
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49480a.t0(i10, c3296k);
                }
            });
        } else {
            this.f49274u.H(i10);
        }
    }

    public int X() {
        return this.f49274u.getRepeatCount();
    }

    public void X0(final String str) {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            this.f49279z.add(new a() { // from class: x3.E
                @Override // x3.L.a
                public final void a(C3296k c3296k2) {
                    this.f49221a.u0(str, c3296k2);
                }
            });
            return;
        }
        h hVarL = c3296k.l(str);
        if (hVarL != null) {
            W0((int) hVarL.f1593b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    @SuppressLint({"WrongConstant"})
    public int Y() {
        return this.f49274u.getRepeatMode();
    }

    public void Y0(final float f10) {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            this.f49279z.add(new a() { // from class: x3.I
                @Override // x3.L.a
                public final void a(C3296k c3296k2) {
                    this.f49226a.v0(f10, c3296k2);
                }
            });
        } else {
            W0((int) i.i(c3296k.p(), this.f49273q.f(), f10));
        }
    }

    public float Z() {
        return this.f49274u.r();
    }

    public void Z0(boolean z10) {
        if (this.f49248N == z10) {
            return;
        }
        this.f49248N = z10;
        c cVar = this.f49245K;
        if (cVar != null) {
            cVar.L(z10);
        }
    }

    public d0 a0() {
        return this.f49241G;
    }

    public void a1(boolean z10) {
        this.f49247M = z10;
        C3296k c3296k = this.f49273q;
        if (c3296k != null) {
            c3296k.v(z10);
        }
    }

    public Typeface b0(D3.c cVar) {
        Map<String, Typeface> map = this.f49238D;
        if (map != null) {
            String strA = cVar.a();
            if (map.containsKey(strA)) {
                return map.get(strA);
            }
            String strB = cVar.b();
            if (map.containsKey(strB)) {
                return map.get(strB);
            }
            String str = cVar.a() + "-" + cVar.c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C3.a aVarL = L();
        if (aVarL != null) {
            return aVarL.b(cVar);
        }
        return null;
    }

    public void b1(final float f10) {
        if (this.f49273q == null) {
            this.f49279z.add(new a() { // from class: x3.J
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49228a.w0(f10, c3296k);
                }
            });
            return;
        }
        if (C3290e.h()) {
            C3290e.b("Drawable#setProgress");
        }
        this.f49274u.E(this.f49273q.h(f10));
        if (C3290e.h()) {
            C3290e.c("Drawable#setProgress");
        }
    }

    public void c1(b0 b0Var) {
        this.f49251Q = b0Var;
        w();
    }

    public boolean d0() {
        g gVar = this.f49274u;
        if (gVar == null) {
            return false;
        }
        return gVar.isRunning();
    }

    public void d1(int i10) {
        this.f49274u.setRepeatCount(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        c cVar = this.f49245K;
        if (cVar == null) {
            return;
        }
        boolean zF = F();
        if (zF) {
            try {
                this.f49268h0.acquire();
            } catch (InterruptedException unused) {
                if (C3290e.h()) {
                    C3290e.c("Drawable#draw");
                }
                if (!zF) {
                    return;
                }
                this.f49268h0.release();
                if (cVar.Q() == this.f49274u.l()) {
                    return;
                }
            } catch (Throwable th) {
                if (C3290e.h()) {
                    C3290e.c("Drawable#draw");
                }
                if (zF) {
                    this.f49268h0.release();
                    if (cVar.Q() != this.f49274u.l()) {
                        f49234o0.execute(this.f49271k0);
                    }
                }
                throw th;
            }
        }
        if (C3290e.h()) {
            C3290e.b("Drawable#draw");
        }
        if (zF && j1()) {
            b1(this.f49274u.l());
        }
        if (this.f49277x) {
            try {
                if (this.f49252R) {
                    z0(canvas, cVar);
                } else {
                    z(canvas);
                }
            } catch (Throwable th2) {
                d.b("Lottie crashed in draw!", th2);
            }
        } else if (this.f49252R) {
            z0(canvas, cVar);
        } else {
            z(canvas);
        }
        this.f49265e0 = false;
        if (C3290e.h()) {
            C3290e.c("Drawable#draw");
        }
        if (zF) {
            this.f49268h0.release();
            if (cVar.Q() == this.f49274u.l()) {
                return;
            }
            f49234o0.execute(this.f49271k0);
        }
    }

    boolean e0() {
        if (isVisible()) {
            return this.f49274u.isRunning();
        }
        b bVar = this.f49278y;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    public void e1(int i10) {
        this.f49274u.setRepeatMode(i10);
    }

    public boolean f0() {
        return this.f49249O;
    }

    public void f1(boolean z10) {
        this.f49277x = z10;
    }

    public boolean g0(M m10) {
        return this.f49242H.b(m10);
    }

    public void g1(float f10) {
        this.f49274u.I(f10);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f49246L;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            return -1;
        }
        return c3296k.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C3296k c3296k = this.f49273q;
        if (c3296k == null) {
            return -1;
        }
        return c3296k.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h1(d0 d0Var) {
        this.f49241G = d0Var;
    }

    public void i1(boolean z10) {
        this.f49274u.J(z10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f49265e0) {
            return;
        }
        this.f49265e0 = true;
        if ((!f49232m0 || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return d0();
    }

    public boolean k1() {
        return this.f49238D == null && this.f49241G == null && this.f49273q.c().l() > 0;
    }

    public void q(Animator.AnimatorListener animatorListener) {
        this.f49274u.addListener(animatorListener);
    }

    public <T> void r(final D3.e eVar, final T t10, final L3.c<T> cVar) {
        c cVar2 = this.f49245K;
        if (cVar2 == null) {
            this.f49279z.add(new a() { // from class: x3.A
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49213a.h0(eVar, t10, cVar, c3296k);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == D3.e.f1587c) {
            cVar2.d(t10, cVar);
        } else if (eVar.d() != null) {
            eVar.d().d(t10, cVar);
        } else {
            List<D3.e> listA0 = A0(eVar);
            for (int i10 = 0; i10 < listA0.size(); i10++) {
                listA0.get(i10).d().d(t10, cVar);
            }
            zIsEmpty = true ^ listA0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t10 == T.f49298E) {
                b1(V());
            }
        }
    }

    public boolean s(Context context) {
        if (this.f49276w) {
            return true;
        }
        return this.f49275v && C3290e.f().a(context) == B3.a.STANDARD_MOTION;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f49246L = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            b bVar = this.f49278y;
            if (bVar == b.PLAY) {
                y0();
            } else if (bVar == b.RESUME) {
                B0();
            }
        } else if (this.f49274u.isRunning()) {
            x0();
            this.f49278y = b.RESUME;
        } else if (zIsVisible) {
            this.f49278y = b.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        y0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        B();
    }

    public void u() {
        this.f49279z.clear();
        this.f49274u.cancel();
        if (isVisible()) {
            return;
        }
        this.f49278y = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void v() {
        if (this.f49274u.isRunning()) {
            this.f49274u.cancel();
            if (!isVisible()) {
                this.f49278y = b.NONE;
            }
        }
        this.f49273q = null;
        this.f49245K = null;
        this.f49235A = null;
        this.f49272l0 = -3.4028235E38f;
        this.f49274u.j();
        invalidateSelf();
    }

    public void x0() {
        this.f49279z.clear();
        this.f49274u.u();
        if (isVisible()) {
            return;
        }
        this.f49278y = b.NONE;
    }

    public void y0() {
        if (this.f49245K == null) {
            this.f49279z.add(new a() { // from class: x3.H
                @Override // x3.L.a
                public final void a(C3296k c3296k) {
                    this.f49225a.l0(c3296k);
                }
            });
            return;
        }
        w();
        if (s(K()) || X() == 0) {
            if (isVisible()) {
                this.f49274u.v();
                this.f49278y = b.NONE;
            } else {
                this.f49278y = b.PLAY;
            }
        }
        if (s(K())) {
            return;
        }
        h hVarR = R();
        if (hVarR != null) {
            M0((int) hVarR.f1593b);
        } else {
            M0((int) (Z() < 0.0f ? T() : S()));
        }
        this.f49274u.k();
        if (isVisible()) {
            return;
        }
        this.f49278y = b.NONE;
    }
}
