package p068e0;

import A.I;
import A.J;
import D.s;
import D.t;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.core.view.C1382f0;
import androidx.p018lifecycle.AbstractC1449t;
import androidx.p018lifecycle.w;
import java.util.concurrent.atomic.AtomicReference;
import p354x.AbstractC3244k0;
import p354x.C3236g0;
import p354x.J0;
import p354x.L0;
import p354x.X;
import p354x.r0;

/* JADX INFO: compiled from: PreviewView.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends FrameLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final c f31725H = c.PERFORMANCE;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    o f31726A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p084f0.a f31727B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    I f31728C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private MotionEvent f31729D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final b f31730E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final View.OnLayoutChangeListener f31731F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final r0.c f31732G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    c f31733q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    n f31734u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final s f31735v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final f f31736w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f31737x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final w<e> f31738y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final AtomicReference<p068e0.e> f31739z;

    /* JADX INFO: compiled from: PreviewView.java */
    class a implements r0.c {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(J0 j10) {
            m.this.f31732G.a(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(J j10, J0 j11, J0.h hVar) {
            m mVar;
            n nVar;
            C3236g0.a("PreviewView", "Preview transformation info updated. " + hVar);
            m.this.f31736w.r(hVar, j11.p(), j10.q().k() == 0);
            if (hVar.d() == -1 || ((nVar = (mVar = m.this).f31734u) != null && (nVar instanceof w))) {
                m.this.f31737x = true;
            } else {
                mVar.f31737x = false;
            }
            m.this.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(p068e0.e eVar, J j10) {
            if (i.a(m.this.f31739z, eVar, null)) {
                eVar.l(e.IDLE);
            }
            eVar.f();
            j10.c().a(eVar);
        }

        @Override // x.r0.c
        public void a(final J0 j10) {
            n wVar;
            if (!s.d()) {
                androidx.core.content.b.h(m.this.getContext()).execute(new Runnable() { // from class: e0.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f31717q.e(j10);
                    }
                });
                return;
            }
            C3236g0.a("PreviewView", "Surface requested by Preview.");
            final J jL = j10.l();
            m.this.f31728C = jL.q();
            m.this.f31726A.g(jL.h().e());
            j10.E(androidx.core.content.b.h(m.this.getContext()), new J0.i() { // from class: e0.k
                @Override // x.J0.i
                public final void a(J0.h hVar) {
                    this.f31719a.f(jL, j10, hVar);
                }
            });
            m mVar = m.this;
            if (!m.f(mVar.f31734u, j10, mVar.f31733q)) {
                m mVar2 = m.this;
                if (m.g(j10, mVar2.f31733q)) {
                    m mVar3 = m.this;
                    wVar = new D(mVar3, mVar3.f31736w);
                } else {
                    m mVar4 = m.this;
                    wVar = new w(mVar4, mVar4.f31736w);
                }
                mVar2.f31734u = wVar;
            }
            I iQ = jL.q();
            m mVar5 = m.this;
            final p068e0.e eVar = new p068e0.e(iQ, mVar5.f31738y, mVar5.f31734u);
            m.this.f31739z.set(eVar);
            jL.c().c(androidx.core.content.b.h(m.this.getContext()), eVar);
            m.this.f31734u.g(j10, new n.a() { // from class: e0.l
                @Override // e0.n.a
                public final void a() {
                    this.f31722a.g(eVar, jL);
                }
            });
            m mVar6 = m.this;
            if (mVar6.indexOfChild(mVar6.f31735v) == -1) {
                m mVar7 = m.this;
                mVar7.addView(mVar7.f31735v);
            }
            m.this.getClass();
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    public enum c {
        PERFORMANCE(0),
        COMPATIBLE(1);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f31745q;

        c(int i10) {
            this.f31745q = i10;
        }

        static c d(int i10) {
            for (c cVar : values()) {
                if (cVar.f31745q == i10) {
                    return cVar;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i10);
        }

        int e() {
            return this.f31745q;
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    public enum d {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f31753q;

        d(int i10) {
            this.f31753q = i10;
        }

        static d d(int i10) {
            for (d dVar : values()) {
                if (dVar.f31753q == i10) {
                    return dVar;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i10);
        }

        int e() {
            return this.f31753q;
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    public enum e {
        IDLE,
        STREAMING
    }

    public m(Context context) {
        this(context, null);
    }

    private void b(boolean z10) {
        s.b();
        getViewPort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        e();
        b(true);
    }

    static boolean f(n nVar, J0 j10, c cVar) {
        return (nVar instanceof w) && !g(j10, cVar);
    }

    static boolean g(J0 j10, c cVar) {
        boolean zEquals = j10.l().q().n().equals("androidx.camera.camera2.legacy");
        boolean z10 = (androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewStretchedQuirk.class) == null && androidx.camera.view.internal.compat.quirk.a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (zEquals || z10) {
            return true;
        }
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + cVar);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private X.i getScreenFlashInternal() {
        return this.f31735v.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i10 = 1;
        if (iOrdinal != 1) {
            i10 = 2;
            if (iOrdinal != 2) {
                i10 = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i10;
    }

    private void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this.f31730E, new Handler(Looper.getMainLooper()));
    }

    private void i() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.f31730E);
    }

    private void setScreenFlashUiInfo(X.i iVar) {
        C3236g0.a("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    @SuppressLint({"WrongConstant"})
    public L0 c(int i10) {
        s.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new L0.a(new Rational(getWidth(), getHeight()), i10).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    void e() {
        s.b();
        if (this.f31734u != null) {
            j();
            this.f31734u.h();
        }
        this.f31726A.f(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public Bitmap getBitmap() {
        s.b();
        n nVar = this.f31734u;
        if (nVar == null) {
            return null;
        }
        return nVar.a();
    }

    public AbstractC2133a getController() {
        s.b();
        return null;
    }

    public c getImplementationMode() {
        s.b();
        return this.f31733q;
    }

    public AbstractC3244k0 getMeteringPointFactory() {
        s.b();
        return this.f31726A;
    }

    public p115h0.a getOutputTransform() {
        Matrix matrixJ;
        s.b();
        try {
            matrixJ = this.f31736w.j(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixJ = null;
        }
        Rect rectI = this.f31736w.i();
        if (matrixJ == null || rectI == null) {
            C3236g0.a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrixJ.preConcat(t.b(rectI));
        if (this.f31734u instanceof D) {
            matrixJ.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            C3236g0.l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new p115h0.a(matrixJ, new Size(rectI.width(), rectI.height()));
    }

    public AbstractC1449t<e> getPreviewStreamState() {
        return this.f31738y;
    }

    public d getScaleType() {
        s.b();
        return this.f31736w.g();
    }

    public X.i getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        s.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return this.f31736w.h(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    public r0.c getSurfaceProvider() {
        s.b();
        return this.f31732G;
    }

    public L0 getViewPort() {
        s.b();
        if (getDisplay() == null) {
            return null;
        }
        return c(getDisplay().getRotation());
    }

    void j() {
        Display display;
        I i10;
        if (!this.f31737x || (display = getDisplay()) == null || (i10 = this.f31728C) == null) {
            return;
        }
        this.f31736w.o(i10.p(display.getRotation()), display.getRotation());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
        addOnLayoutChangeListener(this.f31731F);
        n nVar = this.f31734u;
        if (nVar != null) {
            nVar.d();
        }
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f31731F);
        n nVar = this.f31734u;
        if (nVar != null) {
            nVar.e();
        }
        i();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        this.f31729D = null;
        return super.performClick();
    }

    public void setController(AbstractC2133a abstractC2133a) {
        s.b();
        b(false);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(c cVar) {
        s.b();
        this.f31733q = cVar;
        c cVar2 = c.PERFORMANCE;
    }

    public void setScaleType(d dVar) {
        s.b();
        this.f31736w.q(dVar);
        e();
        b(false);
    }

    public void setScreenFlashOverlayColor(int i10) {
        this.f31735v.setBackgroundColor(i10);
    }

    public void setScreenFlashWindow(Window window) {
        s.b();
        this.f31735v.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public m(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public m(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public m(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        c cVar = f31725H;
        this.f31733q = cVar;
        f fVar = new f();
        this.f31736w = fVar;
        this.f31737x = true;
        this.f31738y = new w<>(e.IDLE);
        this.f31739z = new AtomicReference<>();
        this.f31726A = new o(fVar);
        this.f31730E = new b();
        this.f31731F = new View.OnLayoutChangeListener() { // from class: e0.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                this.f31715q.d(view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f31732G = new a();
        s.b();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, p.f31765a, i10, i11);
        C1382f0.l0(this, context, p.f31765a, attributeSet, typedArrayObtainStyledAttributes, i10, i11);
        try {
            setScaleType(d.d(typedArrayObtainStyledAttributes.getInteger(p.f31767c, fVar.g().e())));
            setImplementationMode(c.d(typedArrayObtainStyledAttributes.getInteger(p.f31766b, cVar.e())));
            typedArrayObtainStyledAttributes.recycle();
            this.f31727B = new p084f0.a(context, new f0.a.b() { // from class: e0.h
            });
            if (getBackground() == null) {
                setBackgroundColor(androidx.core.content.b.c(getContext(), R.color.black));
            }
            s sVar = new s(context);
            this.f31735v = sVar;
            sVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: compiled from: PreviewView.java */
    class b implements DisplayManager.DisplayListener {
        b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            Display display = m.this.getDisplay();
            if (display == null || display.getDisplayId() != i10) {
                return;
            }
            m.this.e();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
