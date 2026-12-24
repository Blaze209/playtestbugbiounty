package androidx.work;

import G2.h;
import G2.q;
import G2.v;
import androidx.work.impl.C1703d;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f21160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f21161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final v f21162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final h f21163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final q f21164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p340w0.a<Throwable> f21165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final p340w0.a<Throwable> f21166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f21167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f21168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f21169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final int f21170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f21171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f21172m;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Configuration.java */
    class ThreadFactoryC0263a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f21173a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f21174b;

        ThreadFactoryC0263a(boolean z10) {
            this.f21174b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f21174b ? "WM.task-" : "androidx.work-") + this.f21173a.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Executor f21176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        v f21177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        h f21178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Executor f21179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        q f21180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        p340w0.a<Throwable> f21181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p340w0.a<Throwable> f21182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f21183h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f21184i = 4;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f21185j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f21186k = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f21187l = 20;

        public a a() {
            return new a(this);
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public interface c {
        a a();
    }

    a(b bVar) {
        Executor executor = bVar.f21176a;
        if (executor == null) {
            this.f21160a = a(false);
        } else {
            this.f21160a = executor;
        }
        Executor executor2 = bVar.f21179d;
        if (executor2 == null) {
            this.f21172m = true;
            this.f21161b = a(true);
        } else {
            this.f21172m = false;
            this.f21161b = executor2;
        }
        v vVar = bVar.f21177b;
        if (vVar == null) {
            this.f21162c = v.c();
        } else {
            this.f21162c = vVar;
        }
        h hVar = bVar.f21178c;
        if (hVar == null) {
            this.f21163d = h.c();
        } else {
            this.f21163d = hVar;
        }
        q qVar = bVar.f21180e;
        if (qVar == null) {
            this.f21164e = new C1703d();
        } else {
            this.f21164e = qVar;
        }
        this.f21168i = bVar.f21184i;
        this.f21169j = bVar.f21185j;
        this.f21170k = bVar.f21186k;
        this.f21171l = bVar.f21187l;
        this.f21165f = bVar.f21181f;
        this.f21166g = bVar.f21182g;
        this.f21167h = bVar.f21183h;
    }

    private Executor a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z10));
    }

    private ThreadFactory b(boolean z10) {
        return new ThreadFactoryC0263a(z10);
    }

    public String c() {
        return this.f21167h;
    }

    public Executor d() {
        return this.f21160a;
    }

    public p340w0.a<Throwable> e() {
        return this.f21165f;
    }

    public h f() {
        return this.f21163d;
    }

    public int g() {
        return this.f21170k;
    }

    public int h() {
        return this.f21171l;
    }

    public int i() {
        return this.f21169j;
    }

    public int j() {
        return this.f21168i;
    }

    public q k() {
        return this.f21164e;
    }

    public p340w0.a<Throwable> l() {
        return this.f21166g;
    }

    public Executor m() {
        return this.f21161b;
    }

    public v n() {
        return this.f21162c;
    }
}
