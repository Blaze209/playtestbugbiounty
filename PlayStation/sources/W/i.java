package W;

import A.InterfaceC0628m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: VideoValidatedEncoderProfilesProxy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements InterfaceC0628m0 {
    public static i h(int i10, int i11, List<InterfaceC0628m0.a> list, List<InterfaceC0628m0.c> list2) {
        p340w0.f.b(!list2.isEmpty(), "Should contain at least one VideoProfile.");
        return new a(i10, i11, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)), !list.isEmpty() ? list.get(0) : null, list2.get(0));
    }

    public static i i(InterfaceC0628m0 interfaceC0628m0) {
        return h(interfaceC0628m0.a(), interfaceC0628m0.b(), interfaceC0628m0.c(), interfaceC0628m0.d());
    }

    public abstract InterfaceC0628m0.a j();

    public abstract InterfaceC0628m0.c k();
}
