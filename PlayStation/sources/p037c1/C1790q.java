package p037c1;

import Z0.r;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: c1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListenerSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1790q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1778e f22509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1787n f22510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<T> f22511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet<c<T>> f22512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque<Runnable> f22513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<Runnable> f22514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f22515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22517i;

    /* JADX INFO: renamed from: c1.q$a */
    /* JADX INFO: compiled from: ListenerSet.java */
    public interface a<T> {
        void invoke(T t10);
    }

    /* JADX INFO: renamed from: c1.q$b */
    /* JADX INFO: compiled from: ListenerSet.java */
    public interface b<T> {
        void a(T t10, r rVar);
    }

    /* JADX INFO: renamed from: c1.q$c */
    /* JADX INFO: compiled from: ListenerSet.java */
    private static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f22518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r.b f22519b = new r.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f22520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f22521d;

        public c(T t10) {
            this.f22518a = t10;
        }

        public void a(int i10, a<T> aVar) {
            if (this.f22521d) {
                return;
            }
            if (i10 != -1) {
                this.f22519b.a(i10);
            }
            this.f22520c = true;
            aVar.invoke(this.f22518a);
        }

        public void b(b<T> bVar) {
            if (this.f22521d || !this.f22520c) {
                return;
            }
            r rVarE = this.f22519b.e();
            this.f22519b = new r.b();
            this.f22520c = false;
            bVar.a(this.f22518a, rVarE);
        }

        public void c(b<T> bVar) {
            this.f22521d = true;
            if (this.f22520c) {
                this.f22520c = false;
                bVar.a(this.f22518a, this.f22519b.e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f22518a.equals(((c) obj).f22518a);
        }

        public int hashCode() {
            return this.f22518a.hashCode();
        }
    }

    public C1790q(Looper looper, InterfaceC1778e interfaceC1778e, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC1778e, bVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator<c<T>> it = this.f22512d.iterator();
        while (it.hasNext()) {
            it.next().b(this.f22511c);
            if (this.f22510b.e(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i10, aVar);
        }
    }

    private void m() {
        if (this.f22517i) {
            C1774a.h(Thread.currentThread() == this.f22510b.l().getThread());
        }
    }

    public void c(T t10) {
        C1774a.f(t10);
        synchronized (this.f22515g) {
            try {
                if (this.f22516h) {
                    return;
                }
                this.f22512d.add(new c<>(t10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C1790q<T> d(Looper looper, InterfaceC1778e interfaceC1778e, b<T> bVar) {
        return new C1790q<>(this.f22512d, looper, interfaceC1778e, bVar, this.f22517i);
    }

    public C1790q<T> e(Looper looper, b<T> bVar) {
        return d(looper, this.f22509a, bVar);
    }

    public void f() {
        m();
        if (this.f22514f.isEmpty()) {
            return;
        }
        if (!this.f22510b.e(1)) {
            InterfaceC1787n interfaceC1787n = this.f22510b;
            interfaceC1787n.b(interfaceC1787n.d(1));
        }
        boolean zIsEmpty = this.f22513e.isEmpty();
        this.f22513e.addAll(this.f22514f);
        this.f22514f.clear();
        if (zIsEmpty) {
            while (!this.f22513e.isEmpty()) {
                this.f22513e.peekFirst().run();
                this.f22513e.removeFirst();
            }
        }
    }

    public void i(final int i10, final a<T> aVar) {
        m();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f22512d);
        this.f22514f.add(new Runnable() { // from class: c1.p
            @Override // java.lang.Runnable
            public final void run() {
                C1790q.h(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void j() {
        m();
        synchronized (this.f22515g) {
            this.f22516h = true;
        }
        Iterator<c<T>> it = this.f22512d.iterator();
        while (it.hasNext()) {
            it.next().c(this.f22511c);
        }
        this.f22512d.clear();
    }

    public void k(T t10) {
        m();
        for (c<T> cVar : this.f22512d) {
            if (cVar.f22518a.equals(t10)) {
                cVar.c(this.f22511c);
                this.f22512d.remove(cVar);
            }
        }
    }

    public void l(int i10, a<T> aVar) {
        i(i10, aVar);
        f();
    }

    private C1790q(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, InterfaceC1778e interfaceC1778e, b<T> bVar, boolean z10) {
        this.f22509a = interfaceC1778e;
        this.f22512d = copyOnWriteArraySet;
        this.f22511c = bVar;
        this.f22515g = new Object();
        this.f22513e = new ArrayDeque<>();
        this.f22514f = new ArrayDeque<>();
        this.f22510b = interfaceC1778e.e(looper, new Handler.Callback() { // from class: c1.o
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f22505q.g(message);
            }
        });
        this.f22517i = z10;
    }
}
