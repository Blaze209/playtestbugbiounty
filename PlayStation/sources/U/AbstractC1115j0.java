package U;

import A.C0606b0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: U.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StreamInfo.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1115j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AbstractC1115j0 f9245a = d(0, a.INACTIVE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Set<Integer> f9246b = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final A.J0<AbstractC1115j0> f9247c = C0606b0.g(d(0, a.ACTIVE));

    /* JADX INFO: renamed from: U.j0$a */
    /* JADX INFO: compiled from: StreamInfo.java */
    enum a {
        ACTIVE,
        INACTIVE
    }

    AbstractC1115j0() {
    }

    static AbstractC1115j0 d(int i10, a aVar) {
        return new C1119m(i10, aVar, null);
    }

    static AbstractC1115j0 e(int i10, a aVar, x.J0.h hVar) {
        return new C1119m(i10, aVar, hVar);
    }

    public abstract int a();

    public abstract x.J0.h b();

    public abstract a c();
}
