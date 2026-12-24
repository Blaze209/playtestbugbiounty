package G;

import A.U0;
import A.Z;

/* JADX INFO: compiled from: TargetConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface m<T> extends U0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Z.a<String> f2670H = Z.a.a("camerax.core.target.name", String.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final Z.a<Class<?>> f2671I = Z.a.a("camerax.core.target.class", Class.class);

    default String C(String str) {
        return (String) h(f2670H, str);
    }

    default String J() {
        return (String) f(f2670H);
    }
}
