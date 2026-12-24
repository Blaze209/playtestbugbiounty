package p388z3;

import A3.d;
import D3.e;
import F3.k;
import F3.t;
import G3.b;
import K3.i;
import L3.c;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements m, A3.a.b, k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f50562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final L f50563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k.a f50564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f50565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f50566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final A3.a<?, Float> f50567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final A3.a<?, PointF> f50568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final A3.a<?, Float> f50569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final A3.a<?, Float> f50570m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final A3.a<?, Float> f50571n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final A3.a<?, Float> f50572o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final A3.a<?, Float> f50573p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f50575r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f50558a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f50559b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PathMeasure f50560c = new PathMeasure();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f50561d = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b f50574q = new b();

    /* JADX INFO: compiled from: PolystarContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f50576a;

        static {
            int[] iArr = new int[k.a.values().length];
            f50576a = iArr;
            try {
                iArr[k.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50576a[k.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(L l10, b bVar, k kVar) {
        this.f50563f = l10;
        this.f50562e = kVar.d();
        k.a aVarJ = kVar.j();
        this.f50564g = aVarJ;
        this.f50565h = kVar.k();
        this.f50566i = kVar.l();
        d dVarJ = kVar.g().j();
        this.f50567j = dVarJ;
        A3.a<PointF, PointF> aVarJ2 = kVar.h().j();
        this.f50568k = aVarJ2;
        d dVarJ2 = kVar.i().j();
        this.f50569l = dVarJ2;
        d dVarJ3 = kVar.e().j();
        this.f50571n = dVarJ3;
        d dVarJ4 = kVar.f().j();
        this.f50573p = dVarJ4;
        k.a aVar = k.a.STAR;
        if (aVarJ == aVar) {
            this.f50570m = kVar.b().j();
            this.f50572o = kVar.c().j();
        } else {
            this.f50570m = null;
            this.f50572o = null;
        }
        bVar.i(dVarJ);
        bVar.i(aVarJ2);
        bVar.i(dVarJ2);
        bVar.i(dVarJ3);
        bVar.i(dVarJ4);
        if (aVarJ == aVar) {
            bVar.i(this.f50570m);
            bVar.i(this.f50572o);
        }
        dVarJ.a(this);
        aVarJ2.a(this);
        dVarJ2.a(this);
        dVarJ3.a(this);
        dVarJ4.a(this);
        if (aVarJ == aVar) {
            this.f50570m.a(this);
            this.f50572o.a(this);
        }
    }

    private void g() {
        double d10;
        float f10;
        n nVar;
        n nVar2 = this;
        int iFloor = (int) Math.floor(nVar2.f50567j.h().floatValue());
        A3.a<?, Float> aVar = nVar2.f50569l;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d11 = iFloor;
        float fFloatValue = nVar2.f50573p.h().floatValue() / 100.0f;
        float fFloatValue2 = nVar2.f50571n.h().floatValue();
        double d12 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d12);
        float fSin = (float) (Math.sin(radians) * d12);
        nVar2.f50558a.moveTo(fCos, fSin);
        double d13 = (float) (6.283185307179586d / d11);
        double dCeil = Math.ceil(d11);
        double d14 = radians + d13;
        int i10 = 0;
        while (true) {
            double d15 = i10;
            if (d15 >= dCeil) {
                n nVar3 = nVar2;
                PointF pointFH = nVar3.f50568k.h();
                nVar3.f50558a.offset(pointFH.x, pointFH.y);
                nVar3.f50558a.close();
                return;
            }
            int i11 = i10;
            float fCos2 = (float) (d12 * Math.cos(d14));
            double d16 = d13;
            float fSin2 = (float) (d12 * Math.sin(d14));
            if (fFloatValue != 0.0f) {
                d10 = d12;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                f10 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f11 = fFloatValue2 * fFloatValue * 0.25f;
                float f12 = fCos3 * f11;
                float f13 = fSin3 * f11;
                float fCos4 = ((float) Math.cos(dAtan3)) * f11;
                float fSin4 = f11 * ((float) Math.sin(dAtan3));
                if (d15 == dCeil - 1.0d) {
                    nVar = this;
                    nVar.f50559b.reset();
                    nVar.f50559b.moveTo(fCos, fSin);
                    float f14 = fCos - f12;
                    float f15 = fSin - f13;
                    float f16 = fCos2 + fCos4;
                    float f17 = fSin4 + f10;
                    nVar.f50559b.cubicTo(f14, f15, f16, f17, fCos2, f10);
                    nVar.f50560c.setPath(nVar.f50559b, false);
                    PathMeasure pathMeasure = nVar.f50560c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, nVar.f50561d, null);
                    Path path = nVar.f50558a;
                    float[] fArr = nVar.f50561d;
                    path.cubicTo(f14, f15, f16, f17, fArr[0], fArr[1]);
                } else {
                    nVar = this;
                    nVar.f50558a.cubicTo(fCos - f12, fSin - f13, fCos2 + fCos4, f10 + fSin4, fCos2, f10);
                }
            } else {
                d10 = d12;
                f10 = fSin2;
                nVar = nVar2;
                if (d15 != dCeil - 1.0d) {
                    nVar.f50558a.lineTo(fCos2, f10);
                }
                fSin = f10;
                fCos = fCos2;
                d13 = d16;
                i10 = i11 + 1;
                nVar2 = nVar;
                d12 = d10;
            }
            d14 += d16;
            fSin = f10;
            fCos = fCos2;
            d13 = d16;
            i10 = i11 + 1;
            nVar2 = nVar;
            d12 = d10;
        }
    }

    private void i() {
        float f10;
        float f11;
        double d10;
        float fSin;
        float f12;
        float f13;
        float f14;
        float fFloatValue = this.f50567j.h().floatValue();
        A3.a<?, Float> aVar = this.f50569l;
        double radians = Math.toRadians((aVar == null ? 0.0d : aVar.h().floatValue()) - 90.0d);
        double d11 = fFloatValue;
        float f15 = (float) (6.283185307179586d / d11);
        if (this.f50566i) {
            f15 *= -1.0f;
        }
        float f16 = f15 / 2.0f;
        float f17 = fFloatValue - ((int) fFloatValue);
        if (f17 != 0.0f) {
            radians += (double) ((1.0f - f17) * f16);
        }
        float fFloatValue2 = this.f50571n.h().floatValue();
        float fFloatValue3 = this.f50570m.h().floatValue();
        A3.a<?, Float> aVar2 = this.f50572o;
        float fFloatValue4 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        A3.a<?, Float> aVar3 = this.f50573p;
        float fFloatValue5 = aVar3 != null ? aVar3.h().floatValue() / 100.0f : 0.0f;
        if (f17 != 0.0f) {
            f12 = ((fFloatValue2 - fFloatValue3) * f17) + fFloatValue3;
            double d12 = f12;
            float fCos = (float) (d12 * Math.cos(radians));
            fSin = (float) (d12 * Math.sin(radians));
            this.f50558a.moveTo(fCos, fSin);
            d10 = radians + ((double) ((f15 * f17) / 2.0f));
            f10 = fCos;
            f11 = f16;
        } else {
            double d13 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d13);
            float fSin2 = (float) (d13 * Math.sin(radians));
            this.f50558a.moveTo(fCos2, fSin2);
            f10 = fCos2;
            f11 = f16;
            d10 = radians + ((double) f11);
            fSin = fSin2;
            f12 = 0.0f;
        }
        double dCeil = Math.ceil(d11) * 2.0d;
        int i10 = 0;
        float f18 = f11;
        float f19 = f10;
        boolean z10 = false;
        while (true) {
            double d14 = i10;
            if (d14 >= dCeil) {
                PointF pointFH = this.f50568k.h();
                this.f50558a.offset(pointFH.x, pointFH.y);
                this.f50558a.close();
                return;
            }
            float f20 = z10 ? fFloatValue2 : fFloatValue3;
            float f21 = (f12 == 0.0f || d14 != dCeil - 2.0d) ? f18 : (f15 * f17) / 2.0f;
            if (f12 == 0.0f || d14 != dCeil - 1.0d) {
                f12 = f20;
            }
            double d15 = f12;
            double d16 = dCeil;
            float fCos3 = (float) (d15 * Math.cos(d10));
            float fSin3 = (float) (d15 * Math.sin(d10));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.f50558a.lineTo(fCos3, fSin3);
                f13 = fFloatValue4;
                f14 = fFloatValue5;
            } else {
                f13 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f19) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f14 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f22 = z10 ? f13 : f14;
                float f23 = z10 ? f14 : f13;
                float f24 = (z10 ? fFloatValue3 : fFloatValue2) * f22 * 0.47829f;
                float f25 = fCos4 * f24;
                float f26 = f24 * fSin4;
                float f27 = (z10 ? fFloatValue2 : fFloatValue3) * f23 * 0.47829f;
                float f28 = fCos5 * f27;
                float f29 = f27 * fSin5;
                if (f17 != 0.0f) {
                    if (i10 == 0) {
                        f25 *= f17;
                        f26 *= f17;
                    } else if (d14 == d16 - 1.0d) {
                        f28 *= f17;
                        f29 *= f17;
                    }
                }
                this.f50558a.cubicTo(f19 - f25, fSin - f26, fCos3 + f28, fSin3 + f29, fCos3, fSin3);
            }
            d10 += (double) f21;
            z10 = !z10;
            i10++;
            f19 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f14;
            fFloatValue4 = f13;
            f12 = f12;
            f15 = f15;
            dCeil = d16;
        }
    }

    private void j() {
        this.f50575r = false;
        this.f50563f.invalidateSelf();
    }

    @Override // A3.a.b
    public void a() {
        j();
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == t.a.SIMULTANEOUSLY) {
                    this.f50574q.a(uVar);
                    uVar.d(this);
                }
            }
        }
    }

    @Override // D3.f
    public <T> void d(T t10, c<T> cVar) {
        A3.a<?, Float> aVar;
        A3.a<?, Float> aVar2;
        if (t10 == T.f49332w) {
            this.f50567j.o(cVar);
            return;
        }
        if (t10 == T.f49333x) {
            this.f50569l.o(cVar);
            return;
        }
        if (t10 == T.f49323n) {
            this.f50568k.o(cVar);
            return;
        }
        if (t10 == T.f49334y && (aVar2 = this.f50570m) != null) {
            aVar2.o(cVar);
            return;
        }
        if (t10 == T.f49335z) {
            this.f50571n.o(cVar);
            return;
        }
        if (t10 == T.f49294A && (aVar = this.f50572o) != null) {
            aVar.o(cVar);
        } else if (t10 == T.f49295B) {
            this.f50573p.o(cVar);
        }
    }

    @Override // D3.f
    public void e(e eVar, int i10, List<e> list, e eVar2) {
        i.k(eVar, i10, list, eVar2, this);
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50562e;
    }

    @Override // p388z3.m
    public Path m() {
        if (this.f50575r) {
            return this.f50558a;
        }
        this.f50558a.reset();
        if (this.f50565h) {
            this.f50575r = true;
            return this.f50558a;
        }
        int i10 = a.f50576a[this.f50564g.ordinal()];
        if (i10 == 1) {
            i();
        } else if (i10 == 2) {
            g();
        }
        this.f50558a.close();
        this.f50574q.b(this.f50558a);
        this.f50575r = true;
        return this.f50558a;
    }
}
