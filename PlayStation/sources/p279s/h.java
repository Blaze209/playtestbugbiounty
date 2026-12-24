package p279s;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p340w0.f;
import p354x.C;

/* JADX INFO: compiled from: DynamicRangesCompatApi33Impl.java */
/* JADX INFO: loaded from: classes.dex */
class h implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicRangeProfiles f45894a;

    h(Object obj) {
        this.f45894a = (DynamicRangeProfiles) obj;
    }

    private Long d(C c10) {
        return d.a(c10, this.f45894a);
    }

    private static Set<C> e(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(f(it.next().longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static C f(long j10) {
        return (C) f.h(d.b(j10), "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
    }

    @Override // s.g.a
    public DynamicRangeProfiles a() {
        return this.f45894a;
    }

    @Override // s.g.a
    public Set<C> b() {
        return e(this.f45894a.getSupportedProfiles());
    }

    @Override // s.g.a
    public Set<C> c(C c10) {
        Long lD = d(c10);
        f.b(lD != null, "DynamicRange is not supported: " + c10);
        return e(this.f45894a.getProfileCaptureRequestConstraints(lD.longValue()));
    }
}
