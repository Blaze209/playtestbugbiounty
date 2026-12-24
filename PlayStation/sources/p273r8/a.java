package p273r8;

import G8.c;
import G8.d;
import J8.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.C1382f0;
import com.google.android.material.internal.o;
import com.google.android.material.internal.r;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p243p8.b;
import p243p8.f;
import p243p8.j;
import p243p8.k;

/* JADX INFO: compiled from: BadgeDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Drawable implements o.b {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final int f45703G = k.f42750q;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final int f45704H = b.f42503c;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f45705A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f45706B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f45707C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f45708D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private WeakReference<View> f45709E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private WeakReference<FrameLayout> f45710F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference<Context> f45711q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f45712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final o f45713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Rect f45714w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b f45715x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f45716y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f45717z;

    /* JADX INFO: renamed from: r8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadgeDrawable.java */
    class RunnableC0507a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f45718q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ FrameLayout f45719u;

        RunnableC0507a(View view, FrameLayout frameLayout) {
            this.f45718q = view;
            this.f45719u = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.Z(this.f45718q, this.f45719u);
        }
    }

    private a(Context context, int i10, int i11, int i12, b.a aVar) {
        this.f45711q = new WeakReference<>(context);
        r.c(context);
        this.f45714w = new Rect();
        o oVar = new o(this);
        this.f45713v = oVar;
        oVar.g().setTextAlign(Paint.Align.CENTER);
        b bVar = new b(context, i10, i11, i12, aVar);
        this.f45715x = bVar;
        this.f45712u = new g(J8.k.b(context, C() ? bVar.o() : bVar.k(), C() ? bVar.n() : bVar.j()).m());
        R();
    }

    private int A() {
        int iT = C() ? this.f45715x.t() : this.f45715x.u();
        if (this.f45715x.f45731k == 1) {
            iT += C() ? this.f45715x.f45730j : this.f45715x.f45729i;
        }
        return iT + this.f45715x.d();
    }

    private int B() {
        int iE = this.f45715x.E();
        if (C()) {
            iE = this.f45715x.D();
            Context context = this.f45711q.get();
            if (context != null) {
                iE = p258q8.a.c(iE, iE - this.f45715x.v(), p258q8.a.b(0.0f, 1.0f, 0.3f, 1.0f, c.f(context) - 1.0f));
            }
        }
        if (this.f45715x.f45731k == 0) {
            iE -= Math.round(this.f45708D);
        }
        return iE + this.f45715x.e();
    }

    private boolean C() {
        return E() || D();
    }

    private boolean F() {
        FrameLayout frameLayoutL = l();
        return frameLayoutL != null && frameLayoutL.getId() == f.f42675v;
    }

    private void G() {
        this.f45713v.g().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void H() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f45715x.g());
        if (this.f45712u.v() != colorStateListValueOf) {
            this.f45712u.Z(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void I() {
        this.f45713v.l(true);
        K();
        a0();
        invalidateSelf();
    }

    private void J() {
        WeakReference<View> weakReference = this.f45709E;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.f45709E.get();
        WeakReference<FrameLayout> weakReference2 = this.f45710F;
        Z(view, weakReference2 != null ? weakReference2.get() : null);
    }

    private void K() {
        Context context = this.f45711q.get();
        if (context == null) {
            return;
        }
        this.f45712u.setShapeAppearanceModel(J8.k.b(context, C() ? this.f45715x.o() : this.f45715x.k(), C() ? this.f45715x.n() : this.f45715x.j()).m());
        invalidateSelf();
    }

    private void L() {
        d dVar;
        Context context = this.f45711q.get();
        if (context == null || this.f45713v.e() == (dVar = new d(context, this.f45715x.C()))) {
            return;
        }
        this.f45713v.k(dVar, context);
        M();
        a0();
        invalidateSelf();
    }

    private void M() {
        this.f45713v.g().setColor(this.f45715x.l());
        invalidateSelf();
    }

    private void N() {
        b0();
        this.f45713v.l(true);
        a0();
        invalidateSelf();
    }

    private void O() {
        if (E()) {
            return;
        }
        I();
    }

    private void P() {
        I();
    }

    private void Q() {
        boolean zI = this.f45715x.I();
        setVisible(zI, false);
        if (!c.f45762a || l() == null || zI) {
            return;
        }
        ((ViewGroup) l().getParent()).invalidate();
    }

    private void R() {
        K();
        L();
        N();
        I();
        G();
        H();
        M();
        J();
        a0();
        Q();
    }

    private void X(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != f.f42675v) {
            WeakReference<FrameLayout> weakReference = this.f45710F;
            if (weakReference == null || weakReference.get() != viewGroup) {
                Y(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(f.f42675v);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f45710F = new WeakReference<>(frameLayout);
                frameLayout.post(new RunnableC0507a(view, frameLayout));
            }
        }
    }

    private static void Y(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void a0() {
        Context context = this.f45711q.get();
        WeakReference<View> weakReference = this.f45709E;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f45714w);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f45710F;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || c.f45762a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        c(rect2, view);
        c.f(this.f45714w, this.f45716y, this.f45717z, this.f45707C, this.f45708D);
        float f10 = this.f45706B;
        if (f10 != -1.0f) {
            this.f45712u.W(f10);
        }
        if (rect.equals(this.f45714w)) {
            return;
        }
        this.f45712u.setBounds(this.f45714w);
    }

    private void b(View view) {
        float y10;
        float x10;
        View viewL = l();
        if (viewL == null) {
            if (!(view.getParent() instanceof View)) {
                return;
            }
            float y11 = view.getY();
            x10 = view.getX();
            viewL = (View) view.getParent();
            y10 = y11;
        } else if (!F()) {
            y10 = 0.0f;
            x10 = 0.0f;
        } else {
            if (!(viewL.getParent() instanceof View)) {
                return;
            }
            y10 = viewL.getY();
            x10 = viewL.getX();
            viewL = (View) viewL.getParent();
        }
        float fZ = z(viewL, y10);
        float fO = o(viewL, x10);
        float fJ = j(viewL, y10);
        float fU = u(viewL, x10);
        if (fZ < 0.0f) {
            this.f45717z += Math.abs(fZ);
        }
        if (fO < 0.0f) {
            this.f45716y += Math.abs(fO);
        }
        if (fJ > 0.0f) {
            this.f45717z -= Math.abs(fJ);
        }
        if (fU > 0.0f) {
            this.f45716y -= Math.abs(fU);
        }
    }

    private void b0() {
        if (p() != -2) {
            this.f45705A = ((int) Math.pow(10.0d, ((double) p()) - 1.0d)) - 1;
        } else {
            this.f45705A = q();
        }
    }

    private void c(Rect rect, View view) {
        float f10 = C() ? this.f45715x.f45724d : this.f45715x.f45723c;
        this.f45706B = f10;
        if (f10 != -1.0f) {
            this.f45707C = f10;
            this.f45708D = f10;
        } else {
            this.f45707C = Math.round((C() ? this.f45715x.f45727g : this.f45715x.f45725e) / 2.0f);
            this.f45708D = Math.round((C() ? this.f45715x.f45728h : this.f45715x.f45726f) / 2.0f);
        }
        if (C()) {
            String strI = i();
            this.f45707C = Math.max(this.f45707C, (this.f45713v.h(strI) / 2.0f) + this.f45715x.i());
            float fMax = Math.max(this.f45708D, (this.f45713v.f(strI) / 2.0f) + this.f45715x.m());
            this.f45708D = fMax;
            this.f45707C = Math.max(this.f45707C, fMax);
        }
        int iB = B();
        int iH = this.f45715x.h();
        if (iH == 8388691 || iH == 8388693) {
            this.f45717z = rect.bottom - iB;
        } else {
            this.f45717z = rect.top + iB;
        }
        int iA = A();
        int iH2 = this.f45715x.h();
        if (iH2 == 8388659 || iH2 == 8388691) {
            this.f45716y = C1382f0.z(view) == 0 ? (rect.left - this.f45707C) + iA : (rect.right + this.f45707C) - iA;
        } else {
            this.f45716y = C1382f0.z(view) == 0 ? (rect.right + this.f45707C) - iA : (rect.left - this.f45707C) + iA;
        }
        if (this.f45715x.H()) {
            b(view);
        }
    }

    public static a f(Context context) {
        return new a(context, 0, f45704H, f45703G, null);
    }

    static a g(Context context, b.a aVar) {
        return new a(context, 0, f45704H, f45703G, aVar);
    }

    private void h(Canvas canvas) {
        String strI = i();
        if (strI != null) {
            Rect rect = new Rect();
            this.f45713v.g().getTextBounds(strI, 0, strI.length(), rect);
            float fExactCenterY = this.f45717z - rect.exactCenterY();
            canvas.drawText(strI, this.f45716y, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.f45713v.g());
        }
    }

    private String i() {
        if (E()) {
            return x();
        }
        if (D()) {
            return s();
        }
        return null;
    }

    private float j(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f45717z + this.f45708D) - (((View) view.getParent()).getHeight() - view.getY())) + f10;
    }

    private CharSequence m() {
        return this.f45715x.r();
    }

    private float o(View view, float f10) {
        return (this.f45716y - this.f45707C) + view.getX() + f10;
    }

    private String s() {
        if (this.f45705A == -2 || r() <= this.f45705A) {
            return NumberFormat.getInstance(this.f45715x.z()).format(r());
        }
        Context context = this.f45711q.get();
        return context == null ? "" : String.format(this.f45715x.z(), context.getString(j.f42720p), Integer.valueOf(this.f45705A), "+");
    }

    private String t() {
        Context context;
        if (this.f45715x.s() == 0 || (context = this.f45711q.get()) == null) {
            return null;
        }
        return (this.f45705A == -2 || r() <= this.f45705A) ? context.getResources().getQuantityString(this.f45715x.s(), r(), Integer.valueOf(r())) : context.getString(this.f45715x.p(), Integer.valueOf(this.f45705A));
    }

    private float u(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.f45716y + this.f45707C) - (((View) view.getParent()).getWidth() - view.getX())) + f10;
    }

    private String x() {
        String strW = w();
        int iP = p();
        if (iP == -2 || strW == null || strW.length() <= iP) {
            return strW;
        }
        Context context = this.f45711q.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(j.f42713i), strW.substring(0, iP - 1), "…");
    }

    private CharSequence y() {
        CharSequence charSequenceQ = this.f45715x.q();
        return charSequenceQ != null ? charSequenceQ : w();
    }

    private float z(View view, float f10) {
        return (this.f45717z - this.f45708D) + view.getY() + f10;
    }

    public boolean D() {
        return !this.f45715x.G() && this.f45715x.F();
    }

    public boolean E() {
        return this.f45715x.G();
    }

    public void S(int i10) {
        this.f45715x.L(i10);
        H();
    }

    public void T(int i10) {
        if (this.f45713v.g().getColor() != i10) {
            this.f45715x.M(i10);
            M();
        }
    }

    public void U(int i10) {
        int iMax = Math.max(0, i10);
        if (this.f45715x.y() != iMax) {
            this.f45715x.N(iMax);
            O();
        }
    }

    public void V(String str) {
        if (TextUtils.equals(this.f45715x.B(), str)) {
            return;
        }
        this.f45715x.O(str);
        P();
    }

    public void W(boolean z10) {
        this.f45715x.P(z10);
        Q();
    }

    public void Z(View view, FrameLayout frameLayout) {
        this.f45709E = new WeakReference<>(view);
        boolean z10 = c.f45762a;
        if (z10 && frameLayout == null) {
            X(view);
        } else {
            this.f45710F = new WeakReference<>(frameLayout);
        }
        if (!z10) {
            Y(view);
        }
        a0();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.o.b
    public void a() {
        invalidateSelf();
    }

    public void d() {
        if (this.f45715x.F()) {
            this.f45715x.a();
            O();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f45712u.draw(canvas);
        if (C()) {
            h(canvas);
        }
    }

    public void e() {
        if (this.f45715x.G()) {
            this.f45715x.b();
            P();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f45715x.f();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f45714w.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f45714w.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public CharSequence k() {
        if (!isVisible()) {
            return null;
        }
        if (E()) {
            return y();
        }
        return D() ? t() : m();
    }

    public FrameLayout l() {
        WeakReference<FrameLayout> weakReference = this.f45710F;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int n() {
        return this.f45715x.u();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.o.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public int p() {
        return this.f45715x.w();
    }

    public int q() {
        return this.f45715x.x();
    }

    public int r() {
        if (this.f45715x.F()) {
            return this.f45715x.y();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f45715x.K(i10);
        G();
    }

    b.a v() {
        return this.f45715x.A();
    }

    public String w() {
        return this.f45715x.B();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
