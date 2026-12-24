package p314u4;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: SVGAndroidRenderer.java */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static HashSet<String> f47267i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f47268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f47269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p314u4.g f47270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0546h f47271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Stack<C0546h> f47272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Stack<u4.g.J> f47273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Stack<Matrix> f47274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u4.b.q f47275h = null;

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f47277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f47278c;

        static {
            int[] iArr = new int[u4.g.E.d.values().length];
            f47278c = iArr;
            try {
                iArr[u4.g.E.d.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47278c[u4.g.E.d.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47278c[u4.g.E.d.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[u4.g.E.c.values().length];
            f47277b = iArr2;
            try {
                iArr2[u4.g.E.c.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47277b[u4.g.E.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47277b[u4.g.E.c.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[u4.e.a.values().length];
            f47276a = iArr3;
            try {
                iArr3[u4.e.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f47276a[u4.e.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f47276a[u4.e.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f47276a[u4.e.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f47276a[u4.e.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f47276a[u4.e.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f47276a[u4.e.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f47276a[u4.e.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class b implements p314u4.g.InterfaceC3220x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f47280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f47281c;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f47286h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<c> f47279a = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f47282d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f47283e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f47284f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f47285g = -1;

        b(p314u4.g.C3219w c3219w) {
            if (c3219w == null) {
                return;
            }
            c3219w.h(this);
            if (this.f47286h) {
                this.f47282d.b(this.f47279a.get(this.f47285g));
                this.f47279a.set(this.f47285g, this.f47282d);
                this.f47286h = false;
            }
            c cVar = this.f47282d;
            if (cVar != null) {
                this.f47279a.add(cVar);
            }
        }

        @Override // p314u4.g.InterfaceC3220x
        public void a(float f10, float f11, float f12, float f13) {
            this.f47282d.a(f10, f11);
            this.f47279a.add(this.f47282d);
            this.f47282d = h.this.new c(f12, f13, f12 - f10, f13 - f11);
            this.f47286h = false;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void b(float f10, float f11) {
            if (this.f47286h) {
                this.f47282d.b(this.f47279a.get(this.f47285g));
                this.f47279a.set(this.f47285g, this.f47282d);
                this.f47286h = false;
            }
            c cVar = this.f47282d;
            if (cVar != null) {
                this.f47279a.add(cVar);
            }
            this.f47280b = f10;
            this.f47281c = f11;
            this.f47282d = h.this.new c(f10, f11, 0.0f, 0.0f);
            this.f47285g = this.f47279a.size();
        }

        @Override // p314u4.g.InterfaceC3220x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.f47284f || this.f47283e) {
                this.f47282d.a(f10, f11);
                this.f47279a.add(this.f47282d);
                this.f47283e = false;
            }
            this.f47282d = h.this.new c(f14, f15, f14 - f12, f15 - f13);
            this.f47286h = false;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void close() {
            this.f47279a.add(this.f47282d);
            e(this.f47280b, this.f47281c);
            this.f47286h = true;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            this.f47283e = true;
            this.f47284f = false;
            c cVar = this.f47282d;
            h.h(cVar.f47288a, cVar.f47289b, f10, f11, f12, z10, z11, f13, f14, this);
            this.f47284f = true;
            this.f47286h = false;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void e(float f10, float f11) {
            this.f47282d.a(f10, f11);
            this.f47279a.add(this.f47282d);
            h hVar = h.this;
            c cVar = this.f47282d;
            this.f47282d = hVar.new c(f10, f11, f10 - cVar.f47288a, f11 - cVar.f47289b);
            this.f47286h = false;
        }

        List<c> f() {
            return this.f47279a;
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f47288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f47289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f47290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f47291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f47292e = false;

        c(float f10, float f11, float f12, float f13) {
            this.f47290c = 0.0f;
            this.f47291d = 0.0f;
            this.f47288a = f10;
            this.f47289b = f11;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                this.f47290c = (float) (((double) f12) / dSqrt);
                this.f47291d = (float) (((double) f13) / dSqrt);
            }
        }

        void a(float f10, float f11) {
            float f12 = f10 - this.f47288a;
            float f13 = f11 - this.f47289b;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                f12 = (float) (((double) f12) / dSqrt);
                f13 = (float) (((double) f13) / dSqrt);
            }
            float f14 = this.f47290c;
            if (f12 != (-f14) || f13 != (-this.f47291d)) {
                this.f47290c = f14 + f12;
                this.f47291d += f13;
            } else {
                this.f47292e = true;
                this.f47290c = -f13;
                this.f47291d = f12;
            }
        }

        void b(c cVar) {
            float f10 = cVar.f47290c;
            float f11 = this.f47290c;
            if (f10 == (-f11)) {
                float f12 = cVar.f47291d;
                if (f12 == (-this.f47291d)) {
                    this.f47292e = true;
                    this.f47290c = -f12;
                    this.f47291d = cVar.f47290c;
                    return;
                }
            }
            this.f47290c = f11 + f10;
            this.f47291d += cVar.f47291d;
        }

        public String toString() {
            return "(" + this.f47288a + "," + this.f47289b + " " + this.f47290c + "," + this.f47291d + ")";
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class d implements p314u4.g.InterfaceC3220x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Path f47294a = new Path();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f47295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f47296c;

        d(p314u4.g.C3219w c3219w) {
            if (c3219w == null) {
                return;
            }
            c3219w.h(this);
        }

        @Override // p314u4.g.InterfaceC3220x
        public void a(float f10, float f11, float f12, float f13) {
            this.f47294a.quadTo(f10, f11, f12, f13);
            this.f47295b = f12;
            this.f47296c = f13;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void b(float f10, float f11) {
            this.f47294a.moveTo(f10, f11);
            this.f47295b = f10;
            this.f47296c = f11;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f47294a.cubicTo(f10, f11, f12, f13, f14, f15);
            this.f47295b = f14;
            this.f47296c = f15;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void close() {
            this.f47294a.close();
        }

        @Override // p314u4.g.InterfaceC3220x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            h.h(this.f47295b, this.f47296c, f10, f11, f12, z10, z11, f13, f14, this);
            this.f47295b = f13;
            this.f47296c = f14;
        }

        @Override // p314u4.g.InterfaceC3220x
        public void e(float f10, float f11) {
            this.f47294a.lineTo(f10, f11);
            this.f47295b = f10;
            this.f47296c = f11;
        }

        Path f() {
            return this.f47294a;
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class e extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Path f47298e;

        e(Path path, float f10, float f11) {
            super(f10, f11);
            this.f47298e = path;
        }

        @Override // u4.h.f, u4.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                if (h.this.f47271d.f47308b) {
                    h.this.f47268a.drawTextOnPath(str, this.f47298e, this.f47300b, this.f47301c, h.this.f47271d.f47310d);
                }
                if (h.this.f47271d.f47309c) {
                    h.this.f47268a.drawTextOnPath(str, this.f47298e, this.f47300b, this.f47301c, h.this.f47271d.f47311e);
                }
            }
            this.f47300b += h.this.f47271d.f47310d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class f extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f47300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f47301c;

        f(float f10, float f11) {
            super(h.this, null);
            this.f47300b = f10;
            this.f47301c = f11;
        }

        @Override // u4.h.j
        public void b(String str) {
            h.y("TextSequence render", new Object[0]);
            if (h.this.Y0()) {
                if (h.this.f47271d.f47308b) {
                    h.this.f47268a.drawText(str, this.f47300b, this.f47301c, h.this.f47271d.f47310d);
                }
                if (h.this.f47271d.f47309c) {
                    h.this.f47268a.drawText(str, this.f47300b, this.f47301c, h.this.f47271d.f47311e);
                }
            }
            this.f47300b += h.this.f47271d.f47310d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class g extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f47303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f47304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f47305d;

        g(float f10, float f11, Path path) {
            super(h.this, null);
            this.f47303b = f10;
            this.f47304c = f11;
            this.f47305d = path;
        }

        @Override // u4.h.j
        public boolean a(u4.g.Y y10) {
            if (!(y10 instanceof u4.g.Z)) {
                return true;
            }
            h.Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // u4.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                Path path = new Path();
                h.this.f47271d.f47310d.getTextPath(str, 0, str.length(), this.f47303b, this.f47304c, path);
                this.f47305d.addPath(path);
            }
            this.f47303b += h.this.f47271d.f47310d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class i extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f47316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f47317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RectF f47318d;

        i(float f10, float f11) {
            super(h.this, null);
            this.f47318d = new RectF();
            this.f47316b = f10;
            this.f47317c = f11;
        }

        @Override // u4.h.j
        public boolean a(u4.g.Y y10) {
            if (!(y10 instanceof u4.g.Z)) {
                return true;
            }
            u4.g.Z z10 = (u4.g.Z) y10;
            u4.g.N nP = y10.f47157a.p(z10.f47170o);
            if (nP == null) {
                h.F("TextPath path reference '%s' not found", z10.f47170o);
                return false;
            }
            p314u4.g.C3218v c3218v = (p314u4.g.C3218v) nP;
            Path pathF = h.this.new d(c3218v.f47252o).f();
            Matrix matrix = c3218v.f47224n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            RectF rectF = new RectF();
            pathF.computeBounds(rectF, true);
            this.f47318d.union(rectF);
            return false;
        }

        @Override // u4.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                Rect rect = new Rect();
                h.this.f47271d.f47310d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f47316b, this.f47317c);
                this.f47318d.union(rectF);
            }
            this.f47316b += h.this.f47271d.f47310d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private abstract class j {
        private j() {
        }

        public boolean a(u4.g.Y y10) {
            return true;
        }

        public abstract void b(String str);

        /* synthetic */ j(h hVar, a aVar) {
            this();
        }
    }

    h(Canvas canvas, float f10) {
        this.f47268a = canvas;
        this.f47269b = f10;
    }

    private boolean A() {
        Boolean bool = this.f47271d.f47307a.f47076T;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void A0(u4.g.N n10) {
        if (n10 instanceof p314u4.g.InterfaceC3216t) {
            return;
        }
        S0();
        u(n10);
        if (n10 instanceof u4.g.F) {
            x0((u4.g.F) n10);
        } else if (n10 instanceof u4.g.e0) {
            E0((u4.g.e0) n10);
        } else if (n10 instanceof u4.g.S) {
            B0((u4.g.S) n10);
        } else if (n10 instanceof p314u4.g.C3209m) {
            q0((p314u4.g.C3209m) n10);
        } else if (n10 instanceof p314u4.g.C3211o) {
            r0((p314u4.g.C3211o) n10);
        } else if (n10 instanceof p314u4.g.C3218v) {
            t0((p314u4.g.C3218v) n10);
        } else if (n10 instanceof u4.g.B) {
            w0((u4.g.B) n10);
        } else if (n10 instanceof p314u4.g.C3201d) {
            o0((p314u4.g.C3201d) n10);
        } else if (n10 instanceof p314u4.g.C3205i) {
            p0((p314u4.g.C3205i) n10);
        } else if (n10 instanceof p314u4.g.C3213q) {
            s0((p314u4.g.C3213q) n10);
        } else if (n10 instanceof u4.g.A) {
            v0((u4.g.A) n10);
        } else if (n10 instanceof p314u4.g.C3222z) {
            u0((p314u4.g.C3222z) n10);
        } else if (n10 instanceof u4.g.W) {
            D0((u4.g.W) n10);
        }
        R0();
    }

    private void B(u4.g.K k10, Path path) {
        u4.g.O o10 = this.f47271d.f47307a.f47090u;
        if (o10 instanceof p314u4.g.C3217u) {
            u4.g.N nP = this.f47270c.p(((p314u4.g.C3217u) o10).f47250q);
            if (nP instanceof p314u4.g.C3221y) {
                L(k10, path, (p314u4.g.C3221y) nP);
                return;
            }
        }
        this.f47268a.drawPath(path, this.f47271d.f47310d);
    }

    private void B0(u4.g.S s10) {
        y("Switch render", new Object[0]);
        W0(this.f47271d, s10);
        if (A()) {
            Matrix matrix = s10.f47225o;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            p(s10);
            boolean zM0 = m0();
            K0(s10);
            if (zM0) {
                j0(s10);
            }
            U0(s10);
        }
    }

    private void C(Path path) {
        C0546h c0546h = this.f47271d;
        if (c0546h.f47307a.f47087e0 != u4.g.E.i.NonScalingStroke) {
            this.f47268a.drawPath(path, c0546h.f47311e);
            return;
        }
        Matrix matrix = this.f47268a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f47268a.setMatrix(new Matrix());
        Shader shader = this.f47271d.f47311e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f47268a.drawPath(path2, this.f47271d.f47311e);
        this.f47268a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    private void C0(u4.g.T t10, p314u4.g.C3199b c3199b) {
        y("Symbol render", new Object[0]);
        if (c3199b.f47180c == 0.0f || c3199b.f47181d == 0.0f) {
            return;
        }
        p314u4.e eVar = t10.f47159o;
        if (eVar == null) {
            eVar = p314u4.e.f47014e;
        }
        W0(this.f47271d, t10);
        C0546h c0546h = this.f47271d;
        c0546h.f47312f = c3199b;
        if (!c0546h.f47307a.f47071O.booleanValue()) {
            p314u4.g.C3199b c3199b2 = this.f47271d.f47312f;
            O0(c3199b2.f47178a, c3199b2.f47179b, c3199b2.f47180c, c3199b2.f47181d);
        }
        p314u4.g.C3199b c3199b3 = t10.f47165p;
        if (c3199b3 != null) {
            this.f47268a.concat(o(this.f47271d.f47312f, c3199b3, eVar));
            this.f47271d.f47313g = t10.f47165p;
        } else {
            Canvas canvas = this.f47268a;
            p314u4.g.C3199b c3199b4 = this.f47271d.f47312f;
            canvas.translate(c3199b4.f47178a, c3199b4.f47179b);
        }
        boolean zM0 = m0();
        F0(t10, true);
        if (zM0) {
            j0(t10);
        }
        U0(t10);
    }

    private float D(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    private void D0(u4.g.W w10) {
        y("Text render", new Object[0]);
        W0(this.f47271d, w10);
        if (A()) {
            Matrix matrix = w10.f47169s;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            List<p314u4.g.C3212p> list = w10.f47174o;
            float fH = 0.0f;
            float fG = (list == null || list.size() == 0) ? 0.0f : w10.f47174o.get(0).g(this);
            List<p314u4.g.C3212p> list2 = w10.f47175p;
            float fH2 = (list2 == null || list2.size() == 0) ? 0.0f : w10.f47175p.get(0).h(this);
            List<p314u4.g.C3212p> list3 = w10.f47176q;
            float fG2 = (list3 == null || list3.size() == 0) ? 0.0f : w10.f47176q.get(0).g(this);
            List<p314u4.g.C3212p> list4 = w10.f47177r;
            if (list4 != null && list4.size() != 0) {
                fH = w10.f47177r.get(0).h(this);
            }
            u4.g.E.f fVarO = O();
            if (fVarO != u4.g.E.f.Start) {
                float fN = n(w10);
                if (fVarO == u4.g.E.f.Middle) {
                    fN /= 2.0f;
                }
                fG -= fN;
            }
            if (w10.f47147h == null) {
                i iVar = new i(fG, fH2);
                E(w10, iVar);
                RectF rectF = iVar.f47318d;
                w10.f47147h = new p314u4.g.C3199b(rectF.left, rectF.top, rectF.width(), iVar.f47318d.height());
            }
            U0(w10);
            r(w10);
            p(w10);
            boolean zM0 = m0();
            E(w10, new f(fG + fG2, fH2 + fH));
            if (zM0) {
                j0(w10);
            }
        }
    }

    private void E(u4.g.Y y10, j jVar) {
        if (A()) {
            Iterator<u4.g.N> it = y10.f47136i.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                u4.g.N next = it.next();
                if (next instanceof u4.g.c0) {
                    jVar.b(T0(((u4.g.c0) next).f47186c, z10, !it.hasNext()));
                } else {
                    l0(next, jVar);
                }
                z10 = false;
            }
        }
    }

    private void E0(u4.g.e0 e0Var) {
        y("Use render", new Object[0]);
        p314u4.g.C3212p c3212p = e0Var.f47205s;
        if (c3212p == null || !c3212p.j()) {
            p314u4.g.C3212p c3212p2 = e0Var.f47206t;
            if (c3212p2 == null || !c3212p2.j()) {
                W0(this.f47271d, e0Var);
                if (A()) {
                    u4.g.N nP = e0Var.f47157a.p(e0Var.f47202p);
                    if (nP == null) {
                        F("Use reference '%s' not found", e0Var.f47202p);
                        return;
                    }
                    Matrix matrix = e0Var.f47225o;
                    if (matrix != null) {
                        this.f47268a.concat(matrix);
                    }
                    p314u4.g.C3212p c3212p3 = e0Var.f47203q;
                    float fG = c3212p3 != null ? c3212p3.g(this) : 0.0f;
                    p314u4.g.C3212p c3212p4 = e0Var.f47204r;
                    this.f47268a.translate(fG, c3212p4 != null ? c3212p4.h(this) : 0.0f);
                    p(e0Var);
                    boolean zM0 = m0();
                    i0(e0Var);
                    if (nP instanceof u4.g.F) {
                        p314u4.g.C3199b c3199bF0 = f0(null, null, e0Var.f47205s, e0Var.f47206t);
                        S0();
                        y0((u4.g.F) nP, c3199bF0);
                        R0();
                    } else if (nP instanceof u4.g.T) {
                        p314u4.g.C3212p c3212p5 = e0Var.f47205s;
                        if (c3212p5 == null) {
                            c3212p5 = new p314u4.g.C3212p(100.0f, u4.g.d0.percent);
                        }
                        p314u4.g.C3212p c3212p6 = e0Var.f47206t;
                        if (c3212p6 == null) {
                            c3212p6 = new p314u4.g.C3212p(100.0f, u4.g.d0.percent);
                        }
                        p314u4.g.C3199b c3199bF1 = f0(null, null, c3212p5, c3212p6);
                        S0();
                        C0((u4.g.T) nP, c3199bF1);
                        R0();
                    } else {
                        A0(nP);
                    }
                    h0();
                    if (zM0) {
                        j0(e0Var);
                    }
                    U0(e0Var);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    private void F0(u4.g.J j10, boolean z10) {
        if (z10) {
            i0(j10);
        }
        Iterator<u4.g.N> it = j10.a().iterator();
        while (it.hasNext()) {
            A0(it.next());
        }
        if (z10) {
            h0();
        }
    }

    private void G(u4.g.Y y10, StringBuilder sb2) {
        Iterator<u4.g.N> it = y10.f47136i.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            u4.g.N next = it.next();
            if (next instanceof u4.g.Y) {
                G((u4.g.Y) next, sb2);
            } else if (next instanceof u4.g.c0) {
                sb2.append(T0(((u4.g.c0) next).f47186c, z10, !it.hasNext()));
            }
            z10 = false;
        }
    }

    private void H(p314u4.g.AbstractC3206j abstractC3206j, String str) {
        u4.g.N nP = abstractC3206j.f47157a.p(str);
        if (nP == null) {
            Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(nP instanceof p314u4.g.AbstractC3206j)) {
            F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (nP == abstractC3206j) {
            F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        p314u4.g.AbstractC3206j abstractC3206j2 = (p314u4.g.AbstractC3206j) nP;
        if (abstractC3206j.f47216i == null) {
            abstractC3206j.f47216i = abstractC3206j2.f47216i;
        }
        if (abstractC3206j.f47217j == null) {
            abstractC3206j.f47217j = abstractC3206j2.f47217j;
        }
        if (abstractC3206j.f47218k == null) {
            abstractC3206j.f47218k = abstractC3206j2.f47218k;
        }
        if (abstractC3206j.f47215h.isEmpty()) {
            abstractC3206j.f47215h = abstractC3206j2.f47215h;
        }
        try {
            if (abstractC3206j instanceof u4.g.M) {
                I((u4.g.M) abstractC3206j, (u4.g.M) nP);
            } else {
                J((u4.g.Q) abstractC3206j, (u4.g.Q) nP);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = abstractC3206j2.f47219l;
        if (str2 != null) {
            H(abstractC3206j, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r7 != 8) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H0(p314u4.g.C3214r r12, u4.h.c r13) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p314u4.h.H0(u4.g$r, u4.h$c):void");
    }

    private void I(u4.g.M m10, u4.g.M m11) {
        if (m10.f47153m == null) {
            m10.f47153m = m11.f47153m;
        }
        if (m10.f47154n == null) {
            m10.f47154n = m11.f47154n;
        }
        if (m10.f47155o == null) {
            m10.f47155o = m11.f47155o;
        }
        if (m10.f47156p == null) {
            m10.f47156p = m11.f47156p;
        }
    }

    private void I0(p314u4.g.AbstractC3208l abstractC3208l) {
        p314u4.g.C3214r c3214r;
        p314u4.g.C3214r c3214r2;
        p314u4.g.C3214r c3214r3;
        List<c> listK;
        int size;
        u4.g.E e10 = this.f47271d.f47307a;
        String str = e10.f47073Q;
        if (str == null && e10.f47074R == null && e10.f47075S == null) {
            return;
        }
        if (str == null) {
            c3214r = null;
        } else {
            u4.g.N nP = abstractC3208l.f47157a.p(str);
            if (nP != null) {
                c3214r = (p314u4.g.C3214r) nP;
            } else {
                F("Marker reference '%s' not found", this.f47271d.f47307a.f47073Q);
                c3214r = null;
            }
        }
        String str2 = this.f47271d.f47307a.f47074R;
        if (str2 == null) {
            c3214r2 = null;
        } else {
            u4.g.N nP2 = abstractC3208l.f47157a.p(str2);
            if (nP2 != null) {
                c3214r2 = (p314u4.g.C3214r) nP2;
            } else {
                F("Marker reference '%s' not found", this.f47271d.f47307a.f47074R);
                c3214r2 = null;
            }
        }
        String str3 = this.f47271d.f47307a.f47075S;
        if (str3 == null) {
            c3214r3 = null;
        } else {
            u4.g.N nP3 = abstractC3208l.f47157a.p(str3);
            if (nP3 != null) {
                c3214r3 = (p314u4.g.C3214r) nP3;
            } else {
                F("Marker reference '%s' not found", this.f47271d.f47307a.f47075S);
                c3214r3 = null;
            }
        }
        if (abstractC3208l instanceof p314u4.g.C3218v) {
            listK = new b(((p314u4.g.C3218v) abstractC3208l).f47252o).f();
        } else {
            listK = abstractC3208l instanceof p314u4.g.C3213q ? k((p314u4.g.C3213q) abstractC3208l) : l((p314u4.g.C3222z) abstractC3208l);
        }
        if (listK == null || (size = listK.size()) == 0) {
            return;
        }
        u4.g.E e11 = this.f47271d.f47307a;
        e11.f47075S = null;
        e11.f47074R = null;
        e11.f47073Q = null;
        if (c3214r != null) {
            H0(c3214r, listK.get(0));
        }
        if (c3214r2 != null && listK.size() > 2) {
            c cVarN0 = listK.get(0);
            c cVar = listK.get(1);
            int i10 = 1;
            while (i10 < size - 1) {
                i10++;
                c cVar2 = listK.get(i10);
                cVarN0 = cVar.f47292e ? n0(cVarN0, cVar, cVar2) : cVar;
                H0(c3214r2, cVarN0);
                cVar = cVar2;
            }
        }
        if (c3214r3 != null) {
            H0(c3214r3, listK.get(size - 1));
        }
    }

    private void J(u4.g.Q q10, u4.g.Q q11) {
        if (q10.f47160m == null) {
            q10.f47160m = q11.f47160m;
        }
        if (q10.f47161n == null) {
            q10.f47161n = q11.f47161n;
        }
        if (q10.f47162o == null) {
            q10.f47162o = q11.f47162o;
        }
        if (q10.f47163p == null) {
            q10.f47163p = q11.f47163p;
        }
        if (q10.f47164q == null) {
            q10.f47164q = q11.f47164q;
        }
    }

    private void J0(p314u4.g.C3215s c3215s, u4.g.K k10, p314u4.g.C3199b c3199b) {
        float fG;
        float fH;
        y("Mask render", new Object[0]);
        Boolean bool = c3215s.f47244o;
        if (bool == null || !bool.booleanValue()) {
            p314u4.g.C3212p c3212p = c3215s.f47248s;
            float f10 = c3212p != null ? c3212p.f(this, 1.0f) : 1.2f;
            p314u4.g.C3212p c3212p2 = c3215s.f47249t;
            float f11 = c3212p2 != null ? c3212p2.f(this, 1.0f) : 1.2f;
            fG = f10 * c3199b.f47180c;
            fH = f11 * c3199b.f47181d;
        } else {
            p314u4.g.C3212p c3212p3 = c3215s.f47248s;
            fG = c3212p3 != null ? c3212p3.g(this) : c3199b.f47180c;
            p314u4.g.C3212p c3212p4 = c3215s.f47249t;
            fH = c3212p4 != null ? c3212p4.h(this) : c3199b.f47181d;
        }
        if (fG == 0.0f || fH == 0.0f) {
            return;
        }
        S0();
        C0546h c0546hM = M(c3215s);
        this.f47271d = c0546hM;
        c0546hM.f47307a.f47062F = Float.valueOf(1.0f);
        boolean zM0 = m0();
        this.f47268a.save();
        Boolean bool2 = c3215s.f47245p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f47268a.translate(c3199b.f47178a, c3199b.f47179b);
            this.f47268a.scale(c3199b.f47180c, c3199b.f47181d);
        }
        F0(c3215s, false);
        this.f47268a.restore();
        if (zM0) {
            k0(k10, c3199b);
        }
        R0();
    }

    private void K(p314u4.g.C3221y c3221y, String str) {
        u4.g.N nP = c3221y.f47157a.p(str);
        if (nP == null) {
            Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(nP instanceof p314u4.g.C3221y)) {
            F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (nP == c3221y) {
            F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        p314u4.g.C3221y c3221y2 = (p314u4.g.C3221y) nP;
        if (c3221y.f47258q == null) {
            c3221y.f47258q = c3221y2.f47258q;
        }
        if (c3221y.f47259r == null) {
            c3221y.f47259r = c3221y2.f47259r;
        }
        if (c3221y.f47260s == null) {
            c3221y.f47260s = c3221y2.f47260s;
        }
        if (c3221y.f47261t == null) {
            c3221y.f47261t = c3221y2.f47261t;
        }
        if (c3221y.f47262u == null) {
            c3221y.f47262u = c3221y2.f47262u;
        }
        if (c3221y.f47263v == null) {
            c3221y.f47263v = c3221y2.f47263v;
        }
        if (c3221y.f47264w == null) {
            c3221y.f47264w = c3221y2.f47264w;
        }
        if (c3221y.f47136i.isEmpty()) {
            c3221y.f47136i = c3221y2.f47136i;
        }
        if (c3221y.f47165p == null) {
            c3221y.f47165p = c3221y2.f47165p;
        }
        if (c3221y.f47159o == null) {
            c3221y.f47159o = c3221y2.f47159o;
        }
        String str2 = c3221y2.f47265x;
        if (str2 != null) {
            K(c3221y, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(u4.g.S s10) {
        Set<String> setC;
        String language = Locale.getDefault().getLanguage();
        p314u4.g.k();
        for (u4.g.N n10 : s10.a()) {
            if (n10 instanceof u4.g.G) {
                u4.g.G g10 = (u4.g.G) n10;
                if (g10.e() == null && ((setC = g10.c()) == null || (!setC.isEmpty() && setC.contains(language)))) {
                    Set<String> setI = g10.i();
                    if (setI != null) {
                        if (f47267i == null) {
                            V();
                        }
                        if (setI.isEmpty() || !f47267i.containsAll(setI)) {
                        }
                    }
                    Set<String> setM = g10.m();
                    if (setM != null) {
                        setM.isEmpty();
                    } else {
                        Set<String> setN = g10.n();
                        if (setN == null) {
                            A0(n10);
                            return;
                        }
                        setN.isEmpty();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f6 A[LOOP:3: B:100:0x01f0->B:102:0x01f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    private void L(u4.g.K k10, Path path, p314u4.g.C3221y c3221y) {
        float fG;
        float fH;
        float fH2;
        float fG2;
        boolean z10;
        boolean z11;
        p314u4.e eVar;
        Iterator<u4.g.N> it;
        Boolean bool = c3221y.f47258q;
        boolean z12 = bool != null && bool.booleanValue();
        String str = c3221y.f47265x;
        if (str != null) {
            K(c3221y, str);
        }
        if (z12) {
            p314u4.g.C3212p c3212p = c3221y.f47261t;
            fG = c3212p != null ? c3212p.g(this) : 0.0f;
            p314u4.g.C3212p c3212p2 = c3221y.f47262u;
            fH2 = c3212p2 != null ? c3212p2.h(this) : 0.0f;
            p314u4.g.C3212p c3212p3 = c3221y.f47263v;
            fG2 = c3212p3 != null ? c3212p3.g(this) : 0.0f;
            p314u4.g.C3212p c3212p4 = c3221y.f47264w;
            fH = c3212p4 != null ? c3212p4.h(this) : 0.0f;
        } else {
            p314u4.g.C3212p c3212p5 = c3221y.f47261t;
            float f10 = c3212p5 != null ? c3212p5.f(this, 1.0f) : 0.0f;
            p314u4.g.C3212p c3212p6 = c3221y.f47262u;
            float f11 = c3212p6 != null ? c3212p6.f(this, 1.0f) : 0.0f;
            p314u4.g.C3212p c3212p7 = c3221y.f47263v;
            float f12 = c3212p7 != null ? c3212p7.f(this, 1.0f) : 0.0f;
            p314u4.g.C3212p c3212p8 = c3221y.f47264w;
            float f13 = c3212p8 != null ? c3212p8.f(this, 1.0f) : 0.0f;
            p314u4.g.C3199b c3199b = k10.f47147h;
            float f14 = c3199b.f47178a;
            float f15 = c3199b.f47180c;
            fG = (f10 * f15) + f14;
            float f16 = c3199b.f47179b;
            float f17 = c3199b.f47181d;
            float f18 = f12 * f15;
            fH = f13 * f17;
            fH2 = (f11 * f17) + f16;
            fG2 = f18;
        }
        if (fG2 == 0.0f || fH == 0.0f) {
            return;
        }
        p314u4.e eVar2 = c3221y.f47159o;
        if (eVar2 == null) {
            eVar2 = p314u4.e.f47014e;
        }
        S0();
        this.f47268a.clipPath(path);
        C0546h c0546h = new C0546h();
        V0(c0546h, u4.g.E.a());
        c0546h.f47307a.f47071O = Boolean.FALSE;
        this.f47271d = N(c3221y, c0546h);
        p314u4.g.C3199b c3199b2 = k10.f47147h;
        Matrix matrix = c3221y.f47260s;
        if (matrix != null) {
            this.f47268a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (c3221y.f47260s.invert(matrix2)) {
                p314u4.g.C3199b c3199b3 = k10.f47147h;
                float f19 = c3199b3.f47178a;
                float f20 = c3199b3.f47179b;
                float fB = c3199b3.b();
                p314u4.g.C3199b c3199b4 = k10.f47147h;
                float f21 = c3199b4.f47179b;
                float fB2 = c3199b4.b();
                float fC = k10.f47147h.c();
                p314u4.g.C3199b c3199b5 = k10.f47147h;
                float[] fArr = {f19, f20, fB, f21, fB2, fC, c3199b5.f47178a, c3199b5.c()};
                matrix2.mapPoints(fArr);
                z11 = false;
                float f22 = fArr[0];
                float f23 = fArr[1];
                RectF rectF = new RectF(f22, f23, f22, f23);
                for (int i10 = 2; i10 <= 6; i10 += 2) {
                    float f24 = fArr[i10];
                    if (f24 < rectF.left) {
                        rectF.left = f24;
                    }
                    if (f24 > rectF.right) {
                        rectF.right = f24;
                    }
                    float f25 = fArr[i10 + 1];
                    if (f25 < rectF.top) {
                        rectF.top = f25;
                    }
                    if (f25 > rectF.bottom) {
                        rectF.bottom = f25;
                    }
                }
                z10 = true;
                float f26 = rectF.left;
                float f27 = rectF.top;
                c3199b2 = new p314u4.g.C3199b(f26, f27, rectF.right - f26, rectF.bottom - f27);
            } else {
                z10 = true;
                z11 = false;
            }
        } else {
            z10 = true;
            z11 = false;
        }
        float fFloor = fG + (((float) Math.floor((c3199b2.f47178a - fG) / fG2)) * fG2);
        float fFloor2 = fH2 + (((float) Math.floor((c3199b2.f47179b - fH2) / fH)) * fH);
        float fB3 = c3199b2.b();
        float fC2 = c3199b2.c();
        p314u4.g.C3199b c3199b6 = new p314u4.g.C3199b(0.0f, 0.0f, fG2, fH);
        boolean zM0 = m0();
        while (fFloor2 < fC2) {
            float f28 = fFloor;
            while (f28 < fB3) {
                c3199b6.f47178a = f28;
                c3199b6.f47179b = fFloor2;
                S0();
                if (!this.f47271d.f47307a.f47071O.booleanValue()) {
                    O0(c3199b6.f47178a, c3199b6.f47179b, c3199b6.f47180c, c3199b6.f47181d);
                }
                p314u4.g.C3199b c3199b7 = c3221y.f47165p;
                if (c3199b7 != null) {
                    eVar = eVar2;
                    this.f47268a.concat(o(c3199b6, c3199b7, eVar));
                } else {
                    eVar = eVar2;
                    Boolean bool2 = c3221y.f47259r;
                    boolean z13 = (bool2 == null || bool2.booleanValue()) ? z10 : z11;
                    this.f47268a.translate(f28, fFloor2);
                    if (!z13) {
                        Canvas canvas = this.f47268a;
                        p314u4.g.C3199b c3199b8 = k10.f47147h;
                        canvas.scale(c3199b8.f47180c, c3199b8.f47181d);
                    }
                    it = c3221y.f47136i.iterator();
                    while (it.hasNext()) {
                        A0(it.next());
                    }
                    R0();
                    f28 += fG2;
                    eVar2 = eVar;
                    z10 = true;
                }
                it = c3221y.f47136i.iterator();
                while (it.hasNext()) {
                    A0(it.next());
                }
                R0();
                f28 += fG2;
                eVar2 = eVar;
                z10 = true;
            }
            fFloor2 += fH;
            z10 = true;
        }
        if (zM0) {
            j0(c3221y);
        }
        R0();
    }

    private void L0(u4.g.Z z10) {
        y("TextPath render", new Object[0]);
        W0(this.f47271d, z10);
        if (A() && Y0()) {
            u4.g.N nP = z10.f47157a.p(z10.f47170o);
            if (nP == null) {
                F("TextPath reference '%s' not found", z10.f47170o);
                return;
            }
            p314u4.g.C3218v c3218v = (p314u4.g.C3218v) nP;
            Path pathF = new d(c3218v.f47252o).f();
            Matrix matrix = c3218v.f47224n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathF, false);
            p314u4.g.C3212p c3212p = z10.f47171p;
            float f10 = c3212p != null ? c3212p.f(this, pathMeasure.getLength()) : 0.0f;
            u4.g.E.f fVarO = O();
            if (fVarO != u4.g.E.f.Start) {
                float fN = n(z10);
                if (fVarO == u4.g.E.f.Middle) {
                    fN /= 2.0f;
                }
                f10 -= fN;
            }
            r((u4.g.K) z10.g());
            boolean zM0 = m0();
            E(z10, new e(pathF, f10, 0.0f));
            if (zM0) {
                j0(z10);
            }
        }
    }

    private C0546h M(u4.g.N n10) {
        C0546h c0546h = new C0546h();
        V0(c0546h, u4.g.E.a());
        return N(n10, c0546h);
    }

    private boolean M0() {
        return this.f47271d.f47307a.f47062F.floatValue() < 1.0f || this.f47271d.f47307a.f47082Z != null;
    }

    private C0546h N(u4.g.N n10, C0546h c0546h) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (n10 instanceof u4.g.L) {
                arrayList.add(0, (u4.g.L) n10);
            }
            Object obj = n10.f47158b;
            if (obj == null) {
                break;
            }
            n10 = (u4.g.N) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W0(c0546h, (u4.g.L) it.next());
        }
        C0546h c0546h2 = this.f47271d;
        c0546h.f47313g = c0546h2.f47313g;
        c0546h.f47312f = c0546h2.f47312f;
        return c0546h;
    }

    private void N0() {
        this.f47271d = new C0546h();
        this.f47272e = new Stack<>();
        V0(this.f47271d, u4.g.E.a());
        C0546h c0546h = this.f47271d;
        c0546h.f47312f = null;
        c0546h.f47314h = false;
        this.f47272e.push(new C0546h(c0546h));
        this.f47274g = new Stack<>();
        this.f47273f = new Stack<>();
    }

    private u4.g.E.f O() {
        u4.g.E.f fVar;
        u4.g.E e10 = this.f47271d.f47307a;
        if (e10.f47069M == u4.g.E.h.LTR || (fVar = e10.f47070N) == u4.g.E.f.Middle) {
            return e10.f47070N;
        }
        u4.g.E.f fVar2 = u4.g.E.f.Start;
        return fVar == fVar2 ? u4.g.E.f.End : fVar2;
    }

    private void O0(float f10, float f11, float f12, float f13) {
        float fG = f12 + f10;
        float fH = f13 + f11;
        p314u4.g.C3200c c3200c = this.f47271d.f47307a.f47072P;
        if (c3200c != null) {
            f10 += c3200c.f47185d.g(this);
            f11 += this.f47271d.f47307a.f47072P.f47182a.h(this);
            fG -= this.f47271d.f47307a.f47072P.f47183b.g(this);
            fH -= this.f47271d.f47307a.f47072P.f47184c.h(this);
        }
        this.f47268a.clipRect(f10, f11, fG, fH);
    }

    private Path.FillType P() {
        u4.g.E.a aVar = this.f47271d.f47307a.f47081Y;
        return (aVar == null || aVar != u4.g.E.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void P0(C0546h c0546h, boolean z10, u4.g.O o10) {
        int i10;
        u4.g.E e10 = c0546h.f47307a;
        float fFloatValue = (z10 ? e10.f47092w : e10.f47094y).floatValue();
        if (o10 instanceof p314u4.g.C3203f) {
            i10 = ((p314u4.g.C3203f) o10).f47209q;
        } else if (!(o10 instanceof p314u4.g.C0545g)) {
            return;
        } else {
            i10 = c0546h.f47307a.f47063G.f47209q;
        }
        int iX = x(i10, fFloatValue);
        if (z10) {
            c0546h.f47310d.setColor(iX);
        } else {
            c0546h.f47311e.setColor(iX);
        }
    }

    private void Q0(boolean z10, u4.g.C c10) {
        if (z10) {
            if (W(c10.f47150e, 2147483648L)) {
                C0546h c0546h = this.f47271d;
                u4.g.E e10 = c0546h.f47307a;
                u4.g.O o10 = c10.f47150e.f47083a0;
                e10.f47090u = o10;
                c0546h.f47308b = o10 != null;
            }
            if (W(c10.f47150e, 4294967296L)) {
                this.f47271d.f47307a.f47092w = c10.f47150e.f47084b0;
            }
            if (W(c10.f47150e, 6442450944L)) {
                C0546h c0546h2 = this.f47271d;
                P0(c0546h2, z10, c0546h2.f47307a.f47090u);
                return;
            }
            return;
        }
        if (W(c10.f47150e, 2147483648L)) {
            C0546h c0546h3 = this.f47271d;
            u4.g.E e11 = c0546h3.f47307a;
            u4.g.O o11 = c10.f47150e.f47083a0;
            e11.f47093x = o11;
            c0546h3.f47309c = o11 != null;
        }
        if (W(c10.f47150e, 4294967296L)) {
            this.f47271d.f47307a.f47094y = c10.f47150e.f47084b0;
        }
        if (W(c10.f47150e, 6442450944L)) {
            C0546h c0546h4 = this.f47271d;
            P0(c0546h4, z10, c0546h4.f47307a.f47093x);
        }
    }

    private void R0() {
        this.f47268a.restore();
        this.f47271d = this.f47272e.pop();
    }

    private void S0() {
        this.f47268a.save();
        this.f47272e.push(this.f47271d);
        this.f47271d = new C0546h(this.f47271d);
    }

    private String T0(String str, boolean z10, boolean z11) {
        if (this.f47271d.f47314h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z10) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    private Path.FillType U() {
        u4.g.E.a aVar = this.f47271d.f47307a.f47091v;
        return (aVar == null || aVar != u4.g.E.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void U0(u4.g.K k10) {
        if (k10.f47158b == null || k10.f47147h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.f47274g.peek().invert(matrix)) {
            p314u4.g.C3199b c3199b = k10.f47147h;
            float f10 = c3199b.f47178a;
            float f11 = c3199b.f47179b;
            float fB = c3199b.b();
            p314u4.g.C3199b c3199b2 = k10.f47147h;
            float f12 = c3199b2.f47179b;
            float fB2 = c3199b2.b();
            float fC = k10.f47147h.c();
            p314u4.g.C3199b c3199b3 = k10.f47147h;
            float[] fArr = {f10, f11, fB, f12, fB2, fC, c3199b3.f47178a, c3199b3.c()};
            matrix.preConcat(this.f47268a.getMatrix());
            matrix.mapPoints(fArr);
            float f13 = fArr[0];
            float f14 = fArr[1];
            RectF rectF = new RectF(f13, f14, f13, f14);
            for (int i10 = 2; i10 <= 6; i10 += 2) {
                float f15 = fArr[i10];
                if (f15 < rectF.left) {
                    rectF.left = f15;
                }
                if (f15 > rectF.right) {
                    rectF.right = f15;
                }
                float f16 = fArr[i10 + 1];
                if (f16 < rectF.top) {
                    rectF.top = f16;
                }
                if (f16 > rectF.bottom) {
                    rectF.bottom = f16;
                }
            }
            u4.g.K k11 = (u4.g.K) this.f47273f.peek();
            p314u4.g.C3199b c3199b4 = k11.f47147h;
            if (c3199b4 == null) {
                k11.f47147h = p314u4.g.C3199b.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                c3199b4.e(p314u4.g.C3199b.a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    private static synchronized void V() {
        HashSet<String> hashSet = new HashSet<>();
        f47267i = hashSet;
        hashSet.add("Structure");
        f47267i.add("BasicStructure");
        f47267i.add("ConditionalProcessing");
        f47267i.add("Image");
        f47267i.add("Style");
        f47267i.add("ViewportAttribute");
        f47267i.add("Shape");
        f47267i.add("BasicText");
        f47267i.add("PaintAttribute");
        f47267i.add("BasicPaintAttribute");
        f47267i.add("OpacityAttribute");
        f47267i.add("BasicGraphicsAttribute");
        f47267i.add("Marker");
        f47267i.add("Gradient");
        f47267i.add("Pattern");
        f47267i.add("Clip");
        f47267i.add("BasicClip");
        f47267i.add("Mask");
        f47267i.add("View");
    }

    private void V0(C0546h c0546h, u4.g.E e10) {
        if (W(e10, 4096L)) {
            c0546h.f47307a.f47063G = e10.f47063G;
        }
        if (W(e10, 2048L)) {
            c0546h.f47307a.f47062F = e10.f47062F;
        }
        if (W(e10, 1L)) {
            c0546h.f47307a.f47090u = e10.f47090u;
            u4.g.O o10 = e10.f47090u;
            c0546h.f47308b = (o10 == null || o10 == p314u4.g.C3203f.f47208v) ? false : true;
        }
        if (W(e10, 4L)) {
            c0546h.f47307a.f47092w = e10.f47092w;
        }
        if (W(e10, 6149L)) {
            P0(c0546h, true, c0546h.f47307a.f47090u);
        }
        if (W(e10, 2L)) {
            c0546h.f47307a.f47091v = e10.f47091v;
        }
        if (W(e10, 8L)) {
            c0546h.f47307a.f47093x = e10.f47093x;
            u4.g.O o11 = e10.f47093x;
            c0546h.f47309c = (o11 == null || o11 == p314u4.g.C3203f.f47208v) ? false : true;
        }
        if (W(e10, 16L)) {
            c0546h.f47307a.f47094y = e10.f47094y;
        }
        if (W(e10, 6168L)) {
            P0(c0546h, false, c0546h.f47307a.f47093x);
        }
        if (W(e10, 34359738368L)) {
            c0546h.f47307a.f47087e0 = e10.f47087e0;
        }
        if (W(e10, 32L)) {
            u4.g.E e11 = c0546h.f47307a;
            p314u4.g.C3212p c3212p = e10.f47095z;
            e11.f47095z = c3212p;
            c0546h.f47311e.setStrokeWidth(c3212p.e(this));
        }
        if (W(e10, 64L)) {
            c0546h.f47307a.f47057A = e10.f47057A;
            int i10 = a.f47277b[e10.f47057A.ordinal()];
            if (i10 == 1) {
                c0546h.f47311e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i10 == 2) {
                c0546h.f47311e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i10 == 3) {
                c0546h.f47311e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (W(e10, 128L)) {
            c0546h.f47307a.f47058B = e10.f47058B;
            int i11 = a.f47278c[e10.f47058B.ordinal()];
            if (i11 == 1) {
                c0546h.f47311e.setStrokeJoin(Paint.Join.MITER);
            } else if (i11 == 2) {
                c0546h.f47311e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i11 == 3) {
                c0546h.f47311e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (W(e10, 256L)) {
            c0546h.f47307a.f47059C = e10.f47059C;
            c0546h.f47311e.setStrokeMiter(e10.f47059C.floatValue());
        }
        if (W(e10, 512L)) {
            c0546h.f47307a.f47060D = e10.f47060D;
        }
        if (W(e10, 1024L)) {
            c0546h.f47307a.f47061E = e10.f47061E;
        }
        Typeface typefaceT = null;
        if (W(e10, 1536L)) {
            p314u4.g.C3212p[] c3212pArr = c0546h.f47307a.f47060D;
            if (c3212pArr == null) {
                c0546h.f47311e.setPathEffect(null);
            } else {
                int length = c3212pArr.length;
                int i12 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i12];
                float f10 = 0.0f;
                for (int i13 = 0; i13 < i12; i13++) {
                    float fE = c0546h.f47307a.f47060D[i13 % length].e(this);
                    fArr[i13] = fE;
                    f10 += fE;
                }
                if (f10 == 0.0f) {
                    c0546h.f47311e.setPathEffect(null);
                } else {
                    float fE2 = c0546h.f47307a.f47061E.e(this);
                    if (fE2 < 0.0f) {
                        fE2 = (fE2 % f10) + f10;
                    }
                    c0546h.f47311e.setPathEffect(new DashPathEffect(fArr, fE2));
                }
            }
        }
        if (W(e10, 16384L)) {
            float fQ = Q();
            c0546h.f47307a.f47065I = e10.f47065I;
            c0546h.f47310d.setTextSize(e10.f47065I.f(this, fQ));
            c0546h.f47311e.setTextSize(e10.f47065I.f(this, fQ));
        }
        if (W(e10, 8192L)) {
            c0546h.f47307a.f47064H = e10.f47064H;
        }
        if (W(e10, 32768L)) {
            if (e10.f47066J.intValue() == -1 && c0546h.f47307a.f47066J.intValue() > 100) {
                u4.g.E e12 = c0546h.f47307a;
                e12.f47066J = Integer.valueOf(e12.f47066J.intValue() - 100);
            } else if (e10.f47066J.intValue() != 1 || c0546h.f47307a.f47066J.intValue() >= 900) {
                c0546h.f47307a.f47066J = e10.f47066J;
            } else {
                u4.g.E e13 = c0546h.f47307a;
                e13.f47066J = Integer.valueOf(e13.f47066J.intValue() + 100);
            }
        }
        if (W(e10, 65536L)) {
            c0546h.f47307a.f47067K = e10.f47067K;
        }
        if (W(e10, 106496L)) {
            if (c0546h.f47307a.f47064H != null && this.f47270c != null) {
                p314u4.g.k();
                for (String str : c0546h.f47307a.f47064H) {
                    u4.g.E e14 = c0546h.f47307a;
                    typefaceT = t(str, e14.f47066J, e14.f47067K);
                    if (typefaceT != null) {
                        break;
                    }
                }
            }
            if (typefaceT == null) {
                u4.g.E e15 = c0546h.f47307a;
                typefaceT = t("serif", e15.f47066J, e15.f47067K);
            }
            c0546h.f47310d.setTypeface(typefaceT);
            c0546h.f47311e.setTypeface(typefaceT);
        }
        if (W(e10, 131072L)) {
            c0546h.f47307a.f47068L = e10.f47068L;
            Paint paint = c0546h.f47310d;
            u4.g.E.EnumC0544g enumC0544g = e10.f47068L;
            u4.g.E.EnumC0544g enumC0544g2 = u4.g.E.EnumC0544g.LineThrough;
            paint.setStrikeThruText(enumC0544g == enumC0544g2);
            Paint paint2 = c0546h.f47310d;
            u4.g.E.EnumC0544g enumC0544g3 = e10.f47068L;
            u4.g.E.EnumC0544g enumC0544g4 = u4.g.E.EnumC0544g.Underline;
            paint2.setUnderlineText(enumC0544g3 == enumC0544g4);
            c0546h.f47311e.setStrikeThruText(e10.f47068L == enumC0544g2);
            c0546h.f47311e.setUnderlineText(e10.f47068L == enumC0544g4);
        }
        if (W(e10, 68719476736L)) {
            c0546h.f47307a.f47069M = e10.f47069M;
        }
        if (W(e10, 262144L)) {
            c0546h.f47307a.f47070N = e10.f47070N;
        }
        if (W(e10, 524288L)) {
            c0546h.f47307a.f47071O = e10.f47071O;
        }
        if (W(e10, 2097152L)) {
            c0546h.f47307a.f47073Q = e10.f47073Q;
        }
        if (W(e10, 4194304L)) {
            c0546h.f47307a.f47074R = e10.f47074R;
        }
        if (W(e10, 8388608L)) {
            c0546h.f47307a.f47075S = e10.f47075S;
        }
        if (W(e10, 16777216L)) {
            c0546h.f47307a.f47076T = e10.f47076T;
        }
        if (W(e10, 33554432L)) {
            c0546h.f47307a.f47077U = e10.f47077U;
        }
        if (W(e10, 1048576L)) {
            c0546h.f47307a.f47072P = e10.f47072P;
        }
        if (W(e10, 268435456L)) {
            c0546h.f47307a.f47080X = e10.f47080X;
        }
        if (W(e10, 536870912L)) {
            c0546h.f47307a.f47081Y = e10.f47081Y;
        }
        if (W(e10, 1073741824L)) {
            c0546h.f47307a.f47082Z = e10.f47082Z;
        }
        if (W(e10, 67108864L)) {
            c0546h.f47307a.f47078V = e10.f47078V;
        }
        if (W(e10, 134217728L)) {
            c0546h.f47307a.f47079W = e10.f47079W;
        }
        if (W(e10, 8589934592L)) {
            c0546h.f47307a.f47085c0 = e10.f47085c0;
        }
        if (W(e10, 17179869184L)) {
            c0546h.f47307a.f47086d0 = e10.f47086d0;
        }
        if (W(e10, 137438953472L)) {
            c0546h.f47307a.f47088f0 = e10.f47088f0;
        }
    }

    private boolean W(u4.g.E e10, long j10) {
        return (e10.f47089q & j10) != 0;
    }

    private void W0(C0546h c0546h, u4.g.L l10) {
        c0546h.f47307a.d(l10.f47158b == null);
        u4.g.E e10 = l10.f47150e;
        if (e10 != null) {
            V0(c0546h, e10);
        }
        if (this.f47270c.n()) {
            for (u4.b.p pVar : this.f47270c.d()) {
                if (p314u4.b.l(this.f47275h, pVar.f46993a, l10)) {
                    V0(c0546h, pVar.f46994b);
                }
            }
        }
        u4.g.E e11 = l10.f47151f;
        if (e11 != null) {
            V0(c0546h, e11);
        }
    }

    private void X(boolean z10, p314u4.g.C3199b c3199b, u4.g.M m10) {
        float f10;
        float f11;
        float f12;
        float f13;
        String str = m10.f47219l;
        if (str != null) {
            H(m10, str);
        }
        Boolean bool = m10.f47216i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0546h c0546h = this.f47271d;
        Paint paint = z10 ? c0546h.f47310d : c0546h.f47311e;
        if (z11) {
            p314u4.g.C3199b c3199bS = S();
            p314u4.g.C3212p c3212p = m10.f47153m;
            float fG = c3212p != null ? c3212p.g(this) : 0.0f;
            p314u4.g.C3212p c3212p2 = m10.f47154n;
            float fH = c3212p2 != null ? c3212p2.h(this) : 0.0f;
            p314u4.g.C3212p c3212p3 = m10.f47155o;
            float fG2 = c3212p3 != null ? c3212p3.g(this) : c3199bS.f47180c;
            p314u4.g.C3212p c3212p4 = m10.f47156p;
            f13 = fG2;
            f10 = fG;
            f12 = fH;
            f11 = c3212p4 != null ? c3212p4.h(this) : 0.0f;
        } else {
            p314u4.g.C3212p c3212p5 = m10.f47153m;
            float f14 = c3212p5 != null ? c3212p5.f(this, 1.0f) : 0.0f;
            p314u4.g.C3212p c3212p6 = m10.f47154n;
            float f15 = c3212p6 != null ? c3212p6.f(this, 1.0f) : 0.0f;
            p314u4.g.C3212p c3212p7 = m10.f47155o;
            float f16 = c3212p7 != null ? c3212p7.f(this, 1.0f) : 1.0f;
            p314u4.g.C3212p c3212p8 = m10.f47156p;
            f10 = f14;
            f11 = c3212p8 != null ? c3212p8.f(this, 1.0f) : 0.0f;
            f12 = f15;
            f13 = f16;
        }
        S0();
        this.f47271d = M(m10);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(c3199b.f47178a, c3199b.f47179b);
            matrix.preScale(c3199b.f47180c, c3199b.f47181d);
        }
        Matrix matrix2 = m10.f47217j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = m10.f47215h.size();
        if (size == 0) {
            R0();
            if (z10) {
                this.f47271d.f47308b = false;
                return;
            } else {
                this.f47271d.f47309c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<u4.g.N> it = m10.f47215h.iterator();
        float f17 = -1.0f;
        while (it.hasNext()) {
            u4.g.D d10 = (u4.g.D) it.next();
            Float f18 = d10.f47056h;
            float fFloatValue = f18 != null ? f18.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f17) {
                fArr[i10] = fFloatValue;
                f17 = fFloatValue;
            } else {
                fArr[i10] = f17;
            }
            S0();
            W0(this.f47271d, d10);
            u4.g.E e10 = this.f47271d.f47307a;
            p314u4.g.C3203f c3203f = (p314u4.g.C3203f) e10.f47078V;
            if (c3203f == null) {
                c3203f = p314u4.g.C3203f.f47207u;
            }
            iArr[i10] = x(c3203f.f47209q, e10.f47079W.floatValue());
            i10++;
            R0();
        }
        if ((f10 == f13 && f12 == f11) || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        p314u4.g.EnumC3207k enumC3207k = m10.f47218k;
        if (enumC3207k != null) {
            if (enumC3207k == p314u4.g.EnumC3207k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (enumC3207k == p314u4.g.EnumC3207k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        LinearGradient linearGradient = new LinearGradient(f10, f12, f13, f11, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(w(this.f47271d.f47307a.f47092w.floatValue()));
    }

    private void X0() {
        int iX;
        u4.g.E e10 = this.f47271d.f47307a;
        u4.g.O o10 = e10.f47085c0;
        if (o10 instanceof p314u4.g.C3203f) {
            iX = ((p314u4.g.C3203f) o10).f47209q;
        } else if (!(o10 instanceof p314u4.g.C0545g)) {
            return;
        } else {
            iX = e10.f47063G.f47209q;
        }
        Float f10 = e10.f47086d0;
        if (f10 != null) {
            iX = x(iX, f10.floatValue());
        }
        this.f47268a.drawColor(iX);
    }

    private Path Y(p314u4.g.C3201d c3201d) {
        p314u4.g.C3212p c3212p = c3201d.f47188o;
        float fG = c3212p != null ? c3212p.g(this) : 0.0f;
        p314u4.g.C3212p c3212p2 = c3201d.f47189p;
        float fH = c3212p2 != null ? c3212p2.h(this) : 0.0f;
        float fE = c3201d.f47190q.e(this);
        float f10 = fG - fE;
        float f11 = fH - fE;
        float f12 = fG + fE;
        float f13 = fH + fE;
        if (c3201d.f47147h == null) {
            float f14 = 2.0f * fE;
            c3201d.f47147h = new p314u4.g.C3199b(f10, f11, f14, f14);
        }
        float f15 = 0.5522848f * fE;
        Path path = new Path();
        path.moveTo(fG, f11);
        float f16 = fG + f15;
        float f17 = fH - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fH);
        float f18 = fH + f15;
        path.cubicTo(f12, f18, f16, f13, fG, f13);
        float f19 = fG - f15;
        path.cubicTo(f19, f13, f10, f18, f10, fH);
        path.cubicTo(f10, f17, f19, f11, fG, f11);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y0() {
        Boolean bool = this.f47271d.f47307a.f47077U;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private Path Z(p314u4.g.C3205i c3205i) {
        p314u4.g.C3212p c3212p = c3205i.f47211o;
        float fG = c3212p != null ? c3212p.g(this) : 0.0f;
        p314u4.g.C3212p c3212p2 = c3205i.f47212p;
        float fH = c3212p2 != null ? c3212p2.h(this) : 0.0f;
        float fG2 = c3205i.f47213q.g(this);
        float fH2 = c3205i.f47214r.h(this);
        float f10 = fG - fG2;
        float f11 = fH - fH2;
        float f12 = fG + fG2;
        float f13 = fH + fH2;
        if (c3205i.f47147h == null) {
            c3205i.f47147h = new p314u4.g.C3199b(f10, f11, fG2 * 2.0f, 2.0f * fH2);
        }
        float f14 = fG2 * 0.5522848f;
        float f15 = 0.5522848f * fH2;
        Path path = new Path();
        path.moveTo(fG, f11);
        float f16 = fG + f14;
        float f17 = fH - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fH);
        float f18 = f15 + fH;
        path.cubicTo(f12, f18, f16, f13, fG, f13);
        float f19 = fG - f14;
        path.cubicTo(f19, f13, f10, f18, f10, fH);
        path.cubicTo(f10, f17, f19, f11, fG, f11);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    private Path a0(p314u4.g.C3213q c3213q) {
        p314u4.g.C3212p c3212p = c3213q.f47234o;
        float fG = c3212p == null ? 0.0f : c3212p.g(this);
        p314u4.g.C3212p c3212p2 = c3213q.f47235p;
        float fH = c3212p2 == null ? 0.0f : c3212p2.h(this);
        p314u4.g.C3212p c3212p3 = c3213q.f47236q;
        float fG2 = c3212p3 == null ? 0.0f : c3212p3.g(this);
        p314u4.g.C3212p c3212p4 = c3213q.f47237r;
        float fH2 = c3212p4 != null ? c3212p4.h(this) : 0.0f;
        if (c3213q.f47147h == null) {
            c3213q.f47147h = new p314u4.g.C3199b(Math.min(fG, fG2), Math.min(fH, fH2), Math.abs(fG2 - fG), Math.abs(fH2 - fH));
        }
        Path path = new Path();
        path.moveTo(fG, fH);
        path.lineTo(fG2, fH2);
        return path;
    }

    private Path b0(p314u4.g.C3222z c3222z) {
        Path path = new Path();
        float[] fArr = c3222z.f47266o;
        path.moveTo(fArr[0], fArr[1]);
        int i10 = 2;
        while (true) {
            float[] fArr2 = c3222z.f47266o;
            if (i10 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i10], fArr2[i10 + 1]);
            i10 += 2;
        }
        if (c3222z instanceof u4.g.A) {
            path.close();
        }
        if (c3222z.f47147h == null) {
            c3222z.f47147h = m(path);
        }
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    private Path c0(u4.g.B b10) {
        float fG;
        float fH;
        float fMin;
        p314u4.g.C3212p c3212p;
        float fG2;
        p314u4.g.C3212p c3212p2;
        float fH2;
        float fG3;
        float fH3;
        float f10;
        float f11;
        Path path;
        Path path2;
        p314u4.g.C3212p c3212p3 = b10.f47054s;
        if (c3212p3 == null && b10.f47055t == null) {
            fG = 0.0f;
        } else {
            if (c3212p3 != null) {
                if (b10.f47055t == null) {
                    fG = c3212p3.g(this);
                } else {
                    fG = c3212p3.g(this);
                    fH = b10.f47055t.h(this);
                }
                fMin = Math.min(fG, b10.f47052q.g(this) / 2.0f);
                float fMin2 = Math.min(fH, b10.f47053r.h(this) / 2.0f);
                c3212p = b10.f47050o;
                if (c3212p != null) {
                    fG2 = c3212p.g(this);
                } else {
                    fG2 = 0.0f;
                }
                c3212p2 = b10.f47051p;
                if (c3212p2 != null) {
                    fH2 = c3212p2.h(this);
                } else {
                    fH2 = 0.0f;
                }
                fG3 = b10.f47052q.g(this);
                fH3 = b10.f47053r.h(this);
                if (b10.f47147h == null) {
                    b10.f47147h = new p314u4.g.C3199b(fG2, fH2, fG3, fH3);
                }
                f10 = fG2 + fG3;
                f11 = fH2 + fH3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path2 = path;
                    path2.moveTo(fG2, fH2);
                    path2.lineTo(f10, fH2);
                    path2.lineTo(f10, f11);
                    path2.lineTo(fG2, f11);
                    path2.lineTo(fG2, fH2);
                } else {
                    float f12 = fMin * 0.5522848f;
                    float f13 = 0.5522848f * fMin2;
                    float f14 = fH2 + fMin2;
                    path.moveTo(fG2, f14);
                    float f15 = f14 - f13;
                    float f16 = fG2 + fMin;
                    float f17 = f16 - f12;
                    path.cubicTo(fG2, f15, f17, fH2, f16, fH2);
                    float f18 = f10 - fMin;
                    path.lineTo(f18, fH2);
                    float f19 = f18 + f12;
                    path.cubicTo(f19, fH2, f10, f15, f10, f14);
                    float f20 = f11 - fMin2;
                    path.lineTo(f10, f20);
                    float f21 = f20 + f13;
                    path2 = path;
                    path.cubicTo(f10, f21, f19, f11, f18, f11);
                    path2.lineTo(f16, f11);
                    path2.cubicTo(f17, f11, fG2, f21, fG2, f20);
                    path2.lineTo(fG2, f14);
                }
                path2.close();
                return path2;
            }
            fG = b10.f47055t.h(this);
        }
        fH = fG;
        fMin = Math.min(fG, b10.f47052q.g(this) / 2.0f);
        float fMin3 = Math.min(fH, b10.f47053r.h(this) / 2.0f);
        c3212p = b10.f47050o;
        if (c3212p != null) {
            fG2 = c3212p.g(this);
        } else {
            fG2 = 0.0f;
        }
        c3212p2 = b10.f47051p;
        if (c3212p2 != null) {
            fH2 = c3212p2.h(this);
        } else {
            fH2 = 0.0f;
        }
        fG3 = b10.f47052q.g(this);
        fH3 = b10.f47053r.h(this);
        if (b10.f47147h == null) {
            b10.f47147h = new p314u4.g.C3199b(fG2, fH2, fG3, fH3);
        }
        f10 = fG2 + fG3;
        f11 = fH2 + fH3;
        path = new Path();
        if (fMin != 0.0f) {
            path2 = path;
            path2.moveTo(fG2, fH2);
            path2.lineTo(f10, fH2);
            path2.lineTo(f10, f11);
            path2.lineTo(fG2, f11);
            path2.lineTo(fG2, fH2);
        } else {
            path2 = path;
            path2.moveTo(fG2, fH2);
            path2.lineTo(f10, fH2);
            path2.lineTo(f10, f11);
            path2.lineTo(fG2, f11);
            path2.lineTo(fG2, fH2);
        }
        path2.close();
        return path2;
    }

    private Path d0(u4.g.W w10) {
        List<p314u4.g.C3212p> list = w10.f47174o;
        float fH = 0.0f;
        float fG = (list == null || list.size() == 0) ? 0.0f : w10.f47174o.get(0).g(this);
        List<p314u4.g.C3212p> list2 = w10.f47175p;
        float fH2 = (list2 == null || list2.size() == 0) ? 0.0f : w10.f47175p.get(0).h(this);
        List<p314u4.g.C3212p> list3 = w10.f47176q;
        float fG2 = (list3 == null || list3.size() == 0) ? 0.0f : w10.f47176q.get(0).g(this);
        List<p314u4.g.C3212p> list4 = w10.f47177r;
        if (list4 != null && list4.size() != 0) {
            fH = w10.f47177r.get(0).h(this);
        }
        if (this.f47271d.f47307a.f47070N != u4.g.E.f.Start) {
            float fN = n(w10);
            if (this.f47271d.f47307a.f47070N == u4.g.E.f.Middle) {
                fN /= 2.0f;
            }
            fG -= fN;
        }
        if (w10.f47147h == null) {
            i iVar = new i(fG, fH2);
            E(w10, iVar);
            RectF rectF = iVar.f47318d;
            w10.f47147h = new p314u4.g.C3199b(rectF.left, rectF.top, rectF.width(), iVar.f47318d.height());
        }
        Path path = new Path();
        E(w10, new g(fG + fG2, fH2 + fH, path));
        return path;
    }

    private void e0(boolean z10, p314u4.g.C3199b c3199b, u4.g.Q q10) {
        float f10;
        float f11;
        float f12;
        String str = q10.f47219l;
        if (str != null) {
            H(q10, str);
        }
        Boolean bool = q10.f47216i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0546h c0546h = this.f47271d;
        Paint paint = z10 ? c0546h.f47310d : c0546h.f47311e;
        if (z11) {
            p314u4.g.C3212p c3212p = new p314u4.g.C3212p(50.0f, u4.g.d0.percent);
            p314u4.g.C3212p c3212p2 = q10.f47160m;
            float fG = c3212p2 != null ? c3212p2.g(this) : c3212p.g(this);
            p314u4.g.C3212p c3212p3 = q10.f47161n;
            float fH = c3212p3 != null ? c3212p3.h(this) : c3212p.h(this);
            p314u4.g.C3212p c3212p4 = q10.f47162o;
            f11 = c3212p4 != null ? c3212p4.e(this) : c3212p.e(this);
            f10 = fG;
            f12 = fH;
        } else {
            p314u4.g.C3212p c3212p5 = q10.f47160m;
            float f13 = c3212p5 != null ? c3212p5.f(this, 1.0f) : 0.5f;
            p314u4.g.C3212p c3212p6 = q10.f47161n;
            float f14 = c3212p6 != null ? c3212p6.f(this, 1.0f) : 0.5f;
            p314u4.g.C3212p c3212p7 = q10.f47162o;
            f10 = f13;
            f11 = c3212p7 != null ? c3212p7.f(this, 1.0f) : 0.5f;
            f12 = f14;
        }
        S0();
        this.f47271d = M(q10);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(c3199b.f47178a, c3199b.f47179b);
            matrix.preScale(c3199b.f47180c, c3199b.f47181d);
        }
        Matrix matrix2 = q10.f47217j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = q10.f47215h.size();
        if (size == 0) {
            R0();
            if (z10) {
                this.f47271d.f47308b = false;
                return;
            } else {
                this.f47271d.f47309c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<u4.g.N> it = q10.f47215h.iterator();
        float f15 = -1.0f;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            u4.g.D d10 = (u4.g.D) it.next();
            Float f16 = d10.f47056h;
            float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f15) {
                fArr[i10] = fFloatValue;
                f15 = fFloatValue;
            } else {
                fArr[i10] = f15;
            }
            S0();
            W0(this.f47271d, d10);
            u4.g.E e10 = this.f47271d.f47307a;
            p314u4.g.C3203f c3203f = (p314u4.g.C3203f) e10.f47078V;
            if (c3203f == null) {
                c3203f = p314u4.g.C3203f.f47207u;
            }
            iArr[i10] = x(c3203f.f47209q, e10.f47079W.floatValue());
            i10++;
            R0();
        }
        if (f11 == 0.0f || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        p314u4.g.EnumC3207k enumC3207k = q10.f47218k;
        if (enumC3207k != null) {
            if (enumC3207k == p314u4.g.EnumC3207k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (enumC3207k == p314u4.g.EnumC3207k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        RadialGradient radialGradient = new RadialGradient(f10, f12, f11, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(w(this.f47271d.f47307a.f47092w.floatValue()));
    }

    private p314u4.g.C3199b f0(p314u4.g.C3212p c3212p, p314u4.g.C3212p c3212p2, p314u4.g.C3212p c3212p3, p314u4.g.C3212p c3212p4) {
        float fG = c3212p != null ? c3212p.g(this) : 0.0f;
        float fH = c3212p2 != null ? c3212p2.h(this) : 0.0f;
        p314u4.g.C3199b c3199bS = S();
        return new p314u4.g.C3199b(fG, fH, c3212p3 != null ? c3212p3.g(this) : c3199bS.f47180c, c3212p4 != null ? c3212p4.h(this) : c3199bS.f47181d);
    }

    @TargetApi(19)
    private Path g0(u4.g.K k10, boolean z10) {
        Path pathD0;
        Path pathJ;
        this.f47272e.push(this.f47271d);
        C0546h c0546h = new C0546h(this.f47271d);
        this.f47271d = c0546h;
        W0(c0546h, k10);
        if (!A() || !Y0()) {
            this.f47271d = this.f47272e.pop();
            return null;
        }
        if (k10 instanceof u4.g.e0) {
            if (!z10) {
                F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            u4.g.e0 e0Var = (u4.g.e0) k10;
            u4.g.N nP = k10.f47157a.p(e0Var.f47202p);
            if (nP == null) {
                F("Use reference '%s' not found", e0Var.f47202p);
                this.f47271d = this.f47272e.pop();
                return null;
            }
            if (!(nP instanceof u4.g.K)) {
                this.f47271d = this.f47272e.pop();
                return null;
            }
            pathD0 = g0((u4.g.K) nP, false);
            if (pathD0 == null) {
                return null;
            }
            if (e0Var.f47147h == null) {
                e0Var.f47147h = m(pathD0);
            }
            Matrix matrix = e0Var.f47225o;
            if (matrix != null) {
                pathD0.transform(matrix);
            }
        } else if (k10 instanceof p314u4.g.AbstractC3208l) {
            p314u4.g.AbstractC3208l abstractC3208l = (p314u4.g.AbstractC3208l) k10;
            if (k10 instanceof p314u4.g.C3218v) {
                pathD0 = new d(((p314u4.g.C3218v) k10).f47252o).f();
                if (k10.f47147h == null) {
                    k10.f47147h = m(pathD0);
                }
            } else if (k10 instanceof u4.g.B) {
                pathD0 = c0((u4.g.B) k10);
            } else if (k10 instanceof p314u4.g.C3201d) {
                pathD0 = Y((p314u4.g.C3201d) k10);
            } else if (k10 instanceof p314u4.g.C3205i) {
                pathD0 = Z((p314u4.g.C3205i) k10);
            } else {
                pathD0 = k10 instanceof p314u4.g.C3222z ? b0((p314u4.g.C3222z) k10) : null;
            }
            if (pathD0 == null) {
                return null;
            }
            if (abstractC3208l.f47147h == null) {
                abstractC3208l.f47147h = m(pathD0);
            }
            Matrix matrix2 = abstractC3208l.f47224n;
            if (matrix2 != null) {
                pathD0.transform(matrix2);
            }
            pathD0.setFillType(P());
        } else {
            if (!(k10 instanceof u4.g.W)) {
                F("Invalid %s element found in clipPath definition", k10.o());
                return null;
            }
            u4.g.W w10 = (u4.g.W) k10;
            pathD0 = d0(w10);
            if (pathD0 == null) {
                return null;
            }
            Matrix matrix3 = w10.f47169s;
            if (matrix3 != null) {
                pathD0.transform(matrix3);
            }
            pathD0.setFillType(P());
        }
        if (this.f47271d.f47307a.f47080X != null && (pathJ = j(k10, k10.f47147h)) != null) {
            pathD0.op(pathJ, Path.Op.INTERSECT);
        }
        this.f47271d = this.f47272e.pop();
        return pathD0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, p314u4.g.InterfaceC3220x interfaceC3220x) {
        if (f10 == f15 && f11 == f16) {
            return;
        }
        if (f12 == 0.0f || f13 == 0.0f) {
            interfaceC3220x.e(f15, f16);
            return;
        }
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        double radians = Math.toRadians(((double) f14) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d10 = ((double) (f10 - f15)) / 2.0d;
        double d11 = ((double) (f11 - f16)) / 2.0d;
        double d12 = (dCos * d10) + (dSin * d11);
        double d13 = ((-dSin) * d10) + (d11 * dCos);
        double d14 = fAbs * fAbs;
        double d15 = fAbs2 * fAbs2;
        double d16 = d12 * d12;
        double d17 = d13 * d13;
        double d18 = (d16 / d14) + (d17 / d15);
        if (d18 > 0.99999d) {
            double dSqrt = Math.sqrt(d18) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d14 = fAbs * fAbs;
            d15 = fAbs2 * fAbs2;
        }
        double d19 = z10 == z11 ? -1.0d : 1.0d;
        double d20 = d14 * d15;
        double d21 = d14 * d17;
        double d22 = d15 * d16;
        double d23 = ((d20 - d21) - d22) / (d21 + d22);
        if (d23 < 0.0d) {
            d23 = 0.0d;
        }
        double dSqrt2 = d19 * Math.sqrt(d23);
        double d24 = fAbs;
        double d25 = fAbs2;
        double d26 = ((d24 * d13) / d25) * dSqrt2;
        float f17 = fAbs;
        float f18 = fAbs2;
        double d27 = dSqrt2 * (-((d25 * d12) / d24));
        double d28 = (((double) (f10 + f15)) / 2.0d) + ((dCos * d26) - (dSin * d27));
        double d29 = (((double) (f11 + f16)) / 2.0d) + (dSin * d26) + (dCos * d27);
        double d30 = (d12 - d26) / d24;
        double d31 = (d13 - d27) / d25;
        double d32 = ((-d12) - d26) / d24;
        double d33 = ((-d13) - d27) / d25;
        double d34 = (d30 * d30) + (d31 * d31);
        double dAcos = (d31 < 0.0d ? -1.0d : 1.0d) * Math.acos(d30 / Math.sqrt(d34));
        double dV = ((d30 * d33) - (d31 * d32) < 0.0d ? -1.0d : 1.0d) * v(((d30 * d32) + (d31 * d33)) / Math.sqrt(d34 * ((d32 * d32) + (d33 * d33))));
        if (!z11 && dV > 0.0d) {
            dV -= 6.283185307179586d;
        } else if (z11 && dV < 0.0d) {
            dV += 6.283185307179586d;
        }
        float[] fArrI = i(dAcos % 6.283185307179586d, dV % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(f17, f18);
        matrix.postRotate(f14);
        matrix.postTranslate((float) d28, (float) d29);
        matrix.mapPoints(fArrI);
        fArrI[fArrI.length - 2] = f15;
        fArrI[fArrI.length - 1] = f16;
        for (int i10 = 0; i10 < fArrI.length; i10 += 6) {
            interfaceC3220x.c(fArrI[i10], fArrI[i10 + 1], fArrI[i10 + 2], fArrI[i10 + 3], fArrI[i10 + 4], fArrI[i10 + 5]);
        }
    }

    private void h0() {
        this.f47273f.pop();
        this.f47274g.pop();
    }

    private static float[] i(double d10, double d11) {
        int iCeil = (int) Math.ceil((Math.abs(d11) * 2.0d) / 3.141592653589793d);
        double d12 = d11 / ((double) iCeil);
        double d13 = d12 / 2.0d;
        double dSin = (Math.sin(d13) * 1.3333333333333333d) / (Math.cos(d13) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i10 = 0;
        int i11 = 0;
        while (i10 < iCeil) {
            double d14 = d10 + (((double) i10) * d12);
            double dCos = Math.cos(d14);
            double dSin2 = Math.sin(d14);
            double d15 = d12;
            fArr[i11] = (float) (dCos - (dSin * dSin2));
            fArr[i11 + 1] = (float) (dSin2 + (dCos * dSin));
            double d16 = d14 + d15;
            double dCos2 = Math.cos(d16);
            double dSin3 = Math.sin(d16);
            fArr[i11 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr[i11 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i12 = i11 + 5;
            fArr[i11 + 4] = (float) dCos2;
            i11 += 6;
            fArr[i12] = (float) dSin3;
            i10++;
            d12 = d15;
        }
        return fArr;
    }

    private void i0(u4.g.J j10) {
        this.f47273f.push(j10);
        this.f47274g.push(this.f47268a.getMatrix());
    }

    @TargetApi(19)
    private Path j(u4.g.K k10, p314u4.g.C3199b c3199b) {
        Path pathG0;
        u4.g.N nP = k10.f47157a.p(this.f47271d.f47307a.f47080X);
        if (nP == null) {
            F("ClipPath reference '%s' not found", this.f47271d.f47307a.f47080X);
            return null;
        }
        p314u4.g.C3202e c3202e = (p314u4.g.C3202e) nP;
        this.f47272e.push(this.f47271d);
        this.f47271d = M(c3202e);
        Boolean bool = c3202e.f47201p;
        boolean z10 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(c3199b.f47178a, c3199b.f47179b);
            matrix.preScale(c3199b.f47180c, c3199b.f47181d);
        }
        Matrix matrix2 = c3202e.f47225o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (u4.g.N n10 : c3202e.f47136i) {
            if ((n10 instanceof u4.g.K) && (pathG0 = g0((u4.g.K) n10, true)) != null) {
                path.op(pathG0, Path.Op.UNION);
            }
        }
        if (this.f47271d.f47307a.f47080X != null) {
            if (c3202e.f47147h == null) {
                c3202e.f47147h = m(path);
            }
            Path pathJ = j(c3202e, c3202e.f47147h);
            if (pathJ != null) {
                path.op(pathJ, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f47271d = this.f47272e.pop();
        return path;
    }

    private void j0(u4.g.K k10) {
        k0(k10, k10.f47147h);
    }

    private List<c> k(p314u4.g.C3213q c3213q) {
        p314u4.g.C3212p c3212p = c3213q.f47234o;
        float fG = c3212p != null ? c3212p.g(this) : 0.0f;
        p314u4.g.C3212p c3212p2 = c3213q.f47235p;
        float fH = c3212p2 != null ? c3212p2.h(this) : 0.0f;
        p314u4.g.C3212p c3212p3 = c3213q.f47236q;
        float fG2 = c3212p3 != null ? c3212p3.g(this) : 0.0f;
        p314u4.g.C3212p c3212p4 = c3213q.f47237r;
        float fH2 = c3212p4 != null ? c3212p4.h(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f10 = fG2 - fG;
        float f11 = fH2 - fH;
        arrayList.add(new c(fG, fH, f10, f11));
        arrayList.add(new c(fG2, fH2, f10, f11));
        return arrayList;
    }

    private void k0(u4.g.K k10, p314u4.g.C3199b c3199b) {
        if (this.f47271d.f47307a.f47082Z != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f47268a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f47268a.saveLayer(null, paint2, 31);
            p314u4.g.C3215s c3215s = (p314u4.g.C3215s) this.f47270c.p(this.f47271d.f47307a.f47082Z);
            J0(c3215s, k10, c3199b);
            this.f47268a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f47268a.saveLayer(null, paint3, 31);
            J0(c3215s, k10, c3199b);
            this.f47268a.restore();
            this.f47268a.restore();
        }
        R0();
    }

    private List<c> l(p314u4.g.C3222z c3222z) {
        int length = c3222z.f47266o.length;
        int i10 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = c3222z.f47266o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i10 < length) {
            float[] fArr2 = c3222z.f47266o;
            float f12 = fArr2[i10];
            float f13 = fArr2[i10 + 1];
            cVar.a(f12, f13);
            arrayList.add(cVar);
            i10 += 2;
            cVar = new c(f12, f13, f12 - cVar.f47288a, f13 - cVar.f47289b);
            f11 = f13;
            f10 = f12;
        }
        if (c3222z instanceof u4.g.A) {
            float[] fArr3 = c3222z.f47266o;
            float f14 = fArr3[0];
            if (f10 != f14) {
                float f15 = fArr3[1];
                if (f11 != f15) {
                    cVar.a(f14, f15);
                    arrayList.add(cVar);
                    c cVar2 = new c(f14, f15, f14 - cVar.f47288a, f15 - cVar.f47289b);
                    cVar2.b((c) arrayList.get(0));
                    arrayList.add(cVar2);
                    arrayList.set(0, cVar2);
                }
            }
        } else {
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void l0(u4.g.N n10, j jVar) {
        float f10;
        float fH;
        float fG;
        u4.g.E.f fVarO;
        if (jVar.a((u4.g.Y) n10)) {
            if (n10 instanceof u4.g.Z) {
                S0();
                L0((u4.g.Z) n10);
                R0();
                return;
            }
            if (!(n10 instanceof u4.g.V)) {
                if (n10 instanceof u4.g.U) {
                    S0();
                    u4.g.U u10 = (u4.g.U) n10;
                    W0(this.f47271d, u10);
                    if (A()) {
                        r((u4.g.K) u10.g());
                        u4.g.N nP = n10.f47157a.p(u10.f47166o);
                        if (nP == null || !(nP instanceof u4.g.Y)) {
                            F("Tref reference '%s' not found", u10.f47166o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            G((u4.g.Y) nP, sb2);
                            if (sb2.length() > 0) {
                                jVar.b(sb2.toString());
                            }
                        }
                    }
                    R0();
                    return;
                }
                return;
            }
            y("TSpan render", new Object[0]);
            S0();
            u4.g.V v10 = (u4.g.V) n10;
            W0(this.f47271d, v10);
            if (A()) {
                List<p314u4.g.C3212p> list = v10.f47174o;
                boolean z10 = list != null && list.size() > 0;
                boolean z11 = jVar instanceof f;
                float fH2 = 0.0f;
                if (z11) {
                    float fG2 = !z10 ? ((f) jVar).f47300b : v10.f47174o.get(0).g(this);
                    List<p314u4.g.C3212p> list2 = v10.f47175p;
                    fH = (list2 == null || list2.size() == 0) ? ((f) jVar).f47301c : v10.f47175p.get(0).h(this);
                    List<p314u4.g.C3212p> list3 = v10.f47176q;
                    fG = (list3 == null || list3.size() == 0) ? 0.0f : v10.f47176q.get(0).g(this);
                    List<p314u4.g.C3212p> list4 = v10.f47177r;
                    if (list4 != null && list4.size() != 0) {
                        fH2 = v10.f47177r.get(0).h(this);
                    }
                    f10 = fH2;
                    fH2 = fG2;
                } else {
                    f10 = 0.0f;
                    fH = 0.0f;
                    fG = 0.0f;
                }
                if (z10 && (fVarO = O()) != u4.g.E.f.Start) {
                    float fN = n(v10);
                    if (fVarO == u4.g.E.f.Middle) {
                        fN /= 2.0f;
                    }
                    fH2 -= fN;
                }
                r((u4.g.K) v10.g());
                if (z11) {
                    f fVar = (f) jVar;
                    fVar.f47300b = fH2 + fG;
                    fVar.f47301c = fH + f10;
                }
                boolean zM0 = m0();
                E(v10, jVar);
                if (zM0) {
                    j0(v10);
                }
            }
            R0();
        }
    }

    private p314u4.g.C3199b m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new p314u4.g.C3199b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private boolean m0() {
        u4.g.N nP;
        if (!M0()) {
            return false;
        }
        this.f47268a.saveLayerAlpha(null, w(this.f47271d.f47307a.f47062F.floatValue()), 31);
        this.f47272e.push(this.f47271d);
        C0546h c0546h = new C0546h(this.f47271d);
        this.f47271d = c0546h;
        String str = c0546h.f47307a.f47082Z;
        if (str != null && ((nP = this.f47270c.p(str)) == null || !(nP instanceof p314u4.g.C3215s))) {
            F("Mask reference '%s' not found", this.f47271d.f47307a.f47082Z);
            this.f47271d.f47307a.f47082Z = null;
        }
        return true;
    }

    private float n(u4.g.Y y10) {
        k kVar = new k(this, null);
        E(y10, kVar);
        return kVar.f47321b;
    }

    private c n0(c cVar, c cVar2, c cVar3) {
        float fD = D(cVar2.f47290c, cVar2.f47291d, cVar2.f47288a - cVar.f47288a, cVar2.f47289b - cVar.f47289b);
        if (fD == 0.0f) {
            fD = D(cVar2.f47290c, cVar2.f47291d, cVar3.f47288a - cVar2.f47288a, cVar3.f47289b - cVar2.f47289b);
        }
        if (fD > 0.0f) {
            return cVar2;
        }
        if (fD == 0.0f && (cVar2.f47290c > 0.0f || cVar2.f47291d >= 0.0f)) {
            return cVar2;
        }
        cVar2.f47290c = -cVar2.f47290c;
        cVar2.f47291d = -cVar2.f47291d;
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Matrix o(p314u4.g.C3199b r10, p314u4.g.C3199b r11, p314u4.e r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L9d
            u4.e$a r1 = r12.a()
            if (r1 != 0) goto Lf
            goto L9d
        Lf:
            float r1 = r10.f47180c
            float r2 = r11.f47180c
            float r1 = r1 / r2
            float r2 = r10.f47181d
            float r3 = r11.f47181d
            float r2 = r2 / r3
            float r3 = r11.f47178a
            float r3 = -r3
            float r4 = r11.f47179b
            float r4 = -r4
            u4.e r5 = p314u4.e.f47013d
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L35
            float r11 = r10.f47178a
            float r10 = r10.f47179b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            u4.e$b r5 = r12.b()
            u4.e$b r6 = u4.e.b.slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r10.f47180c
            float r2 = r2 / r1
            float r5 = r10.f47181d
            float r5 = r5 / r1
            int[] r6 = u4.h.a.f47276a
            u4.e$a r7 = r12.a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L68
        L5e:
            float r7 = r11.f47180c
            float r7 = r7 - r2
        L61:
            float r3 = r3 - r7
            goto L68
        L63:
            float r7 = r11.f47180c
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L61
        L68:
            u4.e$a r12 = r12.a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L8b
            r2 = 3
            if (r12 == r2) goto L86
            r2 = 5
            if (r12 == r2) goto L8b
            r2 = 6
            if (r12 == r2) goto L86
            r2 = 7
            if (r12 == r2) goto L8b
            r2 = 8
            if (r12 == r2) goto L86
            goto L90
        L86:
            float r11 = r11.f47181d
            float r11 = r11 - r5
        L89:
            float r4 = r4 - r11
            goto L90
        L8b:
            float r11 = r11.f47181d
            float r11 = r11 - r5
            float r11 = r11 / r8
            goto L89
        L90:
            float r11 = r10.f47178a
            float r10 = r10.f47179b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p314u4.h.o(u4.g$b, u4.g$b, u4.e):android.graphics.Matrix");
    }

    private void o0(p314u4.g.C3201d c3201d) {
        y("Circle render", new Object[0]);
        p314u4.g.C3212p c3212p = c3201d.f47190q;
        if (c3212p == null || c3212p.j()) {
            return;
        }
        W0(this.f47271d, c3201d);
        if (A() && Y0()) {
            Matrix matrix = c3201d.f47224n;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            Path pathY = Y(c3201d);
            U0(c3201d);
            r(c3201d);
            p(c3201d);
            boolean zM0 = m0();
            if (this.f47271d.f47308b) {
                B(c3201d, pathY);
            }
            if (this.f47271d.f47309c) {
                C(pathY);
            }
            if (zM0) {
                j0(c3201d);
            }
        }
    }

    private void p(u4.g.K k10) {
        q(k10, k10.f47147h);
    }

    private void p0(p314u4.g.C3205i c3205i) {
        y("Ellipse render", new Object[0]);
        p314u4.g.C3212p c3212p = c3205i.f47213q;
        if (c3212p == null || c3205i.f47214r == null || c3212p.j() || c3205i.f47214r.j()) {
            return;
        }
        W0(this.f47271d, c3205i);
        if (A() && Y0()) {
            Matrix matrix = c3205i.f47224n;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            Path pathZ = Z(c3205i);
            U0(c3205i);
            r(c3205i);
            p(c3205i);
            boolean zM0 = m0();
            if (this.f47271d.f47308b) {
                B(c3205i, pathZ);
            }
            if (this.f47271d.f47309c) {
                C(pathZ);
            }
            if (zM0) {
                j0(c3205i);
            }
        }
    }

    private void q(u4.g.K k10, p314u4.g.C3199b c3199b) {
        Path pathJ;
        if (this.f47271d.f47307a.f47080X == null || (pathJ = j(k10, c3199b)) == null) {
            return;
        }
        this.f47268a.clipPath(pathJ);
    }

    private void q0(p314u4.g.C3209m c3209m) {
        y("Group render", new Object[0]);
        W0(this.f47271d, c3209m);
        if (A()) {
            Matrix matrix = c3209m.f47225o;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            p(c3209m);
            boolean zM0 = m0();
            F0(c3209m, true);
            if (zM0) {
                j0(c3209m);
            }
            U0(c3209m);
        }
    }

    private void r(u4.g.K k10) {
        u4.g.O o10 = this.f47271d.f47307a.f47090u;
        if (o10 instanceof p314u4.g.C3217u) {
            z(true, k10.f47147h, (p314u4.g.C3217u) o10);
        }
        u4.g.O o11 = this.f47271d.f47307a.f47093x;
        if (o11 instanceof p314u4.g.C3217u) {
            z(false, k10.f47147h, (p314u4.g.C3217u) o11);
        }
    }

    private void r0(p314u4.g.C3211o c3211o) {
        p314u4.g.C3212p c3212p;
        String str;
        y("Image render", new Object[0]);
        p314u4.g.C3212p c3212p2 = c3211o.f47229s;
        if (c3212p2 == null || c3212p2.j() || (c3212p = c3211o.f47230t) == null || c3212p.j() || (str = c3211o.f47226p) == null) {
            return;
        }
        p314u4.e eVar = c3211o.f47159o;
        if (eVar == null) {
            eVar = p314u4.e.f47014e;
        }
        Bitmap bitmapS = s(str);
        if (bitmapS == null) {
            p314u4.g.k();
            return;
        }
        p314u4.g.C3199b c3199b = new p314u4.g.C3199b(0.0f, 0.0f, bitmapS.getWidth(), bitmapS.getHeight());
        W0(this.f47271d, c3211o);
        if (A() && Y0()) {
            Matrix matrix = c3211o.f47231u;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            p314u4.g.C3212p c3212p3 = c3211o.f47227q;
            float fG = c3212p3 != null ? c3212p3.g(this) : 0.0f;
            p314u4.g.C3212p c3212p4 = c3211o.f47228r;
            this.f47271d.f47312f = new p314u4.g.C3199b(fG, c3212p4 != null ? c3212p4.h(this) : 0.0f, c3211o.f47229s.g(this), c3211o.f47230t.g(this));
            if (!this.f47271d.f47307a.f47071O.booleanValue()) {
                p314u4.g.C3199b c3199b2 = this.f47271d.f47312f;
                O0(c3199b2.f47178a, c3199b2.f47179b, c3199b2.f47180c, c3199b2.f47181d);
            }
            c3211o.f47147h = this.f47271d.f47312f;
            U0(c3211o);
            p(c3211o);
            boolean zM0 = m0();
            X0();
            this.f47268a.save();
            this.f47268a.concat(o(this.f47271d.f47312f, c3199b, eVar));
            this.f47268a.drawBitmap(bitmapS, 0.0f, 0.0f, new Paint(this.f47271d.f47307a.f47088f0 != u4.g.E.e.optimizeSpeed ? 2 : 0));
            this.f47268a.restore();
            if (zM0) {
                j0(c3211o);
            }
        }
    }

    private Bitmap s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e10) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e10);
            return null;
        }
    }

    private void s0(p314u4.g.C3213q c3213q) {
        y("Line render", new Object[0]);
        W0(this.f47271d, c3213q);
        if (A() && Y0() && this.f47271d.f47309c) {
            Matrix matrix = c3213q.f47224n;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            Path pathA0 = a0(c3213q);
            U0(c3213q);
            r(c3213q);
            p(c3213q);
            boolean zM0 = m0();
            C(pathA0);
            I0(c3213q);
            if (zM0) {
                j0(c3213q);
            }
        }
    }

    private Typeface t(String str, Integer num, u4.g.E.b bVar) {
        int i10;
        boolean z10 = bVar == u4.g.E.b.Italic;
        if (num.intValue() > 500) {
            i10 = z10 ? 3 : 1;
        } else {
            i10 = z10 ? 2 : 0;
        }
        str.hashCode();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i10);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "serif":
                return Typeface.create(Typeface.SERIF, i10);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            default:
                return null;
        }
    }

    private void t0(p314u4.g.C3218v c3218v) {
        y("Path render", new Object[0]);
        if (c3218v.f47252o == null) {
            return;
        }
        W0(this.f47271d, c3218v);
        if (A() && Y0()) {
            C0546h c0546h = this.f47271d;
            if (c0546h.f47309c || c0546h.f47308b) {
                Matrix matrix = c3218v.f47224n;
                if (matrix != null) {
                    this.f47268a.concat(matrix);
                }
                Path pathF = new d(c3218v.f47252o).f();
                if (c3218v.f47147h == null) {
                    c3218v.f47147h = m(pathF);
                }
                U0(c3218v);
                r(c3218v);
                p(c3218v);
                boolean zM0 = m0();
                if (this.f47271d.f47308b) {
                    pathF.setFillType(U());
                    B(c3218v, pathF);
                }
                if (this.f47271d.f47309c) {
                    C(pathF);
                }
                I0(c3218v);
                if (zM0) {
                    j0(c3218v);
                }
            }
        }
    }

    private void u(u4.g.N n10) {
        Boolean bool;
        if ((n10 instanceof u4.g.L) && (bool = ((u4.g.L) n10).f47149d) != null) {
            this.f47271d.f47314h = bool.booleanValue();
        }
    }

    private void u0(p314u4.g.C3222z c3222z) {
        y("PolyLine render", new Object[0]);
        W0(this.f47271d, c3222z);
        if (A() && Y0()) {
            C0546h c0546h = this.f47271d;
            if (c0546h.f47309c || c0546h.f47308b) {
                Matrix matrix = c3222z.f47224n;
                if (matrix != null) {
                    this.f47268a.concat(matrix);
                }
                if (c3222z.f47266o.length < 2) {
                    return;
                }
                Path pathB0 = b0(c3222z);
                U0(c3222z);
                pathB0.setFillType(U());
                r(c3222z);
                p(c3222z);
                boolean zM0 = m0();
                if (this.f47271d.f47308b) {
                    B(c3222z, pathB0);
                }
                if (this.f47271d.f47309c) {
                    C(pathB0);
                }
                I0(c3222z);
                if (zM0) {
                    j0(c3222z);
                }
            }
        }
    }

    private static double v(double d10) {
        if (d10 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d10 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d10);
    }

    private void v0(u4.g.A a10) {
        y("Polygon render", new Object[0]);
        W0(this.f47271d, a10);
        if (A() && Y0()) {
            C0546h c0546h = this.f47271d;
            if (c0546h.f47309c || c0546h.f47308b) {
                Matrix matrix = a10.f47224n;
                if (matrix != null) {
                    this.f47268a.concat(matrix);
                }
                if (a10.f47266o.length < 2) {
                    return;
                }
                Path pathB0 = b0(a10);
                U0(a10);
                r(a10);
                p(a10);
                boolean zM0 = m0();
                if (this.f47271d.f47308b) {
                    B(a10, pathB0);
                }
                if (this.f47271d.f47309c) {
                    C(pathB0);
                }
                I0(a10);
                if (zM0) {
                    j0(a10);
                }
            }
        }
    }

    private static int w(float f10) {
        int i10 = (int) (f10 * 256.0f);
        if (i10 < 0) {
            return 0;
        }
        if (i10 > 255) {
            return 255;
        }
        return i10;
    }

    private void w0(u4.g.B b10) {
        y("Rect render", new Object[0]);
        p314u4.g.C3212p c3212p = b10.f47052q;
        if (c3212p == null || b10.f47053r == null || c3212p.j() || b10.f47053r.j()) {
            return;
        }
        W0(this.f47271d, b10);
        if (A() && Y0()) {
            Matrix matrix = b10.f47224n;
            if (matrix != null) {
                this.f47268a.concat(matrix);
            }
            Path pathC0 = c0(b10);
            U0(b10);
            r(b10);
            p(b10);
            boolean zM0 = m0();
            if (this.f47271d.f47308b) {
                B(b10, pathC0);
            }
            if (this.f47271d.f47309c) {
                C(pathC0);
            }
            if (zM0) {
                j0(b10);
            }
        }
    }

    private static int x(int i10, float f10) {
        int i11 = 255;
        int iRound = Math.round(((i10 >> 24) & 255) * f10);
        if (iRound < 0) {
            i11 = 0;
        } else if (iRound <= 255) {
            i11 = iRound;
        }
        return (i10 & 16777215) | (i11 << 24);
    }

    private void x0(u4.g.F f10) {
        z0(f10, f0(f10.f47131q, f10.f47132r, f10.f47133s, f10.f47134t), f10.f47165p, f10.f47159o);
    }

    private void y0(u4.g.F f10, p314u4.g.C3199b c3199b) {
        z0(f10, c3199b, f10.f47165p, f10.f47159o);
    }

    private void z(boolean z10, p314u4.g.C3199b c3199b, p314u4.g.C3217u c3217u) {
        u4.g.N nP = this.f47270c.p(c3217u.f47250q);
        if (nP == null) {
            F("%s reference '%s' not found", z10 ? "Fill" : "Stroke", c3217u.f47250q);
            u4.g.O o10 = c3217u.f47251u;
            if (o10 != null) {
                P0(this.f47271d, z10, o10);
                return;
            } else if (z10) {
                this.f47271d.f47308b = false;
                return;
            } else {
                this.f47271d.f47309c = false;
                return;
            }
        }
        if (nP instanceof u4.g.M) {
            X(z10, c3199b, (u4.g.M) nP);
        } else if (nP instanceof u4.g.Q) {
            e0(z10, c3199b, (u4.g.Q) nP);
        } else if (nP instanceof u4.g.C) {
            Q0(z10, (u4.g.C) nP);
        }
    }

    private void z0(u4.g.F f10, p314u4.g.C3199b c3199b, p314u4.g.C3199b c3199b2, p314u4.e eVar) {
        y("Svg render", new Object[0]);
        if (c3199b.f47180c == 0.0f || c3199b.f47181d == 0.0f) {
            return;
        }
        if (eVar == null && (eVar = f10.f47159o) == null) {
            eVar = p314u4.e.f47014e;
        }
        W0(this.f47271d, f10);
        if (A()) {
            C0546h c0546h = this.f47271d;
            c0546h.f47312f = c3199b;
            if (!c0546h.f47307a.f47071O.booleanValue()) {
                p314u4.g.C3199b c3199b3 = this.f47271d.f47312f;
                O0(c3199b3.f47178a, c3199b3.f47179b, c3199b3.f47180c, c3199b3.f47181d);
            }
            q(f10, this.f47271d.f47312f);
            if (c3199b2 != null) {
                this.f47268a.concat(o(this.f47271d.f47312f, c3199b2, eVar));
                this.f47271d.f47313g = f10.f47165p;
            } else {
                Canvas canvas = this.f47268a;
                p314u4.g.C3199b c3199b4 = this.f47271d.f47312f;
                canvas.translate(c3199b4.f47178a, c3199b4.f47179b);
            }
            boolean zM0 = m0();
            X0();
            F0(f10, true);
            if (zM0) {
                j0(f10);
            }
            U0(f10);
        }
    }

    void G0(p314u4.g gVar, p314u4.f fVar) {
        p314u4.g.C3199b c3199b;
        p314u4.e eVar;
        if (fVar == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f47270c = gVar;
        u4.g.F fM = gVar.m();
        if (fM == null) {
            Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (fVar.e()) {
            u4.g.L lI = this.f47270c.i(fVar.f47041e);
            if (lI == null || !(lI instanceof u4.g.f0)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", fVar.f47041e));
                return;
            }
            u4.g.f0 f0Var = (u4.g.f0) lI;
            c3199b = f0Var.f47165p;
            if (c3199b == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", fVar.f47041e));
                return;
            }
            eVar = f0Var.f47159o;
        } else {
            c3199b = fVar.f() ? fVar.f47040d : fM.f47165p;
            eVar = fVar.c() ? fVar.f47038b : fM.f47159o;
        }
        if (fVar.b()) {
            gVar.a(fVar.f47037a);
        }
        if (fVar.d()) {
            u4.b.q qVar = new u4.b.q();
            this.f47275h = qVar;
            qVar.f46996a = gVar.i(fVar.f47039c);
        }
        N0();
        u(fM);
        S0();
        p314u4.g.C3199b c3199b2 = new p314u4.g.C3199b(fVar.f47042f);
        p314u4.g.C3212p c3212p = fM.f47133s;
        if (c3212p != null) {
            c3199b2.f47180c = c3212p.f(this, c3199b2.f47180c);
        }
        p314u4.g.C3212p c3212p2 = fM.f47134t;
        if (c3212p2 != null) {
            c3199b2.f47181d = c3212p2.f(this, c3199b2.f47181d);
        }
        z0(fM, c3199b2, c3199b, eVar);
        R0();
        if (fVar.b()) {
            gVar.b();
        }
    }

    float Q() {
        return this.f47271d.f47310d.getTextSize();
    }

    float R() {
        return this.f47271d.f47310d.getTextSize() / 2.0f;
    }

    p314u4.g.C3199b S() {
        C0546h c0546h = this.f47271d;
        p314u4.g.C3199b c3199b = c0546h.f47313g;
        return c3199b != null ? c3199b : c0546h.f47312f;
    }

    float T() {
        return this.f47269b;
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class k extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f47321b;

        private k() {
            super(h.this, null);
            this.f47321b = 0.0f;
        }

        @Override // u4.h.j
        public void b(String str) {
            this.f47321b += h.this.f47271d.f47310d.measureText(str);
        }

        /* synthetic */ k(h hVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: u4.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class C0546h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        u4.g.E f47307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f47308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f47309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f47310d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f47311e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        p314u4.g.C3199b f47312f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p314u4.g.C3199b f47313g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f47314h;

        C0546h() {
            Paint paint = new Paint();
            this.f47310d = paint;
            paint.setFlags(193);
            this.f47310d.setHinting(0);
            this.f47310d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f47310d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f47311e = paint3;
            paint3.setFlags(193);
            this.f47311e.setHinting(0);
            this.f47311e.setStyle(Paint.Style.STROKE);
            this.f47311e.setTypeface(typeface);
            this.f47307a = u4.g.E.a();
        }

        C0546h(C0546h c0546h) {
            this.f47308b = c0546h.f47308b;
            this.f47309c = c0546h.f47309c;
            this.f47310d = new Paint(c0546h.f47310d);
            this.f47311e = new Paint(c0546h.f47311e);
            p314u4.g.C3199b c3199b = c0546h.f47312f;
            if (c3199b != null) {
                this.f47312f = new p314u4.g.C3199b(c3199b);
            }
            p314u4.g.C3199b c3199b2 = c0546h.f47313g;
            if (c3199b2 != null) {
                this.f47313g = new p314u4.g.C3199b(c3199b2);
            }
            this.f47314h = c0546h.f47314h;
            try {
                this.f47307a = (u4.g.E) c0546h.f47307a.clone();
            } catch (CloneNotSupportedException e10) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e10);
                this.f47307a = u4.g.E.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(String str, Object... objArr) {
    }
}
