package Uc;

import Md.AbstractC0880f0;
import Md.z0;
import Vc.InterfaceC1166e;
import Vc.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: mappingUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y {
    public static final z0 a(InterfaceC1166e from, InterfaceC1166e to) {
        kotlin.jvm.internal.l.g(from, "from");
        kotlin.jvm.internal.l.g(to, "to");
        from.v().size();
        to.v().size();
        z0.a aVar = z0.f6221c;
        List<n0> listV = from.v();
        kotlin.jvm.internal.l.f(listV, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(listV, 10));
        Iterator<T> it = listV.iterator();
        while (it.hasNext()) {
            arrayList.add(((n0) it.next()).l());
        }
        List<n0> listV2 = to.v();
        kotlin.jvm.internal.l.f(listV2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(C3181o.w(listV2, 10));
        Iterator<T> it2 = listV2.iterator();
        while (it2.hasNext()) {
            AbstractC0880f0 abstractC0880f0T = ((n0) it2.next()).t();
            kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
            arrayList2.add(Rd.d.d(abstractC0880f0T));
        }
        return z0.a.e(aVar, I.s(C3181o.W0(arrayList, arrayList2)), false, 2, null);
    }
}
