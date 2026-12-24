package W;

import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p354x.C;

/* JADX INFO: compiled from: DynamicRangeMatchedEncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements InterfaceC0626l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0626l0 f10178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f10179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, InterfaceC0628m0> f10180e = new HashMap();

    public e(InterfaceC0626l0 interfaceC0626l0, C c10) {
        this.f10178c = interfaceC0626l0;
        this.f10179d = c10;
    }

    private static InterfaceC0628m0 c(InterfaceC0628m0 interfaceC0628m0, C c10) {
        if (interfaceC0628m0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0628m0.c cVar : interfaceC0628m0.d()) {
            if (p036c0.b.f(cVar, c10)) {
                arrayList.add(cVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InterfaceC0628m0.b.h(interfaceC0628m0.a(), interfaceC0628m0.b(), interfaceC0628m0.c(), arrayList);
    }

    private InterfaceC0628m0 d(int i10) {
        if (this.f10180e.containsKey(Integer.valueOf(i10))) {
            return this.f10180e.get(Integer.valueOf(i10));
        }
        if (!this.f10178c.a(i10)) {
            return null;
        }
        InterfaceC0628m0 interfaceC0628m0C = c(this.f10178c.b(i10), this.f10179d);
        this.f10180e.put(Integer.valueOf(i10), interfaceC0628m0C);
        return interfaceC0628m0C;
    }

    @Override // A.InterfaceC0626l0
    public boolean a(int i10) {
        return this.f10178c.a(i10) && d(i10) != null;
    }

    @Override // A.InterfaceC0626l0
    public InterfaceC0628m0 b(int i10) {
        return d(i10);
    }
}
