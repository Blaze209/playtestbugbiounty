package A3;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<F3.o, Path>> f485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a<Integer, Integer>> f486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<F3.i> f487c;

    public h(List<F3.i> list) {
        this.f487c = list;
        this.f485a = new ArrayList(list.size());
        this.f486b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f485a.add(list.get(i10).b().j());
            this.f486b.add(list.get(i10).c().j());
        }
    }

    public List<a<F3.o, Path>> a() {
        return this.f485a;
    }

    public List<F3.i> b() {
        return this.f487c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f486b;
    }
}
