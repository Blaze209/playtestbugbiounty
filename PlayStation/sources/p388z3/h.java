package p388z3;

import A3.a;
import A3.c;
import A3.q;
import F3.d;
import F3.e;
import F3.g;
import G3.b;
import K3.i;
import K3.j;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import p358x3.C3290e;
import p358x3.C3296k;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f50520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f50521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p145j0.h<LinearGradient> f50522d = new p145j0.h<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p145j0.h<RadialGradient> f50523e = new p145j0.h<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f50524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f50525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f50526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<m> f50527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g f50528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<d, d> f50529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Integer, Integer> f50530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a<PointF, PointF> f50531m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a<PointF, PointF> f50532n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f50533o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private q f50534p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final L f50535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f50536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a<Float, Float> f50537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f50538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f50539u;

    public h(L l10, C3296k c3296k, b bVar, e eVar) {
        Path path = new Path();
        this.f50524f = path;
        this.f50525g = new p373y3.a(1);
        this.f50526h = new RectF();
        this.f50527i = new ArrayList();
        this.f50538t = 0.0f;
        this.f50521c = bVar;
        this.f50519a = eVar.f();
        this.f50520b = eVar.i();
        this.f50535q = l10;
        this.f50528j = eVar.e();
        path.setFillType(eVar.c());
        this.f50536r = (int) (c3296k.d() / 32.0f);
        a<d, d> aVarJ = eVar.d().j();
        this.f50529k = aVarJ;
        aVarJ.a(this);
        bVar.i(aVarJ);
        a<Integer, Integer> aVarJ2 = eVar.g().j();
        this.f50530l = aVarJ2;
        aVarJ2.a(this);
        bVar.i(aVarJ2);
        a<PointF, PointF> aVarJ3 = eVar.h().j();
        this.f50531m = aVarJ3;
        aVarJ3.a(this);
        bVar.i(aVarJ3);
        a<PointF, PointF> aVarJ4 = eVar.b().j();
        this.f50532n = aVarJ4;
        aVarJ4.a(this);
        bVar.i(aVarJ4);
        if (bVar.x() != null) {
            A3.d dVarJ = bVar.x().a().j();
            this.f50537s = dVarJ;
            dVarJ.a(this);
            bVar.i(this.f50537s);
        }
        if (bVar.z() != null) {
            this.f50539u = new c(this, bVar, bVar.z());
        }
    }

    private int[] g(int[] iArr) {
        q qVar = this.f50534p;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private int i() {
        int iRound = Math.round(this.f50531m.f() * this.f50536r);
        int iRound2 = Math.round(this.f50532n.f() * this.f50536r);
        int iRound3 = Math.round(this.f50529k.f() * this.f50536r);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    private LinearGradient j() {
        long jI = i();
        LinearGradient linearGradientF = this.f50522d.f(jI);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.f50531m.h();
        PointF pointFH2 = this.f50532n.h();
        d dVarH = this.f50529k.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, g(dVarH.d()), dVarH.e(), Shader.TileMode.CLAMP);
        this.f50522d.i(jI, linearGradient);
        return linearGradient;
    }

    private RadialGradient k() {
        long jI = i();
        RadialGradient radialGradientF = this.f50523e.f(jI);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.f50531m.h();
        PointF pointFH2 = this.f50532n.h();
        d dVarH = this.f50529k.h();
        int[] iArrG = g(dVarH.d());
        float[] fArrE = dVarH.e();
        float f10 = pointFH.x;
        float f11 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f10, pointFH2.y - f11);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f10, f11, fHypot, iArrG, fArrE, Shader.TileMode.CLAMP);
        this.f50523e.i(jI, radialGradient);
        return radialGradient;
    }

    @Override // A3.a.b
    public void a() {
        this.f50535q.invalidateSelf();
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof m) {
                this.f50527i.add((m) cVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        c cVar6;
        if (t10 == T.f49313d) {
            this.f50530l.o(cVar);
            return;
        }
        if (t10 == T.f49304K) {
            a<ColorFilter, ColorFilter> aVar = this.f50533o;
            if (aVar != null) {
                this.f50521c.I(aVar);
            }
            if (cVar == null) {
                this.f50533o = null;
                return;
            }
            q qVar = new q(cVar);
            this.f50533o = qVar;
            qVar.a(this);
            this.f50521c.i(this.f50533o);
            return;
        }
        if (t10 == T.f49305L) {
            q qVar2 = this.f50534p;
            if (qVar2 != null) {
                this.f50521c.I(qVar2);
            }
            if (cVar == null) {
                this.f50534p = null;
                return;
            }
            this.f50522d.a();
            this.f50523e.a();
            q qVar3 = new q(cVar);
            this.f50534p = qVar3;
            qVar3.a(this);
            this.f50521c.i(this.f50534p);
            return;
        }
        if (t10 == T.f49319j) {
            a<Float, Float> aVar2 = this.f50537s;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            q qVar4 = new q(cVar);
            this.f50537s = qVar4;
            qVar4.a(this);
            this.f50521c.i(this.f50537s);
            return;
        }
        if (t10 == T.f49314e && (cVar6 = this.f50539u) != null) {
            cVar6.c(cVar);
            return;
        }
        if (t10 == T.f49300G && (cVar5 = this.f50539u) != null) {
            cVar5.f(cVar);
            return;
        }
        if (t10 == T.f49301H && (cVar4 = this.f50539u) != null) {
            cVar4.d(cVar);
            return;
        }
        if (t10 == T.f49302I && (cVar3 = this.f50539u) != null) {
            cVar3.e(cVar);
        } else {
            if (t10 != T.f49303J || (cVar2 = this.f50539u) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // D3.f
    public void e(D3.e eVar, int i10, List<D3.e> list, D3.e eVar2) {
        i.k(eVar, i10, list, eVar2, this);
    }

    @Override // p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        this.f50524f.reset();
        for (int i10 = 0; i10 < this.f50527i.size(); i10++) {
            this.f50524f.addPath(this.f50527i.get(i10).m(), matrix);
        }
        this.f50524f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50519a;
    }

    @Override // p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f50520b) {
            return;
        }
        if (C3290e.h()) {
            C3290e.b("GradientFillContent#draw");
        }
        this.f50524f.reset();
        for (int i11 = 0; i11 < this.f50527i.size(); i11++) {
            this.f50524f.addPath(this.f50527i.get(i11).m(), matrix);
        }
        this.f50524f.computeBounds(this.f50526h, false);
        Shader shaderJ = this.f50528j == g.LINEAR ? j() : k();
        shaderJ.setLocalMatrix(matrix);
        this.f50525g.setShader(shaderJ);
        a<ColorFilter, ColorFilter> aVar = this.f50533o;
        if (aVar != null) {
            this.f50525g.setColorFilter(aVar.h());
        }
        a<Float, Float> aVar2 = this.f50537s;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f50525g.setMaskFilter(null);
            } else if (fFloatValue != this.f50538t) {
                this.f50525g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f50538t = fFloatValue;
        }
        int iIntValue = (int) ((((i10 / 255.0f) * this.f50530l.h().intValue()) / 100.0f) * 255.0f);
        this.f50525g.setAlpha(i.c(iIntValue, 0, 255));
        c cVar = this.f50539u;
        if (cVar != null) {
            cVar.b(this.f50525g, matrix, j.l(i10, iIntValue));
        }
        canvas.drawPath(this.f50524f, this.f50525g);
        if (C3290e.h()) {
            C3290e.c("GradientFillContent#draw");
        }
    }
}
