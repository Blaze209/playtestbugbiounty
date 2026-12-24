package A;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: StateObservable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d1<T> implements J0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<Object> f170b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f169a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f171c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f172d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<J0.a<? super T>, b<T>> f173e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet<b<T>> f174f = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: StateObservable.java */
    static abstract class a {
        a() {
        }

        static a b(Throwable th) {
            return new C0625l(th);
        }

        public abstract Throwable a();
    }

    /* JADX INFO: compiled from: StateObservable.java */
    private static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final Object f175A = new Object();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Executor f176q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final J0.a<? super T> f177u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final AtomicReference<Object> f179w;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final AtomicBoolean f178v = new AtomicBoolean(true);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Object f180x = f175A;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f181y = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f182z = false;

        b(AtomicReference<Object> atomicReference, Executor executor, J0.a<? super T> aVar) {
            this.f179w = atomicReference;
            this.f176q = executor;
            this.f177u = aVar;
        }

        void a() {
            this.f178v.set(false);
        }

        void b(int i10) {
            synchronized (this) {
                try {
                    if (this.f178v.get()) {
                        if (i10 <= this.f181y) {
                            return;
                        }
                        this.f181y = i10;
                        if (this.f182z) {
                            return;
                        }
                        this.f182z = true;
                        try {
                            this.f176q.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f182z = false;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f178v.get()) {
                        this.f182z = false;
                        return;
                    }
                    Object obj = this.f179w.get();
                    int i10 = this.f181y;
                    while (true) {
                        if (!Objects.equals(this.f180x, obj)) {
                            this.f180x = obj;
                            if (obj instanceof a) {
                                this.f177u.onError(((a) obj).a());
                            } else {
                                this.f177u.a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f181y || !this.f178v.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.f179w.get();
                                    i10 = this.f181y;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    this.f182z = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    d1(Object obj, boolean z10) {
        if (!z10) {
            this.f170b = new AtomicReference<>(obj);
        } else {
            p340w0.f.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f170b = new AtomicReference<>(a.b((Throwable) obj));
        }
    }

    private void d(J0.a<? super T> aVar) {
        b<T> bVarRemove = this.f173e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.a();
            this.f174f.remove(bVarRemove);
        }
    }

    private void i(Object obj) {
        Iterator<b<T>> it;
        int i10;
        synchronized (this.f169a) {
            try {
                if (Objects.equals(this.f170b.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.f171c + 1;
                this.f171c = i11;
                if (this.f172d) {
                    return;
                }
                this.f172d = true;
                Iterator<b<T>> it2 = this.f174f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().b(i11);
                    } else {
                        synchronized (this.f169a) {
                            try {
                                if (this.f171c == i11) {
                                    this.f172d = false;
                                    return;
                                } else {
                                    it = this.f174f.iterator();
                                    i10 = this.f171c;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        it2 = it;
                        i11 = i10;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // A.J0
    public void a(J0.a<? super T> aVar) {
        synchronized (this.f169a) {
            d(aVar);
        }
    }

    @Override // A.J0
    public void c(Executor executor, J0.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f169a) {
            d(aVar);
            bVar = new b<>(this.f170b, executor, aVar);
            this.f173e.put(aVar, bVar);
            this.f174f.add(bVar);
        }
        bVar.b(0);
    }

    @Override // A.J0
    public com.google.common.util.concurrent.q<T> e() {
        Object obj = this.f170b.get();
        return obj instanceof a ? F.n.n(((a) obj).a()) : F.n.p(obj);
    }

    public void f() {
        synchronized (this.f169a) {
            try {
                Iterator it = new HashSet(this.f173e.keySet()).iterator();
                while (it.hasNext()) {
                    d((J0.a) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void g(T t10) {
        i(t10);
    }

    void h(Throwable th) {
        i(a.b(th));
    }
}
