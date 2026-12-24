package Vc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: PackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class U {
    public static final void a(P p10, p323ud.c fqName, Collection<O> packageFragments) {
        kotlin.jvm.internal.l.g(p10, "<this>");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(packageFragments, "packageFragments");
        if (p10 instanceof V) {
            ((V) p10).b(fqName, packageFragments);
        } else {
            packageFragments.addAll(p10.a(fqName));
        }
    }

    public static final boolean b(P p10, p323ud.c fqName) {
        kotlin.jvm.internal.l.g(p10, "<this>");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return p10 instanceof V ? ((V) p10).c(fqName) : c(p10, fqName).isEmpty();
    }

    public static final List<O> c(P p10, p323ud.c fqName) {
        kotlin.jvm.internal.l.g(p10, "<this>");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        a(p10, fqName, arrayList);
        return arrayList;
    }
}
