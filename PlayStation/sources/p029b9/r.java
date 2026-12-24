package p029b9;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: DependencyCycleException.java */
/* JADX INFO: loaded from: classes2.dex */
public class r extends s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<C1738c<?>> f22020q;

    public r(List<C1738c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f22020q = list;
    }
}
