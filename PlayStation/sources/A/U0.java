package A;

import java.util.Set;

/* JADX INFO: compiled from: ReadableConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface U0 extends Z {
    @Override // A.Z
    default void a(String str, Z.b bVar) {
        p().a(str, bVar);
    }

    @Override // A.Z
    default boolean b(Z.a<?> aVar) {
        return p().b(aVar);
    }

    @Override // A.Z
    default Set<Z.a<?>> c() {
        return p().c();
    }

    @Override // A.Z
    default Set<Z.c> d(Z.a<?> aVar) {
        return p().d(aVar);
    }

    @Override // A.Z
    default <ValueT> ValueT e(Z.a<ValueT> aVar, Z.c cVar) {
        return (ValueT) p().e(aVar, cVar);
    }

    @Override // A.Z
    default <ValueT> ValueT f(Z.a<ValueT> aVar) {
        return (ValueT) p().f(aVar);
    }

    @Override // A.Z
    default Z.c g(Z.a<?> aVar) {
        return p().g(aVar);
    }

    @Override // A.Z
    default <ValueT> ValueT h(Z.a<ValueT> aVar, ValueT valuet) {
        return (ValueT) p().h(aVar, valuet);
    }

    Z p();
}
