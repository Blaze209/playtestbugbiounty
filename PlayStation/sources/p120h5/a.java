package p120h5;

import L4.k;
import V5.b;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import p105g5.C2343f;
import p105g5.C2344g;
import p105g5.C2345h;
import p105g5.InterfaceC2340c;
import p105g5.p;
import p105g5.r;
import p150j5.c;

/* JADX INFO: compiled from: GenericDraweeHierarchy.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f35485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f35486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f35487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f35488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2343f f35489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C2344g f35490f;

    a(b bVar) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f35485a = colorDrawable;
        if (b.d()) {
            b.a("GenericDraweeHierarchy()");
        }
        this.f35486b = bVar.o();
        this.f35487c = bVar.r();
        C2344g c2344g = new C2344g(colorDrawable);
        this.f35490f = c2344g;
        int i10 = 1;
        int size = bVar.i() != null ? bVar.i().size() : 1;
        int i11 = (size == 0 ? 1 : size) + (bVar.l() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i11 + 6];
        drawableArr[0] = h(bVar.e(), null);
        drawableArr[1] = h(bVar.j(), bVar.k());
        drawableArr[2] = g(c2344g, bVar.d(), bVar.c(), bVar.b());
        drawableArr[3] = h(bVar.m(), bVar.n());
        drawableArr[4] = h(bVar.p(), bVar.q());
        drawableArr[5] = h(bVar.g(), bVar.h());
        if (i11 > 0) {
            if (bVar.i() != null) {
                Iterator<Drawable> it = bVar.i().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    drawableArr[i10 + 6] = h(it.next(), null);
                    i10++;
                }
            }
            if (bVar.l() != null) {
                drawableArr[i10 + 6] = h(bVar.l(), null);
            }
        }
        C2343f c2343f = new C2343f(drawableArr, false, 2);
        this.f35489e = c2343f;
        c2343f.u(bVar.f());
        c cVar = new c(e.e(c2343f, this.f35487c));
        this.f35488d = cVar;
        cVar.mutate();
        s();
        if (b.d()) {
            b.b();
        }
    }

    private Drawable g(Drawable drawable, r rVar, PointF pointF, ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return e.g(drawable, rVar, pointF);
    }

    private Drawable h(Drawable drawable, r rVar) {
        return e.f(e.d(drawable, this.f35487c, this.f35486b), rVar);
    }

    private void i(int i10) {
        if (i10 >= 0) {
            this.f35489e.l(i10);
        }
    }

    private void j() {
        k(1);
        k(2);
        k(3);
        k(4);
        k(5);
    }

    private void k(int i10) {
        if (i10 >= 0) {
            this.f35489e.m(i10);
        }
    }

    private InterfaceC2340c n(int i10) {
        InterfaceC2340c interfaceC2340cC = this.f35489e.c(i10);
        if (interfaceC2340cC.s() instanceof C2345h) {
            interfaceC2340cC = (C2345h) interfaceC2340cC.s();
        }
        return interfaceC2340cC.s() instanceof p ? (p) interfaceC2340cC.s() : interfaceC2340cC;
    }

    private p p(int i10) {
        InterfaceC2340c interfaceC2340cN = n(i10);
        return interfaceC2340cN instanceof p ? (p) interfaceC2340cN : e.k(interfaceC2340cN, r.f34033a);
    }

    private boolean q(int i10) {
        return n(i10) instanceof p;
    }

    private void r() {
        this.f35490f.a(this.f35485a);
    }

    private void s() {
        C2343f c2343f = this.f35489e;
        if (c2343f != null) {
            c2343f.f();
            this.f35489e.k();
            j();
            i(1);
            this.f35489e.o();
            this.f35489e.i();
        }
    }

    private void u(int i10, Drawable drawable) {
        if (drawable == null) {
            this.f35489e.e(i10, null);
        } else {
            n(i10).a(e.d(drawable, this.f35487c, this.f35486b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x(float f10) {
        Drawable drawableB = this.f35489e.b(3);
        if (drawableB == 0) {
            return;
        }
        if (f10 >= 0.999f) {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).stop();
            }
            k(3);
        } else {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).start();
            }
            i(3);
        }
        drawableB.setLevel(Math.round(f10 * 10000.0f));
    }

    @Override // p150j5.c
    public void a(Drawable drawable) {
        this.f35488d.x(drawable);
    }

    @Override // p150j5.c
    public void b(Throwable th) {
        this.f35489e.f();
        j();
        if (this.f35489e.b(4) != null) {
            i(4);
        } else {
            i(1);
        }
        this.f35489e.i();
    }

    @Override // p150j5.c
    public void c(Throwable th) {
        this.f35489e.f();
        j();
        if (this.f35489e.b(5) != null) {
            i(5);
        } else {
            i(1);
        }
        this.f35489e.i();
    }

    @Override // p150j5.c
    public void d(float f10, boolean z10) {
        if (this.f35489e.b(3) == null) {
            return;
        }
        this.f35489e.f();
        x(f10);
        if (z10) {
            this.f35489e.o();
        }
        this.f35489e.i();
    }

    @Override // p150j5.b
    public Drawable e() {
        return this.f35488d;
    }

    @Override // p150j5.c
    public void f(Drawable drawable, float f10, boolean z10) {
        Drawable drawableD = e.d(drawable, this.f35487c, this.f35486b);
        drawableD.mutate();
        this.f35490f.a(drawableD);
        this.f35489e.f();
        j();
        i(2);
        x(f10);
        if (z10) {
            this.f35489e.o();
        }
        this.f35489e.i();
    }

    @Override // p150j5.b
    public Rect getBounds() {
        return this.f35488d.getBounds();
    }

    public PointF l() {
        if (q(2)) {
            return p(2).getMFocusPoint();
        }
        return null;
    }

    public r m() {
        if (q(2)) {
            return p(2).getMScaleType();
        }
        return null;
    }

    public d o() {
        return this.f35487c;
    }

    @Override // p150j5.c
    public void reset() {
        r();
        s();
    }

    public void t(r rVar) {
        k.g(rVar);
        p(2).C(rVar);
    }

    public void v(int i10) {
        this.f35489e.u(i10);
    }

    public void w(Drawable drawable, r rVar) {
        u(1, drawable);
        p(1).C(rVar);
    }

    public void y(Drawable drawable) {
        u(3, drawable);
    }

    public void z(d dVar) {
        this.f35487c = dVar;
        e.j(this.f35488d, dVar);
        for (int i10 = 0; i10 < this.f35489e.d(); i10++) {
            e.i(n(i10), this.f35487c, this.f35486b);
        }
    }
}
