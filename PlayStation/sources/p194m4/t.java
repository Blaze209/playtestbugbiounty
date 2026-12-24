package p194m4;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p239p4.j;
import p284s4.k;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set<j<?>> f40228q = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.f40228q.clear();
    }

    public List<j<?>> d() {
        return k.j(this.f40228q);
    }

    public void k(j<?> jVar) {
        this.f40228q.add(jVar);
    }

    public void l(j<?> jVar) {
        this.f40228q.remove(jVar);
    }

    @Override // p194m4.m
    public void onDestroy() {
        Iterator it = k.j(this.f40228q).iterator();
        while (it.hasNext()) {
            ((j) it.next()).onDestroy();
        }
    }

    @Override // p194m4.m
    public void onStart() {
        Iterator it = k.j(this.f40228q).iterator();
        while (it.hasNext()) {
            ((j) it.next()).onStart();
        }
    }

    @Override // p194m4.m
    public void onStop() {
        Iterator it = k.j(this.f40228q).iterator();
        while (it.hasNext()) {
            ((j) it.next()).onStop();
        }
    }
}
