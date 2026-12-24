package E3;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatableSplitDimensionPathValue.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements o<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2015b;

    public i(b bVar, b bVar2) {
        this.f2014a = bVar;
        this.f2015b = bVar2;
    }

    @Override // E3.o
    public boolean i() {
        return this.f2014a.i() && this.f2015b.i();
    }

    @Override // E3.o
    public A3.a<PointF, PointF> j() {
        return new A3.n(this.f2014a.j(), this.f2015b.j());
    }

    @Override // E3.o
    public List<L3.a<PointF>> k() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
