package p383yd;

import Vc.C1180t;
import Vc.InterfaceC1163b;
import java.util.Collection;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: VisibilityUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x {
    public static final InterfaceC1163b a(Collection<? extends InterfaceC1163b> descriptors) {
        Integer numD;
        l.g(descriptors, "descriptors");
        descriptors.isEmpty();
        InterfaceC1163b interfaceC1163b = null;
        for (InterfaceC1163b interfaceC1163b2 : descriptors) {
            if (interfaceC1163b == null || ((numD = C1180t.d(interfaceC1163b.getVisibility(), interfaceC1163b2.getVisibility())) != null && numD.intValue() < 0)) {
                interfaceC1163b = interfaceC1163b2;
            }
        }
        l.d(interfaceC1163b);
        return interfaceC1163b;
    }
}
