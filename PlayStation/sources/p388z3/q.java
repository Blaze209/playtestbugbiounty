package p388z3;

import A3.a;
import F3.n;
import F3.o;
import G3.b;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p358x3.L;

/* JADX INFO: compiled from: RoundedCornersContent.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements s, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L f50598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a<Float, Float> f50600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f50601d;

    public q(L l10, b bVar, n nVar) {
        this.f50598a = l10;
        this.f50599b = nVar.c();
        a<Float, Float> aVarJ = nVar.b().j();
        this.f50600c = aVarJ;
        bVar.i(aVarJ);
        aVarJ.a(this);
    }

    private static int d(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    private static int e(int i10, int i11) {
        return i10 - (d(i10, i11) * i11);
    }

    private o i(o oVar) {
        List<D3.a> listA = oVar.a();
        boolean zD = oVar.d();
        int size = listA.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            D3.a aVar = listA.get(size);
            D3.a aVar2 = listA.get(e(size - 1, listA.size()));
            PointF pointFC = (size != 0 || zD) ? aVar2.c() : oVar.b();
            i10 = (((size != 0 || zD) ? aVar2.b() : pointFC).equals(pointFC) && aVar.a().equals(pointFC) && !(!oVar.d() && (size == 0 || size == listA.size() - 1))) ? i10 + 2 : i10 + 1;
            size--;
        }
        o oVar2 = this.f50601d;
        if (oVar2 == null || oVar2.a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new D3.a());
            }
            this.f50601d = new o(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f50601d.e(zD);
        return this.f50601d;
    }

    @Override // A3.a.b
    public void a() {
        this.f50598a.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    @Override // p388z3.s
    public o b(o oVar) {
        boolean z10;
        List<D3.a> listA = oVar.a();
        if (listA.size() <= 2) {
            return oVar;
        }
        float fFloatValue = this.f50600c.h().floatValue();
        if (fFloatValue == 0.0f) {
            return oVar;
        }
        o oVarI = i(oVar);
        oVarI.f(oVar.b().x, oVar.b().y);
        List<D3.a> listA2 = oVarI.a();
        boolean zD = oVar.d();
        int i10 = 0;
        int i11 = 0;
        while (i10 < listA.size()) {
            D3.a aVar = listA.get(i10);
            D3.a aVar2 = listA.get(e(i10 - 1, listA.size()));
            D3.a aVar3 = listA.get(e(i10 - 2, listA.size()));
            PointF pointFC = (i10 != 0 || zD) ? aVar2.c() : oVar.b();
            PointF pointFB = (i10 != 0 || zD) ? aVar2.b() : pointFC;
            PointF pointFA = aVar.a();
            PointF pointFC2 = aVar3.c();
            PointF pointFC3 = aVar.c();
            if (oVar.d()) {
                z10 = false;
            } else {
                z10 = true;
                if (i10 != 0 && i10 != listA.size() - 1) {
                    z10 = false;
                }
            }
            if (pointFB.equals(pointFC) && pointFA.equals(pointFC) && !z10) {
                float f10 = pointFC.x;
                float f11 = f10 - pointFC2.x;
                float f12 = pointFC.y;
                float f13 = f12 - pointFC2.y;
                float f14 = pointFC3.x - f10;
                float f15 = pointFC3.y - f12;
                float fHypot = (float) Math.hypot(f11, f13);
                float fHypot2 = (float) Math.hypot(f14, f15);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f16 = pointFC.x;
                float f17 = ((pointFC2.x - f16) * fMin) + f16;
                float f18 = pointFC.y;
                float f19 = ((pointFC2.y - f18) * fMin) + f18;
                float f20 = ((pointFC3.x - f16) * fMin2) + f16;
                float f21 = ((pointFC3.y - f18) * fMin2) + f18;
                float f22 = f17 - ((f17 - f16) * 0.5519f);
                float f23 = f19 - ((f19 - f18) * 0.5519f);
                float f24 = f20 - ((f20 - f16) * 0.5519f);
                float f25 = f21 - ((f21 - f18) * 0.5519f);
                D3.a aVar4 = listA2.get(e(i11 - 1, listA2.size()));
                D3.a aVar5 = listA2.get(i11);
                aVar4.e(f17, f19);
                aVar4.f(f17, f19);
                if (i10 == 0) {
                    oVarI.f(f17, f19);
                }
                aVar5.d(f22, f23);
                D3.a aVar6 = listA2.get(i11 + 1);
                aVar5.e(f24, f25);
                aVar5.f(f20, f21);
                aVar6.d(f20, f21);
                i11 += 2;
            } else {
                D3.a aVar7 = listA2.get(e(i11 - 1, listA2.size()));
                D3.a aVar8 = listA2.get(i11);
                aVar7.e(aVar2.b().x, aVar2.b().y);
                aVar7.f(aVar2.c().x, aVar2.c().y);
                aVar8.d(aVar.a().x, aVar.a().y);
                i11++;
            }
            i10++;
            listA = listA;
        }
        return oVarI;
    }

    public a<Float, Float> g() {
        return this.f50600c;
    }

    @Override // p388z3.c
    public void c(List<c> list, List<c> list2) {
    }
}
