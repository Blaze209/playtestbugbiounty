package p383yd;

import A.D0;
import Vc.InterfaceC1162a;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.C3181o;

/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> b(Collection<? extends H> collection, Function1<? super H, ? extends InterfaceC1162a> descriptorByHandle) {
        l.g(collection, "<this>");
        l.g(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        Wd.l lVarA = Wd.l.f10459v.a();
        while (!linkedList.isEmpty()) {
            Object objG0 = C3181o.g0(linkedList);
            Wd.l lVarA2 = Wd.l.f10459v.a();
            Collection<D0.a> collectionQ = o.q(objG0, linkedList, descriptorByHandle, new q(lVarA2));
            l.f(collectionQ, "extractMembersOverridableInBothWays(...)");
            if (collectionQ.size() == 1 && lVarA2.isEmpty()) {
                Object objC0 = C3181o.C0(collectionQ);
                l.f(objC0, "single(...)");
                lVarA.add(objC0);
            } else {
                D0.b bVar = (Object) o.L(collectionQ, descriptorByHandle);
                InterfaceC1162a interfaceC1162aInvoke = descriptorByHandle.invoke(bVar);
                for (D0.a aVar : collectionQ) {
                    l.d(aVar);
                    if (!o.B(interfaceC1162aInvoke, descriptorByHandle.invoke(aVar))) {
                        lVarA2.add(aVar);
                    }
                }
                if (!lVarA2.isEmpty()) {
                    lVarA.addAll(lVarA2);
                }
                lVarA.add(bVar);
            }
        }
        return lVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E c(Wd.l lVar, Object obj) {
        l.d(obj);
        lVar.add(obj);
        return E.f45250a;
    }
}
