package A;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiValueSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class E0<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<C> f24a = new HashSet();

    public void a(List<C> list) {
        this.f24a.addAll(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract E0<C> clone();

    public List<C> c() {
        return Collections.unmodifiableList(new ArrayList(this.f24a));
    }
}
