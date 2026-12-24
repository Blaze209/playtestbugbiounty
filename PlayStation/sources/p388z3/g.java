package p388z3;

import A3.a;
import A3.c;
import A3.d;
import A3.q;
import D3.e;
import F3.p;
import G3.b;
import K3.i;
import K3.j;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p358x3.C3290e;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f50506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f50507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f50508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f50509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f50510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<m> f50511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Integer, Integer> f50512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<Integer, Integer> f50513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f50514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final L f50515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a<Float, Float> f50516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f50517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f50518m;

    public g(L l10, b bVar, p pVar) {
        Path path = new Path();
        this.f50506a = path;
        this.f50507b = new p373y3.a(1);
        this.f50511f = new ArrayList();
        this.f50508c = bVar;
        this.f50509d = pVar.d();
        this.f50510e = pVar.f();
        this.f50515j = l10;
        if (bVar.x() != null) {
            d dVarJ = bVar.x().a().j();
            this.f50516k = dVarJ;
            dVarJ.a(this);
            bVar.i(this.f50516k);
        }
        if (bVar.z() != null) {
            this.f50518m = new c(this, bVar, bVar.z());
        }
        if (pVar.b() == null || pVar.e() == null) {
            this.f50512g = null;
            this.f50513h = null;
            return;
        }
        path.setFillType(pVar.c());
        a<Integer, Integer> aVarJ = pVar.b().j();
        this.f50512g = aVarJ;
        aVarJ.a(this);
        bVar.i(aVarJ);
        a<Integer, Integer> aVarJ2 = pVar.e().j();
        this.f50513h = aVarJ2;
        aVarJ2.a(this);
        bVar.i(aVarJ2);
    }

    @Override // A3.a.b
    public void a() {
        this.f50515j.invalidateSelf();
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof m) {
                this.f50511f.add((m) cVar);
            }
        }
    }

    @Override // D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        c cVar6;
        if (t10 == T.f49310a) {
            this.f50512g.o(cVar);
            return;
        }
        if (t10 == T.f49313d) {
            this.f50513h.o(cVar);
            return;
        }
        if (t10 == T.f49304K) {
            a<ColorFilter, ColorFilter> aVar = this.f50514i;
            if (aVar != null) {
                this.f50508c.I(aVar);
            }
            if (cVar == null) {
                this.f50514i = null;
                return;
            }
            q qVar = new q(cVar);
            this.f50514i = qVar;
            qVar.a(this);
            this.f50508c.i(this.f50514i);
            return;
        }
        if (t10 == T.f49319j) {
            a<Float, Float> aVar2 = this.f50516k;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            q qVar2 = new q(cVar);
            this.f50516k = qVar2;
            qVar2.a(this);
            this.f50508c.i(this.f50516k);
            return;
        }
        if (t10 == T.f49314e && (cVar6 = this.f50518m) != null) {
            cVar6.c(cVar);
            return;
        }
        if (t10 == T.f49300G && (cVar5 = this.f50518m) != null) {
            cVar5.f(cVar);
            return;
        }
        if (t10 == T.f49301H && (cVar4 = this.f50518m) != null) {
            cVar4.d(cVar);
            return;
        }
        if (t10 == T.f49302I && (cVar3 = this.f50518m) != null) {
            cVar3.e(cVar);
        } else {
            if (t10 != T.f49303J || (cVar2 = this.f50518m) == null) {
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
        this.f50506a.reset();
        for (int i10 = 0; i10 < this.f50511f.size(); i10++) {
            this.f50506a.addPath(this.f50511f.get(i10).m(), matrix);
        }
        this.f50506a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50509d;
    }

    @Override // p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f50510e) {
            return;
        }
        if (C3290e.h()) {
            C3290e.b("FillContent#draw");
        }
        int iQ = ((A3.b) this.f50512g).q();
        int iIntValue = (int) ((((i10 / 255.0f) * this.f50513h.h().intValue()) / 100.0f) * 255.0f);
        this.f50507b.setColor((iQ & 16777215) | (i.c(iIntValue, 0, 255) << 24));
        a<ColorFilter, ColorFilter> aVar = this.f50514i;
        if (aVar != null) {
            this.f50507b.setColorFilter(aVar.h());
        }
        a<Float, Float> aVar2 = this.f50516k;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f50507b.setMaskFilter(null);
            } else if (fFloatValue != this.f50517l) {
                this.f50507b.setMaskFilter(this.f50508c.y(fFloatValue));
            }
            this.f50517l = fFloatValue;
        }
        c cVar = this.f50518m;
        if (cVar != null) {
            cVar.b(this.f50507b, matrix, j.l(i10, iIntValue));
        }
        this.f50506a.reset();
        for (int i11 = 0; i11 < this.f50511f.size(); i11++) {
            this.f50506a.addPath(this.f50511f.get(i11).m(), matrix);
        }
        canvas.drawPath(this.f50506a, this.f50507b);
        if (C3290e.h()) {
            C3290e.c("FillContent#draw");
        }
    }
}
