package I2;

import G2.i;
import J2.g;
import J2.h;
import K2.n;
import L2.u;
import app.notifee.core.event.NotificationEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u001e\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!¨\u0006#"}, d2 = {"LI2/e;", "LI2/d;", "LJ2/c$a;", "LI2/c;", "callback", "", "LJ2/c;", "constraintControllers", "<init>", "(LI2/c;[LJ2/c;)V", "LK2/n;", "trackers", "(LK2/n;LI2/c;)V", "", "LL2/u;", "workSpecs", "Lqc/E;", "a", "(Ljava/lang/Iterable;)V", "reset", "()V", "", "workSpecId", "", "d", "(Ljava/lang/String;)Z", "", "b", "(Ljava/util/List;)V", "c", "LI2/c;", "[LJ2/c;", "", "Ljava/lang/Object;", "lock", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class e implements d, J2.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c callback;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final J2.c<?>[] constraintControllers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    public e(c cVar, J2.c<?>[] constraintControllers) {
        l.g(constraintControllers, "constraintControllers");
        this.callback = cVar;
        this.constraintControllers = constraintControllers;
        this.lock = new Object();
    }

    @Override // I2.d
    public void a(Iterable<u> workSpecs) {
        l.g(workSpecs, "workSpecs");
        synchronized (this.lock) {
            try {
                for (J2.c<?> cVar : this.constraintControllers) {
                    cVar.g(null);
                }
                for (J2.c<?> cVar2 : this.constraintControllers) {
                    cVar2.e(workSpecs);
                }
                for (J2.c<?> cVar3 : this.constraintControllers) {
                    cVar3.g(this);
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J2.c.a
    public void b(List<u> workSpecs) {
        l.g(workSpecs, "workSpecs");
        synchronized (this.lock) {
            try {
                ArrayList<u> arrayList = new ArrayList();
                for (Object obj : workSpecs) {
                    if (d(((u) obj).id)) {
                        arrayList.add(obj);
                    }
                }
                for (u uVar : arrayList) {
                    i.e().a(f.f3636a, "Constraints met for " + uVar);
                }
                c cVar = this.callback;
                if (cVar != null) {
                    cVar.e(arrayList);
                    E e10 = E.f45250a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J2.c.a
    public void c(List<u> workSpecs) {
        l.g(workSpecs, "workSpecs");
        synchronized (this.lock) {
            c cVar = this.callback;
            if (cVar != null) {
                cVar.b(workSpecs);
                E e10 = E.f45250a;
            }
        }
    }

    public final boolean d(String workSpecId) {
        J2.c<?> cVar;
        boolean z10;
        l.g(workSpecId, "workSpecId");
        synchronized (this.lock) {
            try {
                J2.c<?>[] cVarArr = this.constraintControllers;
                int length = cVarArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        cVar = null;
                        break;
                    }
                    cVar = cVarArr[i10];
                    if (cVar.d(workSpecId)) {
                        break;
                    }
                    i10++;
                }
                if (cVar != null) {
                    i.e().a(f.f3636a, "Work " + workSpecId + " constrained by " + cVar.getClass().getSimpleName());
                }
                z10 = cVar == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // I2.d
    public void reset() {
        synchronized (this.lock) {
            try {
                for (J2.c<?> cVar : this.constraintControllers) {
                    cVar.f();
                }
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(n trackers, c cVar) {
        this(cVar, (J2.c<?>[]) new J2.c[]{new J2.a(trackers.a()), new J2.b(trackers.getBatteryNotLowTracker()), new h(trackers.d()), new J2.d(trackers.c()), new g(trackers.c()), new J2.f(trackers.c()), new J2.e(trackers.c())});
        l.g(trackers, "trackers");
    }
}
