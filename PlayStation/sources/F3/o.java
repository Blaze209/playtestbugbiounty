package F3;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<D3.a> f2441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f2442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2443c;

    public o(PointF pointF, boolean z10, List<D3.a> list) {
        this.f2442b = pointF;
        this.f2443c = z10;
        this.f2441a = new ArrayList(list);
    }

    public List<D3.a> a() {
        return this.f2441a;
    }

    public PointF b() {
        return this.f2442b;
    }

    public void c(o oVar, o oVar2, float f10) {
        if (this.f2442b == null) {
            this.f2442b = new PointF();
        }
        this.f2443c = oVar.d() || oVar2.d();
        if (oVar.a().size() != oVar2.a().size()) {
            K3.d.c("Curves must have the same number of control points. Shape 1: " + oVar.a().size() + "\tShape 2: " + oVar2.a().size());
        }
        int iMin = Math.min(oVar.a().size(), oVar2.a().size());
        if (this.f2441a.size() < iMin) {
            for (int size = this.f2441a.size(); size < iMin; size++) {
                this.f2441a.add(new D3.a());
            }
        } else if (this.f2441a.size() > iMin) {
            for (int size2 = this.f2441a.size() - 1; size2 >= iMin; size2--) {
                List<D3.a> list = this.f2441a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = oVar.b();
        PointF pointFB2 = oVar2.b();
        f(K3.i.i(pointFB.x, pointFB2.x, f10), K3.i.i(pointFB.y, pointFB2.y, f10));
        for (int size3 = this.f2441a.size() - 1; size3 >= 0; size3--) {
            D3.a aVar = oVar.a().get(size3);
            D3.a aVar2 = oVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.f2441a.get(size3).d(K3.i.i(pointFA.x, pointFA2.x, f10), K3.i.i(pointFA.y, pointFA2.y, f10));
            this.f2441a.get(size3).e(K3.i.i(pointFB3.x, pointFB4.x, f10), K3.i.i(pointFB3.y, pointFB4.y, f10));
            this.f2441a.get(size3).f(K3.i.i(pointFC.x, pointFC2.x, f10), K3.i.i(pointFC.y, pointFC2.y, f10));
        }
    }

    public boolean d() {
        return this.f2443c;
    }

    public void e(boolean z10) {
        this.f2443c = z10;
    }

    public void f(float f10, float f11) {
        if (this.f2442b == null) {
            this.f2442b = new PointF();
        }
        this.f2442b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f2441a.size() + "closed=" + this.f2443c + '}';
    }

    public o() {
        this.f2441a = new ArrayList();
    }
}
