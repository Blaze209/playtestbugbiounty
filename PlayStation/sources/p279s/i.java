package p279s;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import p340w0.f;
import p354x.C;

/* JADX INFO: compiled from: DynamicRangesCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class i implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f45895a = new g(new i());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<C> f45896b = Collections.singleton(C.f48430d);

    i() {
    }

    @Override // s.g.a
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // s.g.a
    public Set<C> b() {
        return f45896b;
    }

    @Override // s.g.a
    public Set<C> c(C c10) {
        f.b(C.f48430d.equals(c10), "DynamicRange is not supported: " + c10);
        return f45896b;
    }
}
