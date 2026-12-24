package p165k5;

import L4.i;
import L4.k;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import p041c5.c;
import p105g5.G;
import p105g5.H;
import p150j5.a;
import p150j5.b;

/* JADX INFO: compiled from: DraweeHolder.java */
/* JADX INFO: loaded from: classes.dex */
public class b<DH extends p150j5.b> implements H {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DH f38104w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38101q = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f38102u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f38103v = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f38105x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final c f38106y = c.a();

    public b(DH dh) {
        if (dh != null) {
            p(dh);
        }
    }

    private void a() {
        if (this.f38101q) {
            return;
        }
        this.f38106y.b(c.a.ON_ATTACH_CONTROLLER);
        this.f38101q = true;
        a aVar = this.f38105x;
        if (aVar == null || aVar.b() == null) {
            return;
        }
        this.f38105x.e();
    }

    private void b() {
        if (this.f38102u && this.f38103v) {
            a();
        } else {
            e();
        }
    }

    public static <DH extends p150j5.b> b<DH> d(DH dh, Context context) {
        b<DH> bVar = new b<>(dh);
        bVar.m(context);
        return bVar;
    }

    private void e() {
        if (this.f38101q) {
            this.f38106y.b(c.a.ON_DETACH_CONTROLLER);
            this.f38101q = false;
            if (i()) {
                this.f38105x.a();
            }
        }
    }

    private void q(H h10) {
        Object objH = h();
        if (objH instanceof G) {
            ((G) objH).d(h10);
        }
    }

    @Override // p105g5.H
    public void c(boolean z10) {
        if (this.f38103v == z10) {
            return;
        }
        this.f38106y.b(z10 ? c.a.ON_DRAWABLE_SHOW : c.a.ON_DRAWABLE_HIDE);
        this.f38103v = z10;
        b();
    }

    public a f() {
        return this.f38105x;
    }

    public DH g() {
        return (DH) k.g(this.f38104w);
    }

    public Drawable h() {
        DH dh = this.f38104w;
        if (dh == null) {
            return null;
        }
        return dh.e();
    }

    public boolean i() {
        a aVar = this.f38105x;
        return aVar != null && aVar.b() == this.f38104w;
    }

    public void j() {
        this.f38106y.b(c.a.ON_HOLDER_ATTACH);
        this.f38102u = true;
        b();
    }

    public void k() {
        this.f38106y.b(c.a.ON_HOLDER_DETACH);
        this.f38102u = false;
        b();
    }

    public boolean l(MotionEvent motionEvent) {
        if (i()) {
            return this.f38105x.c(motionEvent);
        }
        return false;
    }

    public void n() {
        o(null);
    }

    public void o(a aVar) {
        boolean z10 = this.f38101q;
        if (z10) {
            e();
        }
        if (i()) {
            this.f38106y.b(c.a.ON_CLEAR_OLD_CONTROLLER);
            this.f38105x.f(null);
        }
        this.f38105x = aVar;
        if (aVar != null) {
            this.f38106y.b(c.a.ON_SET_CONTROLLER);
            this.f38105x.f(this.f38104w);
        } else {
            this.f38106y.b(c.a.ON_CLEAR_CONTROLLER);
        }
        if (z10) {
            a();
        }
    }

    @Override // p105g5.H
    public void onDraw() {
        if (this.f38101q) {
            return;
        }
        M4.a.H(c.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f38105x)), toString());
        this.f38102u = true;
        this.f38103v = true;
        b();
    }

    public void p(DH dh) {
        this.f38106y.b(c.a.ON_SET_HIERARCHY);
        boolean zI = i();
        q(null);
        DH dh2 = (DH) k.g(dh);
        this.f38104w = dh2;
        Drawable drawableE = dh2.e();
        c(drawableE == null || drawableE.isVisible());
        q(this);
        if (zI) {
            this.f38105x.f(dh);
        }
    }

    public String toString() {
        return i.b(this).c("controllerAttached", this.f38101q).c("holderAttached", this.f38102u).c("drawableVisible", this.f38103v).b("events", this.f38106y.toString()).toString();
    }

    public void m(Context context) {
    }
}
