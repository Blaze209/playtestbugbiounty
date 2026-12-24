package Md;

import Vc.InterfaceC1174m;

/* JADX INFO: compiled from: TypeAttributeTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface t0 {

    /* JADX INFO: compiled from: TypeAttributeTranslator.kt */
    public static final class a {
        public static /* synthetic */ u0 a(t0 t0Var, Wc.h hVar, y0 y0Var, InterfaceC1174m interfaceC1174m, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i10 & 2) != 0) {
                y0Var = null;
            }
            if ((i10 & 4) != 0) {
                interfaceC1174m = null;
            }
            return t0Var.a(hVar, y0Var, interfaceC1174m);
        }
    }

    u0 a(Wc.h hVar, y0 y0Var, InterfaceC1174m interfaceC1174m);
}
