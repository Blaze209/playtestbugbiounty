package Td;

import Vc.InterfaceC1186z;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface f {

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a {
        public static String a(f fVar, InterfaceC1186z functionDescriptor) {
            kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
            if (fVar.a(functionDescriptor)) {
                return null;
            }
            return fVar.getDescription();
        }
    }

    boolean a(InterfaceC1186z interfaceC1186z);

    String b(InterfaceC1186z interfaceC1186z);

    String getDescription();
}
