package androidx.work.impl;

import L2.WorkGenerationalId;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Processor.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements InterfaceC1704e, androidx.work.impl.foreground.a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f21391F = G2.i.i("Processor");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List<t> f21393B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Context f21398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.work.a f21399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private N2.b f21400w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private WorkDatabase f21401x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Map<String, K> f21403z = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Map<String, K> f21402y = new HashMap();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Set<String> f21394C = new HashSet();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final List<InterfaceC1704e> f21395D = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PowerManager.WakeLock f21397q = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Object f21396E = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Map<String, Set<v>> f21392A = new HashMap();

    /* JADX INFO: compiled from: Processor.java */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private InterfaceC1704e f21404q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final WorkGenerationalId f21405u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private com.google.common.util.concurrent.q<Boolean> f21406v;

        a(InterfaceC1704e interfaceC1704e, WorkGenerationalId workGenerationalId, com.google.common.util.concurrent.q<Boolean> qVar) {
            this.f21404q = interfaceC1704e;
            this.f21405u = workGenerationalId;
            this.f21406v = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.f21406v.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f21404q.l(this.f21405u, zBooleanValue);
        }
    }

    public r(Context context, androidx.work.a aVar, N2.b bVar, WorkDatabase workDatabase, List<t> list) {
        this.f21398u = context;
        this.f21399v = aVar;
        this.f21400w = bVar;
        this.f21401x = workDatabase;
        this.f21393B = list;
    }

    private static boolean i(String str, K k10) {
        if (k10 == null) {
            G2.i.e().a(f21391F, "WorkerWrapper could not be found for " + str);
            return false;
        }
        k10.g();
        G2.i.e().a(f21391F, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ L2.u m(ArrayList arrayList, String str) {
        arrayList.addAll(this.f21401x.K().b(str));
        return this.f21401x.J().q(str);
    }

    private void o(final WorkGenerationalId workGenerationalId, final boolean z10) {
        this.f21400w.a().execute(new Runnable() { // from class: androidx.work.impl.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f21388q.l(workGenerationalId, z10);
            }
        });
    }

    private void s() {
        synchronized (this.f21396E) {
            try {
                if (this.f21402y.isEmpty()) {
                    try {
                        this.f21398u.startService(androidx.work.impl.foreground.b.g(this.f21398u));
                    } catch (Throwable th) {
                        G2.i.e().d(f21391F, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f21397q;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f21397q = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.InterfaceC1704e
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void l(WorkGenerationalId workGenerationalId, boolean z10) {
        synchronized (this.f21396E) {
            try {
                K k10 = this.f21403z.get(workGenerationalId.getWorkSpecId());
                if (k10 != null && workGenerationalId.equals(k10.d())) {
                    this.f21403z.remove(workGenerationalId.getWorkSpecId());
                }
                G2.i.e().a(f21391F, getClass().getSimpleName() + " " + workGenerationalId.getWorkSpecId() + " executed; reschedule = " + z10);
                Iterator<InterfaceC1704e> it = this.f21395D.iterator();
                while (it.hasNext()) {
                    it.next().l(workGenerationalId, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void b(String str) {
        synchronized (this.f21396E) {
            this.f21402y.remove(str);
            s();
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void c(String str, G2.e eVar) {
        synchronized (this.f21396E) {
            try {
                G2.i.e().f(f21391F, "Moving WorkSpec (" + str + ") to the foreground");
                K kRemove = this.f21403z.remove(str);
                if (kRemove != null) {
                    if (this.f21397q == null) {
                        PowerManager.WakeLock wakeLockB = M2.x.b(this.f21398u, "ProcessorForegroundLck");
                        this.f21397q = wakeLockB;
                        wakeLockB.acquire();
                    }
                    this.f21402y.put(str, kRemove);
                    androidx.core.content.b.p(this.f21398u, androidx.work.impl.foreground.b.f(this.f21398u, kRemove.d(), eVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public boolean d(String str) {
        boolean zContainsKey;
        synchronized (this.f21396E) {
            zContainsKey = this.f21402y.containsKey(str);
        }
        return zContainsKey;
    }

    public void g(InterfaceC1704e interfaceC1704e) {
        synchronized (this.f21396E) {
            this.f21395D.add(interfaceC1704e);
        }
    }

    public L2.u h(String str) {
        synchronized (this.f21396E) {
            try {
                K k10 = this.f21402y.get(str);
                if (k10 == null) {
                    k10 = this.f21403z.get(str);
                }
                if (k10 == null) {
                    return null;
                }
                return k10.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean j(String str) {
        boolean zContains;
        synchronized (this.f21396E) {
            zContains = this.f21394C.contains(str);
        }
        return zContains;
    }

    public boolean k(String str) {
        boolean z10;
        synchronized (this.f21396E) {
            try {
                z10 = this.f21403z.containsKey(str) || this.f21402y.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void n(InterfaceC1704e interfaceC1704e) {
        synchronized (this.f21396E) {
            this.f21395D.remove(interfaceC1704e);
        }
    }

    public boolean p(v vVar) {
        return q(vVar, null);
    }

    public boolean q(v vVar, WorkerParameters.a aVar) {
        WorkGenerationalId id2 = vVar.getId();
        final String workSpecId = id2.getWorkSpecId();
        final ArrayList arrayList = new ArrayList();
        L2.u uVar = (L2.u) this.f21401x.z(new Callable() { // from class: androidx.work.impl.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f21385a.m(arrayList, workSpecId);
            }
        });
        if (uVar == null) {
            G2.i.e().k(f21391F, "Didn't find WorkSpec for id " + id2);
            o(id2, false);
            return false;
        }
        synchronized (this.f21396E) {
            try {
                if (k(workSpecId)) {
                    Set<v> set = this.f21392A.get(workSpecId);
                    if (set.iterator().next().getId().getGeneration() == id2.getGeneration()) {
                        set.add(vVar);
                        G2.i.e().a(f21391F, "Work " + id2 + " is already enqueued for processing");
                    } else {
                        o(id2, false);
                    }
                    return false;
                }
                if (uVar.getGeneration() != id2.getGeneration()) {
                    o(id2, false);
                    return false;
                }
                K kB = new K.c(this.f21398u, this.f21399v, this.f21400w, this, this.f21401x, uVar, arrayList).d(this.f21393B).c(aVar).b();
                com.google.common.util.concurrent.q<Boolean> qVarC = kB.c();
                qVarC.d(new a(this, vVar.getId(), qVarC), this.f21400w.a());
                this.f21403z.put(workSpecId, kB);
                HashSet hashSet = new HashSet();
                hashSet.add(vVar);
                this.f21392A.put(workSpecId, hashSet);
                this.f21400w.b().execute(kB);
                G2.i.e().a(f21391F, getClass().getSimpleName() + ": processing " + id2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean r(String str) {
        K kRemove;
        boolean z10;
        synchronized (this.f21396E) {
            try {
                G2.i.e().a(f21391F, "Processor cancelling " + str);
                this.f21394C.add(str);
                kRemove = this.f21402y.remove(str);
                z10 = kRemove != null;
                if (kRemove == null) {
                    kRemove = this.f21403z.remove(str);
                }
                if (kRemove != null) {
                    this.f21392A.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zI = i(str, kRemove);
        if (z10) {
            s();
        }
        return zI;
    }

    public boolean t(v vVar) {
        K kRemove;
        String workSpecId = vVar.getId().getWorkSpecId();
        synchronized (this.f21396E) {
            try {
                G2.i.e().a(f21391F, "Processor stopping foreground work " + workSpecId);
                kRemove = this.f21402y.remove(workSpecId);
                if (kRemove != null) {
                    this.f21392A.remove(workSpecId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i(workSpecId, kRemove);
    }

    public boolean u(v vVar) {
        String workSpecId = vVar.getId().getWorkSpecId();
        synchronized (this.f21396E) {
            try {
                K kRemove = this.f21403z.remove(workSpecId);
                if (kRemove == null) {
                    G2.i.e().a(f21391F, "WorkerWrapper could not be found for " + workSpecId);
                    return false;
                }
                Set<v> set = this.f21392A.get(workSpecId);
                if (set != null && set.contains(vVar)) {
                    G2.i.e().a(f21391F, "Processor stopping background work " + workSpecId);
                    this.f21392A.remove(workSpecId);
                    return i(workSpecId, kRemove);
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
