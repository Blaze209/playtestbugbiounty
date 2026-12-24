package A;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: classes.dex */
public interface Z {

    /* JADX INFO: compiled from: Config.java */
    public static abstract class a<T> {
        a() {
        }

        public static <T> a<T> a(String str, Class<?> cls) {
            return b(str, cls, null);
        }

        public static <T> a<T> b(String str, Class<?> cls, Object obj) {
            return new C0609d(str, cls, obj);
        }

        public abstract String c();

        public abstract Object d();

        public abstract Class<T> e();
    }

    /* JADX INFO: compiled from: Config.java */
    public interface b {
        boolean a(a<?> aVar);
    }

    /* JADX INFO: compiled from: Config.java */
    public enum c {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    static boolean O(c cVar, c cVar2) {
        c cVar3 = c.REQUIRED;
        return cVar == cVar3 && cVar2 == cVar3;
    }

    static Z a0(Z z10, Z z11) {
        if (z10 == null && z11 == null) {
            return L0.c0();
        }
        G0 g10 = z11 != null ? G0.g0(z11) : G0.f0();
        if (z10 != null) {
            Iterator<a<?>> it = z10.c().iterator();
            while (it.hasNext()) {
                l(g10, z11, z10, it.next());
            }
        }
        return L0.d0(g10);
    }

    static void l(G0 g10, Z z10, Z z11, a<?> aVar) {
        if (!Objects.equals(aVar, InterfaceC0643u0.f386s)) {
            g10.D(aVar, z11.g(aVar), z11.f(aVar));
            return;
        }
        O.c cVar = (O.c) z11.h(aVar, null);
        g10.D(aVar, z11.g(aVar), D.p.a((O.c) z10.h(aVar, null), cVar));
    }

    void a(String str, b bVar);

    boolean b(a<?> aVar);

    Set<a<?>> c();

    Set<c> d(a<?> aVar);

    <ValueT> ValueT e(a<ValueT> aVar, c cVar);

    <ValueT> ValueT f(a<ValueT> aVar);

    c g(a<?> aVar);

    <ValueT> ValueT h(a<ValueT> aVar, ValueT valuet);
}
