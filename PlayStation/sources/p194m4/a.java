package p194m4;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p284s4.k;

/* JADX INFO: compiled from: ActivityFragmentLifecycle.java */
/* JADX INFO: loaded from: classes.dex */
class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<m> f40192a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40194c;

    a() {
    }

    @Override // p194m4.l
    public void a(m mVar) {
        this.f40192a.remove(mVar);
    }

    @Override // p194m4.l
    public void b(m mVar) {
        this.f40192a.add(mVar);
        if (this.f40194c) {
            mVar.onDestroy();
        } else if (this.f40193b) {
            mVar.onStart();
        } else {
            mVar.onStop();
        }
    }

    void c() {
        this.f40194c = true;
        Iterator it = k.j(this.f40192a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onDestroy();
        }
    }

    void d() {
        this.f40193b = true;
        Iterator it = k.j(this.f40192a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onStart();
        }
    }

    void e() {
        this.f40193b = false;
        Iterator it = k.j(this.f40192a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onStop();
        }
    }
}
