package H2;

import G2.i;
import G2.s;
import I2.c;
import I2.d;
import I2.e;
import K2.n;
import L2.WorkGenerationalId;
import L2.u;
import L2.x;
import M2.r;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1704e;
import androidx.work.impl.t;
import androidx.work.impl.v;
import androidx.work.impl.w;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: GreedyScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements t, c, InterfaceC1704e {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f3484C = i.i("GreedyScheduler");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    Boolean f3486B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f3487q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final E f3488u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f3489v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f3491x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3492y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Set<u> f3490w = new HashSet();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final w f3485A = new w();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Object f3493z = new Object();

    public b(Context context, androidx.work.a aVar, n nVar, E e10) {
        this.f3487q = context;
        this.f3488u = e10;
        this.f3489v = new e(nVar, this);
        this.f3491x = new a(this, aVar.k());
    }

    private void g() {
        this.f3486B = Boolean.valueOf(r.b(this.f3487q, this.f3488u.o()));
    }

    private void h() {
        if (this.f3492y) {
            return;
        }
        this.f3488u.s().g(this);
        this.f3492y = true;
    }

    private void i(WorkGenerationalId workGenerationalId) {
        synchronized (this.f3493z) {
            try {
                for (u uVar : this.f3490w) {
                    if (x.a(uVar).equals(workGenerationalId)) {
                        i.e().a(f3484C, "Stopping tracking for " + workGenerationalId);
                        this.f3490w.remove(uVar);
                        this.f3489v.a(this.f3490w);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.InterfaceC1704e
    /* JADX INFO: renamed from: a */
    public void l(WorkGenerationalId workGenerationalId, boolean z10) {
        this.f3485A.b(workGenerationalId);
        i(workGenerationalId);
    }

    @Override // I2.c
    public void b(List<u> list) {
        Iterator<u> it = list.iterator();
        while (it.hasNext()) {
            WorkGenerationalId workGenerationalIdA = x.a(it.next());
            i.e().a(f3484C, "Constraints not met: Cancelling work ID " + workGenerationalIdA);
            v vVarB = this.f3485A.b(workGenerationalIdA);
            if (vVarB != null) {
                this.f3488u.E(vVarB);
            }
        }
    }

    @Override // androidx.work.impl.t
    public boolean c() {
        return false;
    }

    @Override // androidx.work.impl.t
    public void d(String str) {
        if (this.f3486B == null) {
            g();
        }
        if (!this.f3486B.booleanValue()) {
            i.e().f(f3484C, "Ignoring schedule request in non-main process");
            return;
        }
        h();
        i.e().a(f3484C, "Cancelling work ID " + str);
        a aVar = this.f3491x;
        if (aVar != null) {
            aVar.b(str);
        }
        Iterator<v> it = this.f3485A.c(str).iterator();
        while (it.hasNext()) {
            this.f3488u.E(it.next());
        }
    }

    @Override // I2.c
    public void e(List<u> list) {
        Iterator<u> it = list.iterator();
        while (it.hasNext()) {
            WorkGenerationalId workGenerationalIdA = x.a(it.next());
            if (!this.f3485A.a(workGenerationalIdA)) {
                i.e().a(f3484C, "Constraints met: Scheduling work ID " + workGenerationalIdA);
                this.f3488u.B(this.f3485A.d(workGenerationalIdA));
            }
        }
    }

    @Override // androidx.work.impl.t
    public void f(u... uVarArr) {
        if (this.f3486B == null) {
            g();
        }
        if (!this.f3486B.booleanValue()) {
            i.e().f(f3484C, "Ignoring schedule request in a secondary process");
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (u uVar : uVarArr) {
            if (!this.f3485A.a(x.a(uVar))) {
                long jC = uVar.c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (uVar.state == s.a.ENQUEUED) {
                    if (jCurrentTimeMillis < jC) {
                        a aVar = this.f3491x;
                        if (aVar != null) {
                            aVar.a(uVar);
                        }
                    } else if (uVar.h()) {
                        if (uVar.constraints.getRequiresDeviceIdle()) {
                            i.e().a(f3484C, "Ignoring " + uVar + ". Requires device idle.");
                        } else if (uVar.constraints.e()) {
                            i.e().a(f3484C, "Ignoring " + uVar + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(uVar);
                            hashSet2.add(uVar.id);
                        }
                    } else if (!this.f3485A.a(x.a(uVar))) {
                        i.e().a(f3484C, "Starting work for " + uVar.id);
                        this.f3488u.B(this.f3485A.e(uVar));
                    }
                }
            }
        }
        synchronized (this.f3493z) {
            try {
                if (!hashSet.isEmpty()) {
                    i.e().a(f3484C, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    this.f3490w.addAll(hashSet);
                    this.f3489v.a(this.f3490w);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
