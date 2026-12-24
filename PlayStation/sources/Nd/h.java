package Nd;

import Md.U;
import Vc.H;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final H<t<C>> f6349a = new H<>("KotlinTypeRefiner");

    public static final H<t<C>> a() {
        return f6349a;
    }

    public static final List<U> b(g gVar, Iterable<? extends U> types) {
        kotlin.jvm.internal.l.g(gVar, "<this>");
        kotlin.jvm.internal.l.g(types, "types");
        ArrayList arrayList = new ArrayList(C3181o.w(types, 10));
        Iterator<? extends U> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.a(it.next()));
        }
        return arrayList;
    }
}
