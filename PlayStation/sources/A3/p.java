package A3;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p358x3.T;

/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f512a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a<PointF, PointF> f517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a<?, PointF> f518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a<L3.d, L3.d> f519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a<Float, Float> f520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a<Integer, Integer> f521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d f522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a<?, Float> f524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a<?, Float> f525n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f526o;

    public p(E3.n nVar) {
        this.f517f = nVar.c() == null ? null : nVar.c().j();
        this.f518g = nVar.f() == null ? null : nVar.f().j();
        this.f519h = nVar.h() == null ? null : nVar.h().j();
        this.f520i = nVar.g() == null ? null : nVar.g().j();
        this.f522k = nVar.i() == null ? null : nVar.i().j();
        this.f526o = nVar.l();
        if (this.f522k != null) {
            this.f513b = new Matrix();
            this.f514c = new Matrix();
            this.f515d = new Matrix();
            this.f516e = new float[9];
        } else {
            this.f513b = null;
            this.f514c = null;
            this.f515d = null;
            this.f516e = null;
        }
        this.f523l = nVar.j() == null ? null : nVar.j().j();
        if (nVar.e() != null) {
            this.f521j = nVar.e().j();
        }
        if (nVar.k() != null) {
            this.f524m = nVar.k().j();
        } else {
            this.f524m = null;
        }
        if (nVar.d() != null) {
            this.f525n = nVar.d().j();
        } else {
            this.f525n = null;
        }
    }

    private void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f516e[i10] = 0.0f;
        }
    }

    public void a(G3.b bVar) {
        bVar.i(this.f521j);
        bVar.i(this.f524m);
        bVar.i(this.f525n);
        bVar.i(this.f517f);
        bVar.i(this.f518g);
        bVar.i(this.f519h);
        bVar.i(this.f520i);
        bVar.i(this.f522k);
        bVar.i(this.f523l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f521j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f524m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f525n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f517f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f518g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<L3.d, L3.d> aVar6 = this.f519h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f520i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        d dVar = this.f522k;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.f523l;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
    }

    public <T> boolean c(T t10, L3.c<T> cVar) {
        if (t10 == T.f49315f) {
            a<PointF, PointF> aVar = this.f517f;
            if (aVar == null) {
                this.f517f = new q(cVar, new PointF());
                return true;
            }
            aVar.o(cVar);
            return true;
        }
        if (t10 == T.f49316g) {
            a<?, PointF> aVar2 = this.f518g;
            if (aVar2 == null) {
                this.f518g = new q(cVar, new PointF());
                return true;
            }
            aVar2.o(cVar);
            return true;
        }
        if (t10 == T.f49317h) {
            a<?, PointF> aVar3 = this.f518g;
            if (aVar3 instanceof n) {
                ((n) aVar3).s(cVar);
                return true;
            }
        }
        if (t10 == T.f49318i) {
            a<?, PointF> aVar4 = this.f518g;
            if (aVar4 instanceof n) {
                ((n) aVar4).t(cVar);
                return true;
            }
        }
        if (t10 == T.f49324o) {
            a<L3.d, L3.d> aVar5 = this.f519h;
            if (aVar5 == null) {
                this.f519h = new q(cVar, new L3.d());
                return true;
            }
            aVar5.o(cVar);
            return true;
        }
        if (t10 == T.f49325p) {
            a<Float, Float> aVar6 = this.f520i;
            if (aVar6 == null) {
                this.f520i = new q(cVar, Float.valueOf(0.0f));
                return true;
            }
            aVar6.o(cVar);
            return true;
        }
        if (t10 == T.f49312c) {
            a<Integer, Integer> aVar7 = this.f521j;
            if (aVar7 == null) {
                this.f521j = new q(cVar, 100);
                return true;
            }
            aVar7.o(cVar);
            return true;
        }
        if (t10 == T.f49296C) {
            a<?, Float> aVar8 = this.f524m;
            if (aVar8 == null) {
                this.f524m = new q(cVar, Float.valueOf(100.0f));
                return true;
            }
            aVar8.o(cVar);
            return true;
        }
        if (t10 == T.f49297D) {
            a<?, Float> aVar9 = this.f525n;
            if (aVar9 == null) {
                this.f525n = new q(cVar, Float.valueOf(100.0f));
                return true;
            }
            aVar9.o(cVar);
            return true;
        }
        if (t10 == T.f49326q) {
            if (this.f522k == null) {
                this.f522k = new d(Collections.singletonList(new L3.a(Float.valueOf(0.0f))));
            }
            this.f522k.o(cVar);
            return true;
        }
        if (t10 != T.f49327r) {
            return false;
        }
        if (this.f523l == null) {
            this.f523l = new d(Collections.singletonList(new L3.a(Float.valueOf(0.0f))));
        }
        this.f523l.o(cVar);
        return true;
    }

    public a<?, Float> e() {
        return this.f525n;
    }

    public Matrix f() {
        PointF pointFH;
        L3.d dVarH;
        PointF pointFH2;
        this.f512a.reset();
        a<?, PointF> aVar = this.f518g;
        if (aVar != null && (pointFH2 = aVar.h()) != null) {
            float f10 = pointFH2.x;
            if (f10 != 0.0f || pointFH2.y != 0.0f) {
                this.f512a.preTranslate(f10, pointFH2.y);
            }
        }
        if (!this.f526o) {
            a<Float, Float> aVar2 = this.f520i;
            if (aVar2 != null) {
                float fFloatValue = aVar2 instanceof q ? aVar2.h().floatValue() : ((d) aVar2).q();
                if (fFloatValue != 0.0f) {
                    this.f512a.preRotate(fFloatValue);
                }
            }
        } else if (aVar != null) {
            float f11 = aVar.f();
            PointF pointFH3 = aVar.h();
            float f12 = pointFH3.x;
            float f13 = pointFH3.y;
            aVar.n(1.0E-4f + f11);
            PointF pointFH4 = aVar.h();
            aVar.n(f11);
            this.f512a.preRotate((float) Math.toDegrees(Math.atan2(pointFH4.y - f13, pointFH4.x - f12)));
        }
        d dVar = this.f522k;
        if (dVar != null) {
            d dVar2 = this.f523l;
            float fCos = dVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-dVar2.q()) + 90.0f));
            d dVar3 = this.f523l;
            float fSin = dVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-dVar3.q()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(dVar.q()));
            d();
            float[] fArr = this.f516e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f14 = -fSin;
            fArr[3] = f14;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f513b.setValues(fArr);
            d();
            float[] fArr2 = this.f516e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f514c.setValues(fArr2);
            d();
            float[] fArr3 = this.f516e;
            fArr3[0] = fCos;
            fArr3[1] = f14;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f515d.setValues(fArr3);
            this.f514c.preConcat(this.f513b);
            this.f515d.preConcat(this.f514c);
            this.f512a.preConcat(this.f515d);
        }
        a<L3.d, L3.d> aVar3 = this.f519h;
        if (aVar3 != null && (dVarH = aVar3.h()) != null && (dVarH.b() != 1.0f || dVarH.c() != 1.0f)) {
            this.f512a.preScale(dVarH.b(), dVarH.c());
        }
        a<PointF, PointF> aVar4 = this.f517f;
        if (aVar4 != null && (pointFH = aVar4.h()) != null) {
            float f15 = pointFH.x;
            if (f15 != 0.0f || pointFH.y != 0.0f) {
                this.f512a.preTranslate(-f15, -pointFH.y);
            }
        }
        return this.f512a;
    }

    public Matrix g(float f10) {
        a<?, PointF> aVar = this.f518g;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<L3.d, L3.d> aVar2 = this.f519h;
        L3.d dVarH = aVar2 == null ? null : aVar2.h();
        this.f512a.reset();
        if (pointFH != null) {
            this.f512a.preTranslate(pointFH.x * f10, pointFH.y * f10);
        }
        if (dVarH != null) {
            double d10 = f10;
            this.f512a.preScale((float) Math.pow(dVarH.b(), d10), (float) Math.pow(dVarH.c(), d10));
        }
        a<Float, Float> aVar3 = this.f520i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f517f;
            PointF pointFH2 = aVar4 != null ? aVar4.h() : null;
            this.f512a.preRotate(fFloatValue * f10, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.f512a;
    }

    public a<?, Integer> h() {
        return this.f521j;
    }

    public a<?, Float> i() {
        return this.f524m;
    }

    public void j(float f10) {
        a<Integer, Integer> aVar = this.f521j;
        if (aVar != null) {
            aVar.n(f10);
        }
        a<?, Float> aVar2 = this.f524m;
        if (aVar2 != null) {
            aVar2.n(f10);
        }
        a<?, Float> aVar3 = this.f525n;
        if (aVar3 != null) {
            aVar3.n(f10);
        }
        a<PointF, PointF> aVar4 = this.f517f;
        if (aVar4 != null) {
            aVar4.n(f10);
        }
        a<?, PointF> aVar5 = this.f518g;
        if (aVar5 != null) {
            aVar5.n(f10);
        }
        a<L3.d, L3.d> aVar6 = this.f519h;
        if (aVar6 != null) {
            aVar6.n(f10);
        }
        a<Float, Float> aVar7 = this.f520i;
        if (aVar7 != null) {
            aVar7.n(f10);
        }
        d dVar = this.f522k;
        if (dVar != null) {
            dVar.n(f10);
        }
        d dVar2 = this.f523l;
        if (dVar2 != null) {
            dVar2.n(f10);
        }
    }
}
