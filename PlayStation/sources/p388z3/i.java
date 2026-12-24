package p388z3;

import A3.a;
import A3.q;
import F3.d;
import F3.f;
import F3.g;
import G3.b;
import L3.c;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import p145j0.h;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final a<PointF, PointF> f50540A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private q f50541B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f50542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f50543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final h<LinearGradient> f50544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final h<RadialGradient> f50545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f50546v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final g f50547w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f50548x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final a<d, d> f50549y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final a<PointF, PointF> f50550z;

    public i(L l10, b bVar, f fVar) {
        super(l10, bVar, fVar.b().d(), fVar.g().d(), fVar.i(), fVar.k(), fVar.m(), fVar.h(), fVar.c());
        this.f50544t = new h<>();
        this.f50545u = new h<>();
        this.f50546v = new RectF();
        this.f50542r = fVar.j();
        this.f50547w = fVar.f();
        this.f50543s = fVar.n();
        this.f50548x = (int) (l10.J().d() / 32.0f);
        a<d, d> aVarJ = fVar.e().j();
        this.f50549y = aVarJ;
        aVarJ.a(this);
        bVar.i(aVarJ);
        a<PointF, PointF> aVarJ2 = fVar.l().j();
        this.f50550z = aVarJ2;
        aVarJ2.a(this);
        bVar.i(aVarJ2);
        a<PointF, PointF> aVarJ3 = fVar.d().j();
        this.f50540A = aVarJ3;
        aVarJ3.a(this);
        bVar.i(aVarJ3);
    }

    private int[] j(int[] iArr) {
        q qVar = this.f50541B;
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

    private int k() {
        int iRound = Math.round(this.f50550z.f() * this.f50548x);
        int iRound2 = Math.round(this.f50540A.f() * this.f50548x);
        int iRound3 = Math.round(this.f50549y.f() * this.f50548x);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    private LinearGradient l() {
        long jK = k();
        LinearGradient linearGradientF = this.f50544t.f(jK);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.f50550z.h();
        PointF pointFH2 = this.f50540A.h();
        d dVarH = this.f50549y.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, j(dVarH.d()), dVarH.e(), Shader.TileMode.CLAMP);
        this.f50544t.i(jK, linearGradient);
        return linearGradient;
    }

    private RadialGradient n() {
        long jK = k();
        RadialGradient radialGradientF = this.f50545u.f(jK);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.f50550z.h();
        PointF pointFH2 = this.f50540A.h();
        d dVarH = this.f50549y.h();
        int[] iArrJ = j(dVarH.d());
        float[] fArrE = dVarH.e();
        float f10 = pointFH.x;
        float f11 = pointFH.y;
        RadialGradient radialGradient = new RadialGradient(f10, f11, (float) Math.hypot(pointFH2.x - f10, pointFH2.y - f11), iArrJ, fArrE, Shader.TileMode.CLAMP);
        this.f50545u.i(jK, radialGradient);
        return radialGradient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p388z3.a, D3.f
    public <T> void d(T t10, c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == T.f49305L) {
            q qVar = this.f50541B;
            if (qVar != null) {
                this.f50472f.I(qVar);
            }
            if (cVar == null) {
                this.f50541B = null;
                return;
            }
            q qVar2 = new q(cVar);
            this.f50541B = qVar2;
            qVar2.a(this);
            this.f50472f.i(this.f50541B);
        }
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50542r;
    }

    @Override // p388z3.a, p388z3.e
    public void h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f50543s) {
            return;
        }
        f(this.f50546v, matrix, false);
        this.f50475i.setShader(this.f50547w == g.LINEAR ? l() : n());
        super.h(canvas, matrix, i10);
    }
}
