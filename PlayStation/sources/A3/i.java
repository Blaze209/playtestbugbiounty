package A3;

import android.graphics.Path;
import android.graphics.PointF;
import p358x3.C3296k;

/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends L3.a<PointF> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f488q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final L3.a<PointF> f489r;

    public i(C3296k c3296k, L3.a<PointF> aVar) {
        super(c3296k, aVar.f5562b, aVar.f5563c, aVar.f5564d, aVar.f5565e, aVar.f5566f, aVar.f5567g, aVar.f5568h);
        this.f489r = aVar;
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        T t10;
        T t11;
        T t12 = this.f5563c;
        boolean z10 = (t12 == 0 || (t11 = this.f5562b) == 0 || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) ? false : true;
        T t13 = this.f5562b;
        if (t13 == 0 || (t10 = this.f5563c) == 0 || z10) {
            return;
        }
        L3.a<PointF> aVar = this.f489r;
        this.f488q = K3.j.d((PointF) t13, (PointF) t10, aVar.f5575o, aVar.f5576p);
    }

    Path k() {
        return this.f488q;
    }
}
