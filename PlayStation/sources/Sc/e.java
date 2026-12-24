package Sc;

import Vc.InterfaceC1166e;
import java.util.Set;
import p277rc.C3181o;

/* JADX INFO: compiled from: CompanionObjectMappingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final boolean a(d dVar, InterfaceC1166e classDescriptor) {
        kotlin.jvm.internal.l.g(dVar, "<this>");
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        if (p383yd.i.x(classDescriptor)) {
            Set<p323ud.b> setB = dVar.b();
            p323ud.b bVarN = Cd.e.n(classDescriptor);
            if (C3181o.Y(setB, bVarN != null ? bVarN.e() : null)) {
                return true;
            }
        }
        return false;
    }
}
