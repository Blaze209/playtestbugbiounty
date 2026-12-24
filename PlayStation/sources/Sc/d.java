package Sc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p277rc.C3181o;

/* JADX INFO: compiled from: CompanionObjectMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8231a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<p323ud.b> f8232b;

    static {
        Set<m> set = m.f8263y;
        ArrayList arrayList = new ArrayList(C3181o.w(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(p.c((m) it.next()));
        }
        List listA0 = C3181o.A0(C3181o.A0(C3181o.A0(arrayList, p.a.f8372h.l()), p.a.f8376j.l()), p.a.f8394s.l());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ud.b.a aVar = p323ud.b.f47541d;
        Iterator it2 = listA0.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(aVar.c((p323ud.c) it2.next()));
        }
        f8232b = linkedHashSet;
    }

    private d() {
    }

    public final Set<p323ud.b> a() {
        return f8232b;
    }

    public final Set<p323ud.b> b() {
        return f8232b;
    }
}
