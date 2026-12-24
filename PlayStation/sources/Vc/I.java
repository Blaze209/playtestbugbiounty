package Vc;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ModuleDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface I extends InterfaceC1174m {

    /* JADX INFO: compiled from: ModuleDescriptor.kt */
    public static final class a {
        public static <R, D> R a(I i10, InterfaceC1176o<R, D> visitor, D d10) {
            kotlin.jvm.internal.l.g(visitor, "visitor");
            return visitor.i(i10, d10);
        }

        public static InterfaceC1174m b(I i10) {
            return null;
        }
    }

    W W(p323ud.c cVar);

    Collection<p323ud.c> k(p323ud.c cVar, Function1<? super p323ud.f, Boolean> function1);

    Sc.j q();

    List<I> q0();

    <T> T r0(H<T> h10);

    boolean z(I i10);
}
