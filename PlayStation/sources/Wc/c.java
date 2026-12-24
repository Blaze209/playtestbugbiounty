package Wc;

import Md.U;
import Vc.InterfaceC1166e;
import Vc.i0;
import java.util.Map;

/* JADX INFO: compiled from: AnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: AnnotationDescriptor.kt */
    public static final class a {
        public static p323ud.c a(c cVar) {
            InterfaceC1166e interfaceC1166eL = Cd.e.l(cVar);
            if (interfaceC1166eL == null) {
                return null;
            }
            if (Od.l.m(interfaceC1166eL)) {
                interfaceC1166eL = null;
            }
            if (interfaceC1166eL != null) {
                return Cd.e.k(interfaceC1166eL);
            }
            return null;
        }
    }

    Map<p323ud.f, Ad.g<?>> a();

    p323ud.c d();

    U getType();

    i0 j();
}
