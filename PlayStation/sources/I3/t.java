package I3;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.lang.ref.WeakReference;
import p358x3.C3290e;
import p358x3.C3296k;

/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p145j0.l<WeakReference<Interpolator>> f3691b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Interpolator f3690a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static J3.c.a f3692c = J3.c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static J3.c.a f3693d = J3.c.a.a("x", "y");

    t() {
    }

    private static WeakReference<Interpolator> a(int i10) {
        WeakReference<Interpolator> weakReferenceG;
        synchronized (t.class) {
            weakReferenceG = g().g(i10);
        }
        return weakReferenceG;
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorA;
        pointF.x = K3.i.b(pointF.x, -1.0f, 1.0f);
        pointF.y = K3.i.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = K3.i.b(pointF2.x, -1.0f, 1.0f);
        float fB = K3.i.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        int i10 = K3.j.i(pointF.x, pointF.y, pointF2.x, fB);
        WeakReference<Interpolator> weakReferenceA = C3290e.e() ? null : a(i10);
        Interpolator interpolator = weakReferenceA != null ? weakReferenceA.get() : null;
        if (weakReferenceA == null || interpolator == null) {
            try {
                interpolatorA = androidx.core.view.animation.a.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e10) {
                interpolatorA = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? androidx.core.view.animation.a.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorA;
            if (!C3290e.e()) {
                try {
                    h(i10, new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    static <T> L3.a<T> c(J3.c cVar, C3296k c3296k, float f10, N<T> n10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return e(c3296k, cVar, f10, n10);
        }
        return z10 ? d(c3296k, cVar, f10, n10) : f(cVar, f10, n10);
    }

    private static <T> L3.a<T> d(C3296k c3296k, J3.c cVar, float f10, N<T> n10) {
        Interpolator interpolatorB;
        T t10;
        cVar.p();
        PointF pointFE = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fS = 0.0f;
        boolean z10 = false;
        PointF pointFE4 = null;
        while (cVar.D()) {
            switch (cVar.v0(f3692c)) {
                case 0:
                    fS = (float) cVar.S();
                    break;
                case 1:
                    tA2 = n10.a(cVar, f10);
                    break;
                case 2:
                    tA = n10.a(cVar, f10);
                    break;
                case 3:
                    pointFE = s.e(cVar, 1.0f);
                    break;
                case 4:
                    pointFE4 = s.e(cVar, 1.0f);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    z10 = cVar.T() == 1;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    pointFE2 = s.e(cVar, f10);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    pointFE3 = s.e(cVar, f10);
                    break;
                default:
                    cVar.L0();
                    break;
            }
        }
        cVar.A();
        if (z10) {
            interpolatorB = f3690a;
            t10 = tA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? f3690a : b(pointFE, pointFE4);
            t10 = tA;
        }
        L3.a<T> aVar = new L3.a<>(c3296k, tA2, t10, interpolatorB, fS, null);
        aVar.f5575o = pointFE2;
        aVar.f5576p = pointFE3;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    private static <T> L3.a<T> e(C3296k c3296k, J3.c cVar, float f10, N<T> n10) {
        Interpolator interpolatorB;
        Interpolator interpolatorB2;
        Interpolator interpolatorB3;
        T t10;
        L3.a<T> aVar;
        PointF pointF;
        float f11;
        PointF pointF2;
        cVar.p();
        PointF pointFE = null;
        boolean z10 = false;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        PointF pointF3 = null;
        T tA = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fS = 0.0f;
        PointF pointFE4 = null;
        T tA2 = null;
        while (cVar.D()) {
            switch (cVar.v0(f3692c)) {
                case 0:
                    pointF = pointFE;
                    fS = (float) cVar.S();
                    pointFE = pointF;
                    break;
                case 1:
                    pointF = pointFE;
                    tA = n10.a(cVar, f10);
                    pointFE = pointF;
                    break;
                case 2:
                    pointF = pointFE;
                    tA2 = n10.a(cVar, f10);
                    pointFE = pointF;
                    break;
                case 3:
                    pointF = pointFE;
                    f11 = fS;
                    PointF pointF7 = pointFE4;
                    if (cVar.j0() == J3.c.b.BEGIN_OBJECT) {
                        cVar.p();
                        float fS2 = 0.0f;
                        float fS3 = 0.0f;
                        float fS4 = 0.0f;
                        float fS5 = 0.0f;
                        while (cVar.D()) {
                            int iV0 = cVar.v0(f3693d);
                            if (iV0 == 0) {
                                J3.c.b bVarJ0 = cVar.j0();
                                J3.c.b bVar = J3.c.b.NUMBER;
                                if (bVarJ0 == bVar) {
                                    fS4 = (float) cVar.S();
                                    fS2 = fS4;
                                } else {
                                    cVar.c();
                                    fS2 = (float) cVar.S();
                                    fS4 = cVar.j0() == bVar ? (float) cVar.S() : fS2;
                                    cVar.t();
                                }
                            } else if (iV0 != 1) {
                                cVar.L0();
                            } else {
                                J3.c.b bVarJ1 = cVar.j0();
                                J3.c.b bVar2 = J3.c.b.NUMBER;
                                if (bVarJ1 == bVar2) {
                                    fS5 = (float) cVar.S();
                                    fS3 = fS5;
                                } else {
                                    cVar.c();
                                    fS3 = (float) cVar.S();
                                    fS5 = cVar.j0() == bVar2 ? (float) cVar.S() : fS3;
                                    cVar.t();
                                }
                            }
                        }
                        PointF pointF8 = new PointF(fS2, fS3);
                        PointF pointF9 = new PointF(fS4, fS5);
                        cVar.A();
                        pointF4 = pointF9;
                        pointF3 = pointF8;
                        pointFE4 = pointF7;
                        fS = f11;
                    } else {
                        pointFE2 = s.e(cVar, f10);
                        fS = f11;
                        pointFE4 = pointF7;
                    }
                    pointFE = pointF;
                    break;
                case 4:
                    if (cVar.j0() == J3.c.b.BEGIN_OBJECT) {
                        cVar.p();
                        float fS6 = 0.0f;
                        float f12 = 0.0f;
                        float fS7 = 0.0f;
                        float fS8 = 0.0f;
                        while (cVar.D()) {
                            pointFE4 = pointFE4;
                            int iV1 = cVar.v0(f3693d);
                            if (iV1 != 0) {
                                pointF2 = pointFE;
                                if (iV1 != 1) {
                                    cVar.L0();
                                } else {
                                    J3.c.b bVarJ2 = cVar.j0();
                                    J3.c.b bVar3 = J3.c.b.NUMBER;
                                    if (bVarJ2 == bVar3) {
                                        fS8 = (float) cVar.S();
                                        fS = fS;
                                        f12 = fS8;
                                    } else {
                                        float f13 = fS;
                                        cVar.c();
                                        float fS9 = (float) cVar.S();
                                        float fS10 = cVar.j0() == bVar3 ? (float) cVar.S() : fS9;
                                        cVar.t();
                                        fS = f13;
                                        pointFE = pointF2;
                                        fS8 = fS10;
                                        f12 = fS9;
                                    }
                                }
                            } else {
                                pointF2 = pointFE;
                                float f14 = fS;
                                J3.c.b bVarJ3 = cVar.j0();
                                J3.c.b bVar4 = J3.c.b.NUMBER;
                                if (bVarJ3 == bVar4) {
                                    fS7 = (float) cVar.S();
                                    fS = f14;
                                    fS6 = fS7;
                                } else {
                                    cVar.c();
                                    fS6 = (float) cVar.S();
                                    fS7 = cVar.j0() == bVar4 ? (float) cVar.S() : fS6;
                                    cVar.t();
                                    fS = f14;
                                }
                            }
                            pointFE = pointF2;
                        }
                        pointF = pointFE;
                        f11 = fS;
                        PointF pointF10 = new PointF(fS6, f12);
                        PointF pointF11 = new PointF(fS7, fS8);
                        cVar.A();
                        pointF6 = pointF11;
                        pointF5 = pointF10;
                        fS = f11;
                    } else {
                        pointF = pointFE;
                        pointFE3 = s.e(cVar, f10);
                    }
                    pointFE = pointF;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    z10 = cVar.T() == 1;
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    pointFE4 = s.e(cVar, f10);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    pointFE = s.e(cVar, f10);
                    break;
                default:
                    cVar.L0();
                    break;
            }
        }
        PointF pointF12 = pointFE;
        float f15 = fS;
        PointF pointF13 = pointFE4;
        cVar.A();
        if (z10) {
            interpolatorB = f3690a;
            t10 = tA;
        } else {
            if (pointFE2 == null || pointFE3 == null) {
                if (pointF3 == null || pointF4 == null || pointF5 == null || pointF6 == null) {
                    interpolatorB = f3690a;
                } else {
                    interpolatorB2 = b(pointF3, pointF5);
                    interpolatorB3 = b(pointF4, pointF6);
                    t10 = tA2;
                    interpolatorB = null;
                }
                if (interpolatorB2 != null || interpolatorB3 == null) {
                    aVar = new L3.a<>(c3296k, tA, t10, interpolatorB, f15, null);
                } else {
                    aVar = new L3.a<>(c3296k, tA, t10, interpolatorB2, interpolatorB3, f15, null);
                }
                aVar.f5575o = pointF13;
                aVar.f5576p = pointF12;
                return aVar;
            }
            interpolatorB = b(pointFE2, pointFE3);
            t10 = tA2;
        }
        interpolatorB2 = null;
        interpolatorB3 = null;
        if (interpolatorB2 != null) {
            aVar = new L3.a<>(c3296k, tA, t10, interpolatorB, f15, null);
        } else {
            aVar = new L3.a<>(c3296k, tA, t10, interpolatorB, f15, null);
        }
        aVar.f5575o = pointF13;
        aVar.f5576p = pointF12;
        return aVar;
    }

    private static <T> L3.a<T> f(J3.c cVar, float f10, N<T> n10) {
        return new L3.a<>(n10.a(cVar, f10));
    }

    private static p145j0.l<WeakReference<Interpolator>> g() {
        if (f3691b == null) {
            f3691b = new p145j0.l<>();
        }
        return f3691b;
    }

    private static void h(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (t.class) {
            f3691b.k(i10, weakReference);
        }
    }
}
