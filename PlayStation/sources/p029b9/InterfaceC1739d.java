package p029b9;

import java.util.Set;
import p199m9.b;

/* JADX INFO: renamed from: b9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComponentContainer.java */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1739d {
    default <T> T a(Class<T> cls) {
        return (T) c(D.b(cls));
    }

    <T> b<Set<T>> b(D<T> d10);

    default <T> T c(D<T> d10) {
        b<T> bVarG = g(d10);
        if (bVarG == null) {
            return null;
        }
        return bVarG.get();
    }

    default <T> b<T> d(Class<T> cls) {
        return g(D.b(cls));
    }

    default <T> Set<T> e(Class<T> cls) {
        return f(D.b(cls));
    }

    default <T> Set<T> f(D<T> d10) {
        return b(d10).get();
    }

    <T> b<T> g(D<T> d10);
}
