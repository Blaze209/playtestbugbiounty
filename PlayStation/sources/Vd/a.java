package Vd;

import Wd.k;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: scopeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Collection<T> a(Collection<? extends T> collection, Collection<? extends T> collection2) {
        l.g(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == 0) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static final k<Fd.k> b(Iterable<? extends Fd.k> scopes) {
        l.g(scopes, "scopes");
        k<Fd.k> kVar = new k<>();
        for (Fd.k kVar2 : scopes) {
            Fd.k kVar3 = kVar2;
            if (kVar3 != null && kVar3 != Fd.k.b.f2600b) {
                kVar.add(kVar2);
            }
        }
        return kVar;
    }
}
