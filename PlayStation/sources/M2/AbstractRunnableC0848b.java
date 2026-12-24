package M2;

import L2.InterfaceC0846b;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: renamed from: M2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC0848b implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.work.impl.o f5828q = new androidx.work.impl.o();

    /* JADX INFO: renamed from: M2.b$a */
    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class a extends AbstractRunnableC0848b {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ E f5829u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ UUID f5830v;

        a(E e10, UUID uuid) {
            this.f5829u = e10;
            this.f5830v = uuid;
        }

        @Override // M2.AbstractRunnableC0848b
        void h() {
            WorkDatabase workDatabaseV = this.f5829u.v();
            workDatabaseV.e();
            try {
                a(this.f5829u, this.f5830v.toString());
                workDatabaseV.B();
                workDatabaseV.i();
                g(this.f5829u);
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: M2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class C0081b extends AbstractRunnableC0848b {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ E f5831u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f5832v;

        C0081b(E e10, String str) {
            this.f5831u = e10;
            this.f5832v = str;
        }

        @Override // M2.AbstractRunnableC0848b
        void h() {
            WorkDatabase workDatabaseV = this.f5831u.v();
            workDatabaseV.e();
            try {
                Iterator<String> it = workDatabaseV.J().t(this.f5832v).iterator();
                while (it.hasNext()) {
                    a(this.f5831u, it.next());
                }
                workDatabaseV.B();
                workDatabaseV.i();
                g(this.f5831u);
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: M2.b$c */
    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class c extends AbstractRunnableC0848b {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ E f5833u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f5834v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f5835w;

        c(E e10, String str, boolean z10) {
            this.f5833u = e10;
            this.f5834v = str;
            this.f5835w = z10;
        }

        @Override // M2.AbstractRunnableC0848b
        void h() {
            WorkDatabase workDatabaseV = this.f5833u.v();
            workDatabaseV.e();
            try {
                Iterator<String> it = workDatabaseV.J().n(this.f5834v).iterator();
                while (it.hasNext()) {
                    a(this.f5833u, it.next());
                }
                workDatabaseV.B();
                workDatabaseV.i();
                if (this.f5835w) {
                    g(this.f5833u);
                }
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    public static AbstractRunnableC0848b b(UUID uuid, E e10) {
        return new a(e10, uuid);
    }

    public static AbstractRunnableC0848b c(String str, E e10, boolean z10) {
        return new c(e10, str, z10);
    }

    public static AbstractRunnableC0848b d(String str, E e10) {
        return new C0081b(e10, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        L2.v vVarJ = workDatabase.J();
        InterfaceC0846b interfaceC0846bE = workDatabase.E();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            G2.s.a aVarP = vVarJ.p(str2);
            if (aVarP != G2.s.a.SUCCEEDED && aVarP != G2.s.a.FAILED) {
                vVarJ.o(G2.s.a.CANCELLED, str2);
            }
            linkedList.addAll(interfaceC0846bE.a(str2));
        }
    }

    void a(E e10, String str) {
        f(e10.v(), str);
        e10.s().r(str);
        Iterator<androidx.work.impl.t> it = e10.t().iterator();
        while (it.hasNext()) {
            it.next().d(str);
        }
    }

    public G2.l e() {
        return this.f5828q;
    }

    void g(E e10) {
        androidx.work.impl.u.b(e10.o(), e10.v(), e10.t());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.f5828q.a(G2.l.f2953a);
        } catch (Throwable th) {
            this.f5828q.a(new G2.l.b.a(th));
        }
    }
}
