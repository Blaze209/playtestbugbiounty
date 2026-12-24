package M2;

import L2.C0845a;
import L2.InterfaceC0846b;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: M2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnqueueRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC0849c implements Runnable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f5836v = G2.i.i("EnqueueRunnable");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.work.impl.x f5837q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.work.impl.o f5838u;

    public RunnableC0849c(androidx.work.impl.x xVar) {
        this(xVar, new androidx.work.impl.o());
    }

    private static boolean b(androidx.work.impl.x xVar) {
        boolean zC = c(xVar.g(), xVar.f(), (String[]) androidx.work.impl.x.l(xVar).toArray(new String[0]), xVar.d(), xVar.b());
        xVar.k();
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    private static boolean c(E e10, List<? extends G2.u> list, String[] strArr, String str, G2.d dVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseV = e10.v();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                L2.u uVarQ = workDatabaseV.J().q(str2);
                if (uVarQ == null) {
                    G2.i.e().c(f5836v, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                G2.s.a aVar = uVarQ.state;
                z12 &= aVar == G2.s.a.SUCCEEDED;
                if (aVar == G2.s.a.FAILED) {
                    z11 = true;
                } else if (aVar == G2.s.a.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            z13 = false;
        } else {
            List<L2.u.IdAndState> listE = workDatabaseV.J().e(str);
            if (!listE.isEmpty()) {
                if (dVar == G2.d.APPEND || dVar == G2.d.APPEND_OR_REPLACE) {
                    InterfaceC0846b interfaceC0846bE = workDatabaseV.E();
                    List arrayList = new ArrayList();
                    for (L2.u.IdAndState idAndState : listE) {
                        if (!interfaceC0846bE.d(idAndState.id)) {
                            G2.s.a aVar2 = idAndState.state;
                            boolean z15 = (aVar2 == G2.s.a.SUCCEEDED) & z12;
                            if (aVar2 == G2.s.a.FAILED) {
                                z11 = true;
                            } else if (aVar2 == G2.s.a.CANCELLED) {
                                z10 = true;
                            }
                            arrayList.add(idAndState.id);
                            z12 = z15;
                        }
                        interfaceC0846bE = interfaceC0846bE;
                    }
                    if (dVar == G2.d.APPEND_OR_REPLACE && (z10 || z11)) {
                        L2.v vVarJ = workDatabaseV.J();
                        Iterator<L2.u.IdAndState> it = vVarJ.e(str).iterator();
                        while (it.hasNext()) {
                            vVarJ.a(it.next().id);
                        }
                        arrayList = Collections.emptyList();
                        z10 = false;
                        z11 = false;
                    }
                    strArr2 = (String[]) arrayList.toArray(strArr2);
                    z14 = strArr2.length > 0;
                } else {
                    if (dVar == G2.d.KEEP) {
                        Iterator<L2.u.IdAndState> it2 = listE.iterator();
                        while (it2.hasNext()) {
                            G2.s.a aVar3 = it2.next().state;
                            if (aVar3 == G2.s.a.ENQUEUED || aVar3 == G2.s.a.RUNNING) {
                                return false;
                            }
                        }
                    }
                    AbstractRunnableC0848b.c(str, e10, false).run();
                    L2.v vVarJ2 = workDatabaseV.J();
                    Iterator<L2.u.IdAndState> it3 = listE.iterator();
                    while (it3.hasNext()) {
                        vVarJ2.a(it3.next().id);
                    }
                    z13 = true;
                }
            }
            z13 = false;
        }
        Iterator<? extends G2.u> it4 = list.iterator();
        while (it4.hasNext()) {
            G2.u next = it4.next();
            L2.u workSpec = next.getWorkSpec();
            if (!z14 || z12) {
                workSpec.lastEnqueueTime = jCurrentTimeMillis;
            } else if (z11) {
                workSpec.state = G2.s.a.FAILED;
            } else if (z10) {
                workSpec.state = G2.s.a.CANCELLED;
            } else {
                workSpec.state = G2.s.a.BLOCKED;
            }
            Iterator<? extends G2.u> it5 = it4;
            if (workSpec.state == G2.s.a.ENQUEUED) {
                z13 = true;
            }
            workDatabaseV.J().k(C0850d.a(e10.t(), workSpec));
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabaseV.E().c(new C0845a(next.b(), strArr2[i10]));
                    i10++;
                    length = length;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            workDatabaseV.K().c(next.b(), next.c());
            if (!zIsEmpty) {
                workDatabaseV.H().a(new L2.n(str, next.b()));
            }
            it4 = it5;
            strArr2 = strArr3;
        }
        return z13;
    }

    private static boolean e(androidx.work.impl.x xVar) {
        List<androidx.work.impl.x> listE = xVar.e();
        boolean zE = false;
        if (listE != null) {
            for (androidx.work.impl.x xVar2 : listE) {
                if (xVar2.j()) {
                    G2.i.e().k(f5836v, "Already enqueued work ids (" + TextUtils.join(", ", xVar2.c()) + ")");
                } else {
                    zE |= e(xVar2);
                }
            }
        }
        return b(xVar) | zE;
    }

    public boolean a() {
        WorkDatabase workDatabaseV = this.f5837q.g().v();
        workDatabaseV.e();
        try {
            boolean zE = e(this.f5837q);
            workDatabaseV.B();
            return zE;
        } finally {
            workDatabaseV.i();
        }
    }

    public G2.l d() {
        return this.f5838u;
    }

    public void f() {
        E eG = this.f5837q.g();
        androidx.work.impl.u.b(eG.o(), eG.v(), eG.t());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f5837q.h()) {
                throw new IllegalStateException("WorkContinuation has cycles (" + this.f5837q + ")");
            }
            if (a()) {
                p.a(this.f5837q.g().n(), RescheduleReceiver.class, true);
                f();
            }
            this.f5838u.a(G2.l.f2953a);
        } catch (Throwable th) {
            this.f5838u.a(new G2.l.b.a(th));
        }
    }

    public RunnableC0849c(androidx.work.impl.x xVar, androidx.work.impl.o oVar) {
        this.f5837q = xVar;
        this.f5838u = oVar;
    }
}
