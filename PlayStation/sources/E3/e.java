package E3;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements o<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<L3.a<PointF>> f2013a;

    public e(List<L3.a<PointF>> list) {
        this.f2013a = list;
    }

    @Override // E3.o
    public boolean i() {
        return this.f2013a.size() == 1 && this.f2013a.get(0).i();
    }

    @Override // E3.o
    public A3.a<PointF, PointF> j() {
        return this.f2013a.get(0).i() ? new A3.k(this.f2013a) : new A3.j(this.f2013a);
    }

    @Override // E3.o
    public List<L3.a<PointF>> k() {
        return this.f2013a;
    }
}
