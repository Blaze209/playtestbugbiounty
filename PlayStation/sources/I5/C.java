package I5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: StagingArea.java */
/* JADX INFO: loaded from: classes2.dex */
public class C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f3706b = C.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<F4.d, O5.j> f3707a = new HashMap();

    private C() {
    }

    public static C d() {
        return new C();
    }

    private synchronized void e() {
        M4.a.y(f3706b, "Count = %d", Integer.valueOf(this.f3707a.size()));
    }

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f3707a.values());
            this.f3707a.clear();
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            O5.j jVar = (O5.j) arrayList.get(i10);
            if (jVar != null) {
                jVar.close();
            }
        }
    }

    public synchronized boolean b(F4.d dVar) {
        L4.k.g(dVar);
        if (!this.f3707a.containsKey(dVar)) {
            return false;
        }
        O5.j jVar = this.f3707a.get(dVar);
        synchronized (jVar) {
            if (O5.j.Y0(jVar)) {
                return true;
            }
            this.f3707a.remove(dVar);
            M4.a.H(f3706b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(jVar)), dVar.getAnimationUriString(), Integer.valueOf(System.identityHashCode(dVar)));
            return false;
        }
    }

    public synchronized O5.j c(F4.d dVar) {
        L4.k.g(dVar);
        O5.j jVarC = this.f3707a.get(dVar);
        if (jVarC != null) {
            synchronized (jVarC) {
                if (!O5.j.Y0(jVarC)) {
                    this.f3707a.remove(dVar);
                    M4.a.H(f3706b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(jVarC)), dVar.getAnimationUriString(), Integer.valueOf(System.identityHashCode(dVar)));
                    return null;
                }
                jVarC = O5.j.c(jVarC);
            }
        }
        return jVarC;
    }

    public synchronized void f(F4.d dVar, O5.j jVar) {
        L4.k.g(dVar);
        L4.k.b(Boolean.valueOf(O5.j.Y0(jVar)));
        O5.j.p(this.f3707a.put(dVar, O5.j.c(jVar)));
        e();
    }

    public boolean g(F4.d dVar) {
        O5.j jVarRemove;
        L4.k.g(dVar);
        synchronized (this) {
            jVarRemove = this.f3707a.remove(dVar);
        }
        if (jVarRemove == null) {
            return false;
        }
        try {
            return jVarRemove.V0();
        } finally {
            jVarRemove.close();
        }
    }

    public synchronized boolean h(F4.d dVar, O5.j jVar) {
        L4.k.g(dVar);
        L4.k.g(jVar);
        L4.k.b(Boolean.valueOf(O5.j.Y0(jVar)));
        O5.j jVar2 = this.f3707a.get(dVar);
        if (jVar2 == null) {
            return false;
        }
        P4.a<O4.h> aVarA = jVar2.A();
        P4.a<O4.h> aVarA2 = jVar.A();
        if (aVarA != null && aVarA2 != null) {
            try {
                if (aVarA.m0() == aVarA2.m0()) {
                    this.f3707a.remove(dVar);
                    P4.a.i0(aVarA2);
                    P4.a.i0(aVarA);
                    O5.j.p(jVar2);
                    e();
                    return true;
                }
            } catch (Throwable th) {
                P4.a.i0(aVarA2);
                P4.a.i0(aVarA);
                O5.j.p(jVar2);
                throw th;
            }
        }
        P4.a.i0(aVarA2);
        P4.a.i0(aVarA);
        O5.j.p(jVar2);
        return false;
    }
}
