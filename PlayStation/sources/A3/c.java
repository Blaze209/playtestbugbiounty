package A3;

import I3.C0740j;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements A3.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3.b f470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.a.b f471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A3.a<Integer, Integer> f472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f477h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f478i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f479j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f480k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float[] f481l = new float[9];

    /* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
    class a extends L3.c<Float> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ L3.c f482d;

        a(L3.c cVar) {
            this.f482d = cVar;
        }

        @Override // L3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(L3.b<Float> bVar) {
            Float f10 = (Float) this.f482d.a(bVar);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public c(A3.a.b bVar, G3.b bVar2, C0740j c0740j) {
        this.f471b = bVar;
        this.f470a = bVar2;
        A3.a<Integer, Integer> aVarJ = c0740j.a().j();
        this.f472c = aVarJ;
        aVarJ.a(this);
        bVar2.i(aVarJ);
        d dVarJ = c0740j.d().j();
        this.f473d = dVarJ;
        dVarJ.a(this);
        bVar2.i(dVarJ);
        d dVarJ2 = c0740j.b().j();
        this.f474e = dVarJ2;
        dVarJ2.a(this);
        bVar2.i(dVarJ2);
        d dVarJ3 = c0740j.c().j();
        this.f475f = dVarJ3;
        dVarJ3.a(this);
        bVar2.i(dVarJ3);
        d dVarJ4 = c0740j.e().j();
        this.f476g = dVarJ4;
        dVarJ4.a(this);
        bVar2.i(dVarJ4);
    }

    @Override // A3.a.b
    public void a() {
        this.f471b.a();
    }

    public void b(Paint paint, Matrix matrix, int i10) {
        float fQ = this.f474e.q() * 0.017453292f;
        float fFloatValue = this.f475f.h().floatValue();
        double d10 = fQ;
        float fSin = ((float) Math.sin(d10)) * fFloatValue;
        float fCos = ((float) Math.cos(d10 + 3.141592653589793d)) * fFloatValue;
        this.f470a.f3017x.f().getValues(this.f481l);
        float[] fArr = this.f481l;
        float f10 = fArr[0];
        float f11 = fArr[4];
        matrix.getValues(fArr);
        float[] fArr2 = this.f481l;
        float f12 = fArr2[0] / f10;
        float f13 = fSin * f12;
        float f14 = fCos * (fArr2[4] / f11);
        int iIntValue = this.f472c.h().intValue();
        int iArgb = Color.argb(Math.round((this.f473d.h().floatValue() * i10) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        float fMax = Math.max(this.f476g.h().floatValue() * f12 * 0.33f, Float.MIN_VALUE);
        if (this.f477h == fMax && this.f478i == f13 && this.f479j == f14 && this.f480k == iArgb) {
            return;
        }
        this.f477h = fMax;
        this.f478i = f13;
        this.f479j = f14;
        this.f480k = iArgb;
        paint.setShadowLayer(fMax, f13, f14, iArgb);
    }

    public void c(L3.c<Integer> cVar) {
        this.f472c.o(cVar);
    }

    public void d(L3.c<Float> cVar) {
        this.f474e.o(cVar);
    }

    public void e(L3.c<Float> cVar) {
        this.f475f.o(cVar);
    }

    public void f(L3.c<Float> cVar) {
        if (cVar == null) {
            this.f473d.o(null);
        } else {
            this.f473d.o(new a(cVar));
        }
    }

    public void g(L3.c<Float> cVar) {
        this.f476g.o(cVar);
    }
}
