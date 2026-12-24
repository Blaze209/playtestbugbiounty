package A3;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PointF f503j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<Float, Float> f504k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Float, Float> f505l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected L3.c<Float> f506m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected L3.c<Float> f507n;

    public n(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.emptyList());
        this.f502i = new PointF();
        this.f503j = new PointF();
        this.f504k = aVar;
        this.f505l = aVar2;
        n(f());
    }

    @Override // A3.a
    public void n(float f10) {
        this.f504k.n(f10);
        this.f505l.n(f10);
        this.f502i.set(this.f504k.h().floatValue(), this.f505l.h().floatValue());
        for (int i10 = 0; i10 < this.f456a.size(); i10++) {
            this.f456a.get(i10).a();
        }
    }

    @Override // A3.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // A3.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF i(L3.a<PointF> aVar, float f10) {
        Float fB;
        L3.a<Float> aVarB;
        L3.a<Float> aVarB2;
        Float fB2 = null;
        if (this.f506m == null || (aVarB2 = this.f504k.b()) == null) {
            fB = null;
        } else {
            Float f11 = aVarB2.f5568h;
            L3.c<Float> cVar = this.f506m;
            float f12 = aVarB2.f5567g;
            fB = cVar.b(f12, f11 == null ? f12 : f11.floatValue(), aVarB2.f5562b, aVarB2.f5563c, this.f504k.d(), this.f504k.e(), this.f504k.f());
        }
        if (this.f507n != null && (aVarB = this.f505l.b()) != null) {
            Float f13 = aVarB.f5568h;
            L3.c<Float> cVar2 = this.f507n;
            float f14 = aVarB.f5567g;
            fB2 = cVar2.b(f14, f13 == null ? f14 : f13.floatValue(), aVarB.f5562b, aVarB.f5563c, this.f505l.d(), this.f505l.e(), this.f505l.f());
        }
        if (fB == null) {
            this.f503j.set(this.f502i.x, 0.0f);
        } else {
            this.f503j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.f503j;
            pointF.set(pointF.x, this.f502i.y);
        } else {
            PointF pointF2 = this.f503j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.f503j;
    }

    public void s(L3.c<Float> cVar) {
        L3.c<Float> cVar2 = this.f506m;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f506m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void t(L3.c<Float> cVar) {
        L3.c<Float> cVar2 = this.f507n;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f507n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
