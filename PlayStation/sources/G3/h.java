package G3;

import A3.q;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: SolidLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final RectF f3079E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Paint f3080F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final float[] f3081G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Path f3082H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final e f3083I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private A3.a<ColorFilter, ColorFilter> f3084J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private A3.a<Integer, Integer> f3085K;

    h(L l10, e eVar) {
        super(l10, eVar);
        this.f3079E = new RectF();
        p373y3.a aVar = new p373y3.a();
        this.f3080F = aVar;
        this.f3081G = new float[8];
        this.f3082H = new Path();
        this.f3083I = eVar;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(eVar.p());
    }

    @Override // G3.b, D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == T.f49304K) {
            if (cVar == null) {
                this.f3084J = null;
                return;
            } else {
                this.f3084J = new q(cVar);
                return;
            }
        }
        if (t10 == T.f49310a) {
            if (cVar != null) {
                this.f3085K = new q(cVar);
            } else {
                this.f3085K = null;
                this.f3080F.setColor(this.f3083I.p());
            }
        }
    }

    @Override // G3.b, p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        this.f3079E.set(0.0f, 0.0f, this.f3083I.r(), this.f3083I.q());
        this.f3008o.mapRect(this.f3079E);
        rectF.set(this.f3079E);
    }

    @Override // G3.b
    public void u(Canvas canvas, Matrix matrix, int i10) {
        int iAlpha = Color.alpha(this.f3083I.p());
        if (iAlpha == 0) {
            return;
        }
        A3.a<Integer, Integer> aVar = this.f3085K;
        Integer numH = aVar == null ? null : aVar.h();
        if (numH != null) {
            this.f3080F.setColor(numH.intValue());
        } else {
            this.f3080F.setColor(this.f3083I.p());
        }
        int iIntValue = (int) ((i10 / 255.0f) * (((iAlpha / 255.0f) * (this.f3017x.h() == null ? 100 : this.f3017x.h().h().intValue())) / 100.0f) * 255.0f);
        this.f3080F.setAlpha(iIntValue);
        A3.a<ColorFilter, ColorFilter> aVar2 = this.f3084J;
        if (aVar2 != null) {
            this.f3080F.setColorFilter(aVar2.h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f3081G;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f3083I.r();
            float[] fArr2 = this.f3081G;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f3083I.r();
            this.f3081G[5] = this.f3083I.q();
            float[] fArr3 = this.f3081G;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f3083I.q();
            matrix.mapPoints(this.f3081G);
            this.f3082H.reset();
            Path path = this.f3082H;
            float[] fArr4 = this.f3081G;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f3082H;
            float[] fArr5 = this.f3081G;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f3082H;
            float[] fArr6 = this.f3081G;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f3082H;
            float[] fArr7 = this.f3081G;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f3082H;
            float[] fArr8 = this.f3081G;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f3082H.close();
            canvas.drawPath(this.f3082H, this.f3080F);
        }
    }
}
