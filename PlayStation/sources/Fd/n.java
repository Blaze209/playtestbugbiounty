package Fd;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ResolutionScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface n {

    /* JADX INFO: compiled from: ResolutionScope.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Collection a(n nVar, d dVar, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i10 & 1) != 0) {
                dVar = d.f2571o;
            }
            if ((i10 & 2) != 0) {
                function1 = k.f2597a.c();
            }
            return nVar.e(dVar, function1);
        }
    }

    Collection<InterfaceC1174m> e(d dVar, Function1<? super p323ud.f, Boolean> function1);

    InterfaceC1169h g(p323ud.f fVar, p065dd.b bVar);
}
