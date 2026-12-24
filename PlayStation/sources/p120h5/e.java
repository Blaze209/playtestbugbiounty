package p120h5;

import M4.a;
import V5.b;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import p105g5.C2344g;
import p105g5.InterfaceC2340c;
import p105g5.j;
import p105g5.k;
import p105g5.l;
import p105g5.m;
import p105g5.o;
import p105g5.p;
import p105g5.r;

/* JADX INFO: compiled from: WrappingUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Drawable f35527a = new ColorDrawable(0);

    private static Drawable a(Drawable drawable, d dVar, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            k kVar = new k(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint(), dVar.i());
            b(kVar, dVar);
            return kVar;
        }
        if (drawable instanceof NinePatchDrawable) {
            o oVar = new o((NinePatchDrawable) drawable);
            b(oVar, dVar);
            return oVar;
        }
        if (!(drawable instanceof ColorDrawable)) {
            a.L("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        l lVarA = l.a((ColorDrawable) drawable);
        b(lVarA, dVar);
        return lVarA;
    }

    static void b(j jVar, d dVar) {
        jVar.f(dVar.j());
        jVar.t(dVar.d());
        jVar.c(dVar.b(), dVar.c());
        jVar.o(dVar.g());
        jVar.l(dVar.l());
        jVar.i(dVar.h());
        jVar.e(dVar.i());
    }

    static InterfaceC2340c c(InterfaceC2340c interfaceC2340c) {
        while (true) {
            Object objS = interfaceC2340c.s();
            if (objS == interfaceC2340c || !(objS instanceof InterfaceC2340c)) {
                break;
            }
            interfaceC2340c = (InterfaceC2340c) objS;
        }
        return interfaceC2340c;
    }

    static Drawable d(Drawable drawable, d dVar, Resources resources) {
        try {
            if (b.d()) {
                b.a("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && dVar != null && dVar.k() == d.a.BITMAP_ONLY) {
                if (!(drawable instanceof C2344g)) {
                    return a(drawable, dVar, resources);
                }
                InterfaceC2340c interfaceC2340cC = c((C2344g) drawable);
                interfaceC2340cC.a(a(interfaceC2340cC.a(f35527a), dVar, resources));
                return drawable;
            }
            return drawable;
        } finally {
            if (b.d()) {
                b.b();
            }
        }
    }

    static Drawable e(Drawable drawable, d dVar) {
        try {
            if (b.d()) {
                b.a("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && dVar != null && dVar.k() == d.a.OVERLAY_COLOR) {
                m mVar = new m(drawable);
                b(mVar, dVar);
                mVar.y(dVar.f());
                return mVar;
            }
            return drawable;
        } finally {
            if (b.d()) {
                b.b();
            }
        }
    }

    static Drawable f(Drawable drawable, r rVar) {
        return g(drawable, rVar, null);
    }

    static Drawable g(Drawable drawable, r rVar, PointF pointF) {
        if (b.d()) {
            b.a("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || rVar == null) {
            if (b.d()) {
                b.b();
            }
            return drawable;
        }
        p pVar = new p(drawable, rVar);
        if (pointF != null) {
            pVar.B(pointF);
        }
        if (b.d()) {
            b.b();
        }
        return pVar;
    }

    static void h(j jVar) {
        jVar.f(false);
        jVar.r(0.0f);
        jVar.c(0, 0.0f);
        jVar.o(0.0f);
        jVar.l(false);
        jVar.i(false);
        jVar.e(k.m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void i(InterfaceC2340c interfaceC2340c, d dVar, Resources resources) {
        InterfaceC2340c interfaceC2340cC = c(interfaceC2340c);
        Drawable drawableS = interfaceC2340cC.s();
        if (dVar == null || dVar.k() != d.a.BITMAP_ONLY) {
            if (drawableS instanceof j) {
                h((j) drawableS);
            }
        } else if (drawableS instanceof j) {
            b((j) drawableS, dVar);
        } else if (drawableS != 0) {
            interfaceC2340cC.a(f35527a);
            interfaceC2340cC.a(a(drawableS, dVar, resources));
        }
    }

    static void j(InterfaceC2340c interfaceC2340c, d dVar) {
        Drawable drawableS = interfaceC2340c.s();
        if (dVar == null || dVar.k() != d.a.OVERLAY_COLOR) {
            if (drawableS instanceof m) {
                Drawable drawable = f35527a;
                interfaceC2340c.a(((m) drawableS).v(drawable));
                drawable.setCallback(null);
                return;
            }
            return;
        }
        if (!(drawableS instanceof m)) {
            interfaceC2340c.a(e(interfaceC2340c.a(f35527a), dVar));
            return;
        }
        m mVar = (m) drawableS;
        b(mVar, dVar);
        mVar.y(dVar.f());
    }

    static p k(InterfaceC2340c interfaceC2340c, r rVar) {
        Drawable drawableF = f(interfaceC2340c.a(f35527a), rVar);
        interfaceC2340c.a(drawableF);
        L4.k.h(drawableF, "Parent has no child drawable!");
        return (p) drawableF;
    }
}
