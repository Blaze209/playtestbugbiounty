package p388z3;

import A3.a;
import A3.d;
import D3.e;
import F3.l;
import F3.t;
import G3.b;
import K3.i;
import L3.c;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import p358x3.L;
import p358x3.T;

/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements a.b, k, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f50579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f50580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final L f50581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a<?, PointF> f50582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<?, PointF> f50583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<?, Float> f50584h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f50587k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f50577a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f50578b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f50585i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a<Float, Float> f50586j = null;

    public o(L l10, b bVar, l lVar) {
        this.f50579c = lVar.c();
        this.f50580d = lVar.f();
        this.f50581e = l10;
        a<PointF, PointF> aVarJ = lVar.d().j();
        this.f50582f = aVarJ;
        a<PointF, PointF> aVarJ2 = lVar.e().j();
        this.f50583g = aVarJ2;
        d dVarJ = lVar.b().j();
        this.f50584h = dVarJ;
        bVar.i(aVarJ);
        bVar.i(aVarJ2);
        bVar.i(dVarJ);
        aVarJ.a(this);
        aVarJ2.a(this);
        dVarJ.a(this);
    }

    private void g() {
        this.f50587k = false;
        this.f50581e.invalidateSelf();
    }

    @Override // A3.a.b
    public void a() {
        g();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == t.a.SIMULTANEOUSLY) {
                    this.f50585i.a(uVar);
                    uVar.d(this);
                } else if (cVar instanceof q) {
                    this.f50586j = ((q) cVar).g();
                }
            } else if (cVar instanceof q) {
                this.f50586j = ((q) cVar).g();
            }
        }
    }

    @Override // D3.f
    public <T> void d(T t10, c<T> cVar) {
        if (t10 == T.f49321l) {
            this.f50583g.o(cVar);
        } else if (t10 == T.f49323n) {
            this.f50582f.o(cVar);
        } else if (t10 == T.f49322m) {
            this.f50584h.o(cVar);
        }
    }

    @Override // D3.f
    public void e(e eVar, int i10, List<e> list, e eVar2) {
        i.k(eVar, i10, list, eVar2, this);
    }

    @Override // p388z3.c
    public String getName() {
        return this.f50579c;
    }

    @Override // p388z3.m
    public Path m() {
        a<Float, Float> aVar;
        if (this.f50587k) {
            return this.f50577a;
        }
        this.f50577a.reset();
        if (this.f50580d) {
            this.f50587k = true;
            return this.f50577a;
        }
        PointF pointFH = this.f50583g.h();
        float f10 = pointFH.x / 2.0f;
        float f11 = pointFH.y / 2.0f;
        a<?, Float> aVar2 = this.f50584h;
        float fQ = aVar2 == null ? 0.0f : ((d) aVar2).q();
        if (fQ == 0.0f && (aVar = this.f50586j) != null) {
            fQ = Math.min(aVar.h().floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fQ > fMin) {
            fQ = fMin;
        }
        PointF pointFH2 = this.f50582f.h();
        this.f50577a.moveTo(pointFH2.x + f10, (pointFH2.y - f11) + fQ);
        this.f50577a.lineTo(pointFH2.x + f10, (pointFH2.y + f11) - fQ);
        if (fQ > 0.0f) {
            RectF rectF = this.f50578b;
            float f12 = pointFH2.x;
            float f13 = fQ * 2.0f;
            float f14 = pointFH2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f50577a.arcTo(this.f50578b, 0.0f, 90.0f, false);
        }
        this.f50577a.lineTo((pointFH2.x - f10) + fQ, pointFH2.y + f11);
        if (fQ > 0.0f) {
            RectF rectF2 = this.f50578b;
            float f15 = pointFH2.x;
            float f16 = pointFH2.y;
            float f17 = fQ * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f50577a.arcTo(this.f50578b, 90.0f, 90.0f, false);
        }
        this.f50577a.lineTo(pointFH2.x - f10, (pointFH2.y - f11) + fQ);
        if (fQ > 0.0f) {
            RectF rectF3 = this.f50578b;
            float f18 = pointFH2.x;
            float f19 = pointFH2.y;
            float f20 = fQ * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f50577a.arcTo(this.f50578b, 180.0f, 90.0f, false);
        }
        this.f50577a.lineTo((pointFH2.x + f10) - fQ, pointFH2.y - f11);
        if (fQ > 0.0f) {
            RectF rectF4 = this.f50578b;
            float f21 = pointFH2.x;
            float f22 = fQ * 2.0f;
            float f23 = pointFH2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f50577a.arcTo(this.f50578b, 270.0f, 90.0f, false);
        }
        this.f50577a.close();
        this.f50585i.b(this.f50577a);
        this.f50587k = true;
        return this.f50577a;
    }
}
