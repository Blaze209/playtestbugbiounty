package p388z3;

import A3.c;
import A3.f;
import A3.q;
import D3.e;
import E3.d;
import F3.t;
import K3.i;
import K3.j;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p358x3.C3290e;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements A3.a.b, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final L f50471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final G3.b f50472f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f50474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Paint f50475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final A3.a<?, Float> f50476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final A3.a<?, Integer> f50477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<A3.a<?, Float>> f50478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final A3.a<?, Float> f50479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private A3.a<ColorFilter, ColorFilter> f50480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private A3.a<Float, Float> f50481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f50482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f50483q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PathMeasure f50467a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f50468b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f50469c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f50470d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f50473g = new ArrayList();

    /* JADX INFO: compiled from: BaseStrokeContent.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<m> f50484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f50485b;

        private b(u uVar) {
            this.f50484a = new ArrayList();
            this.f50485b = uVar;
        }
    }

    a(L l10, G3.b bVar, Paint.Cap cap, Paint.Join join, float f10, d dVar, E3.b bVar2, List<E3.b> list, E3.b bVar3) {
        p373y3.a aVar = new p373y3.a(1);
        this.f50475i = aVar;
        this.f50482p = 0.0f;
        this.f50471e = l10;
        this.f50472f = bVar;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f10);
        this.f50477k = dVar.j();
        this.f50476j = bVar2.j();
        if (bVar3 == null) {
            this.f50479m = null;
        } else {
            this.f50479m = bVar3.j();
        }
        this.f50478l = new ArrayList(list.size());
        this.f50474h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f50478l.add(list.get(i10).j());
        }
        bVar.i(this.f50477k);
        bVar.i(this.f50476j);
        for (int i11 = 0; i11 < this.f50478l.size(); i11++) {
            bVar.i(this.f50478l.get(i11));
        }
        A3.a<?, Float> aVar2 = this.f50479m;
        if (aVar2 != null) {
            bVar.i(aVar2);
        }
        this.f50477k.a(this);
        this.f50476j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f50478l.get(i12).a(this);
        }
        A3.a<?, Float> aVar3 = this.f50479m;
        if (aVar3 != null) {
            aVar3.a(this);
        }
        if (bVar.x() != null) {
            A3.d dVarJ = bVar.x().a().j();
            this.f50481o = dVarJ;
            dVarJ.a(this);
            bVar.i(this.f50481o);
        }
        if (bVar.z() != null) {
            this.f50483q = new c(this, bVar, bVar.z());
        }
    }

    private void g() {
        if (C3290e.h()) {
            C3290e.b("StrokeContent#applyDashPattern");
        }
        if (this.f50478l.isEmpty()) {
            if (C3290e.h()) {
                C3290e.c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i10 = 0; i10 < this.f50478l.size(); i10++) {
            this.f50474h[i10] = this.f50478l.get(i10).h().floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f50474h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f50474h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
        }
        A3.a<?, Float> aVar = this.f50479m;
        this.f50475i.setPathEffect(new DashPathEffect(this.f50474h, aVar == null ? 0.0f : aVar.h().floatValue()));
        if (C3290e.h()) {
            C3290e.c("StrokeContent#applyDashPattern");
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    private void i(Canvas canvas, b bVar) {
        float f10;
        if (C3290e.h()) {
            C3290e.b("StrokeContent#applyTrimPath");
        }
        if (bVar.f50485b == null) {
            if (C3290e.h()) {
                C3290e.c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f50468b.reset();
        for (int size = bVar.f50484a.size() - 1; size >= 0; size--) {
            this.f50468b.addPath(((m) bVar.f50484a.get(size)).m());
        }
        float fFloatValue = bVar.f50485b.i().h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.f50485b.e().h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.f50485b.g().h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f50468b, this.f50475i);
            if (C3290e.h()) {
                C3290e.c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f50467a.setPath(this.f50468b, false);
        float length = this.f50467a.getLength();
        while (this.f50467a.nextContour()) {
            length += this.f50467a.getLength();
        }
        float f11 = fFloatValue3 * length;
        float f12 = (fFloatValue * length) + f11;
        float fMin = Math.min((fFloatValue2 * length) + f11, (f12 + length) - 1.0f);
        float f13 = 0.0f;
        for (int size2 = bVar.f50484a.size() - 1; size2 >= 0; size2--) {
            this.f50469c.set(((m) bVar.f50484a.get(size2)).m());
            this.f50467a.setPath(this.f50469c, false);
            float length2 = this.f50467a.getLength();
            if (fMin > length) {
                float f14 = fMin - length;
                if (f14 >= f13 + length2 || f13 >= f14) {
                    f10 = f13 + length2;
                    if (f10 < f12 && f13 <= fMin) {
                        if (f10 > fMin || f12 >= f13) {
                            j.a(this.f50469c, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f10 ? 1.0f : (fMin - f13) / length2, 0.0f);
                            canvas.drawPath(this.f50469c, this.f50475i);
                        } else {
                            canvas.drawPath(this.f50469c, this.f50475i);
                        }
                    }
                } else {
                    j.a(this.f50469c, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f50469c, this.f50475i);
                }
            } else {
                f10 = f13 + length2;
                if (f10 < f12) {
                }
            }
            f13 += length2;
        }
        if (C3290e.h()) {
            C3290e.c("StrokeContent#applyTrimPath");
        }
    }

    @Override // A3.a.b
    public void a() {
        this.f50471e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        u uVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof u) {
                u uVar2 = (u) cVar;
                if (uVar2.j() == t.a.INDIVIDUALLY) {
                    uVar = uVar2;
                }
            }
        }
        if (uVar != null) {
            uVar.d(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof u) {
                u uVar3 = (u) cVar2;
                if (uVar3.j() == t.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f50473g.add(bVar);
                    }
                    bVar = new b(uVar3);
                    uVar3.d(this);
                } else if (!(cVar2 instanceof m)) {
                    if (bVar == null) {
                        bVar = new b(uVar);
                    }
                    bVar.f50484a.add((m) cVar2);
                }
            } else if (!(cVar2 instanceof m)) {
                if (bVar == null) {
                    bVar = new b(uVar);
                }
                bVar.f50484a.add((m) cVar2);
            }
        }
        if (bVar != null) {
            this.f50473g.add(bVar);
        }
    }

    @Override // D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        c cVar6;
        if (t10 == T.f49313d) {
            this.f50477k.o(cVar);
            return;
        }
        if (t10 == T.f49328s) {
            this.f50476j.o(cVar);
            return;
        }
        if (t10 == T.f49304K) {
            A3.a<ColorFilter, ColorFilter> aVar = this.f50480n;
            if (aVar != null) {
                this.f50472f.I(aVar);
            }
            if (cVar == null) {
                this.f50480n = null;
                return;
            }
            q qVar = new q(cVar);
            this.f50480n = qVar;
            qVar.a(this);
            this.f50472f.i(this.f50480n);
            return;
        }
        if (t10 == T.f49319j) {
            A3.a<Float, Float> aVar2 = this.f50481o;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            q qVar2 = new q(cVar);
            this.f50481o = qVar2;
            qVar2.a(this);
            this.f50472f.i(this.f50481o);
            return;
        }
        if (t10 == T.f49314e && (cVar6 = this.f50483q) != null) {
            cVar6.c(cVar);
            return;
        }
        if (t10 == T.f49300G && (cVar5 = this.f50483q) != null) {
            cVar5.f(cVar);
            return;
        }
        if (t10 == T.f49301H && (cVar4 = this.f50483q) != null) {
            cVar4.d(cVar);
            return;
        }
        if (t10 == T.f49302I && (cVar3 = this.f50483q) != null) {
            cVar3.e(cVar);
        } else {
            if (t10 != T.f49303J || (cVar2 = this.f50483q) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // D3.f
    public void e(e eVar, int i10, List<e> list, e eVar2) {
        i.k(eVar, i10, list, eVar2, this);
    }

    @Override // p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        if (C3290e.h()) {
            C3290e.b("StrokeContent#getBounds");
        }
        this.f50468b.reset();
        for (int i10 = 0; i10 < this.f50473g.size(); i10++) {
            b bVar = this.f50473g.get(i10);
            for (int i11 = 0; i11 < bVar.f50484a.size(); i11++) {
                this.f50468b.addPath(((m) bVar.f50484a.get(i11)).m(), matrix);
            }
        }
        this.f50468b.computeBounds(this.f50470d, false);
        float fQ = ((A3.d) this.f50476j).q();
        RectF rectF2 = this.f50470d;
        float f10 = fQ / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f50470d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (C3290e.h()) {
            C3290e.c("StrokeContent#getBounds");
        }
    }

    @Override // p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        if (C3290e.h()) {
            C3290e.b("StrokeContent#draw");
        }
        if (j.h(matrix)) {
            if (C3290e.h()) {
                C3290e.c("StrokeContent#draw");
                return;
            }
            return;
        }
        int iQ = (int) ((((i10 / 255.0f) * ((f) this.f50477k).q()) / 100.0f) * 255.0f);
        this.f50475i.setAlpha(i.c(iQ, 0, 255));
        this.f50475i.setStrokeWidth(((A3.d) this.f50476j).q());
        if (this.f50475i.getStrokeWidth() <= 0.0f) {
            if (C3290e.h()) {
                C3290e.c("StrokeContent#draw");
                return;
            }
            return;
        }
        g();
        A3.a<ColorFilter, ColorFilter> aVar = this.f50480n;
        if (aVar != null) {
            this.f50475i.setColorFilter(aVar.h());
        }
        A3.a<Float, Float> aVar2 = this.f50481o;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f50475i.setMaskFilter(null);
            } else if (fFloatValue != this.f50482p) {
                this.f50475i.setMaskFilter(this.f50472f.y(fFloatValue));
            }
            this.f50482p = fFloatValue;
        }
        c cVar = this.f50483q;
        if (cVar != null) {
            cVar.b(this.f50475i, matrix, j.l(i10, iQ));
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i11 = 0; i11 < this.f50473g.size(); i11++) {
            b bVar = this.f50473g.get(i11);
            if (bVar.f50485b != null) {
                i(canvas, bVar);
            } else {
                if (C3290e.h()) {
                    C3290e.b("StrokeContent#buildPath");
                }
                this.f50468b.reset();
                for (int size = bVar.f50484a.size() - 1; size >= 0; size--) {
                    this.f50468b.addPath(((m) bVar.f50484a.get(size)).m());
                }
                if (C3290e.h()) {
                    C3290e.c("StrokeContent#buildPath");
                    C3290e.b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.f50468b, this.f50475i);
                if (C3290e.h()) {
                    C3290e.c("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (C3290e.h()) {
            C3290e.c("StrokeContent#draw");
        }
    }
}
