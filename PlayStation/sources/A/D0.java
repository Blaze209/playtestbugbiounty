package A;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: LiveDataObservable.java */
/* JADX INFO: loaded from: classes.dex */
public final class D0<T> implements J0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.p018lifecycle.w<b<T>> f15a = new androidx.p018lifecycle.w<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<J0.a<? super T>, a<T>> f16b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveDataObservable.java */
    static final class a<T> implements androidx.p018lifecycle.x<b<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f17a = new AtomicBoolean(true);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final J0.a<? super T> f18b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f19c;

        a(Executor executor, J0.a<? super T> aVar) {
            this.f19c = executor;
            this.f18b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(b bVar) {
            if (this.f17a.get()) {
                if (bVar.a()) {
                    this.f18b.a((Object) bVar.d());
                } else {
                    p340w0.f.g(bVar.c());
                    this.f18b.onError(bVar.c());
                }
            }
        }

        void c() {
            this.f17a.set(false);
        }

        @Override // androidx.p018lifecycle.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(final b<T> bVar) {
            this.f19c.execute(new Runnable() { // from class: A.C0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f12q.d(bVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f20a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f21b;

        private b(T t10, Throwable th) {
            this.f20a = t10;
            this.f21b = th;
        }

        static <T> b<T> b(T t10) {
            return new b<>(t10, null);
        }

        public boolean a() {
            return this.f21b == null;
        }

        public Throwable c() {
            return this.f21b;
        }

        public T d() {
            if (a()) {
                return this.f20a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (a()) {
                str = "Value: " + this.f20a;
            } else {
                str = "Error: " + this.f21b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(a aVar, a aVar2) {
        if (aVar != null) {
            this.f15a.n(aVar);
        }
        this.f15a.j(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(androidx.concurrent.futures.c.a aVar) {
        b<T> bVarF = this.f15a.f();
        if (bVarF == null) {
            aVar.f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (bVarF.a()) {
            aVar.c(bVarF.d());
        } else {
            p340w0.f.g(bVarF.c());
            aVar.f(bVarF.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object k(final androidx.concurrent.futures.c.a aVar) {
        E.c.e().execute(new Runnable() { // from class: A.A0
            @Override // java.lang.Runnable
            public final void run() {
                this.f0q.j(aVar);
            }
        });
        return this + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(a aVar) {
        this.f15a.n(aVar);
    }

    @Override // A.J0
    public void a(J0.a<? super T> aVar) {
        synchronized (this.f16b) {
            try {
                final a<T> aVarRemove = this.f16b.remove(aVar);
                if (aVarRemove != null) {
                    aVarRemove.c();
                    E.c.e().execute(new Runnable() { // from class: A.z0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f421q.l(aVarRemove);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.J0
    public void c(Executor executor, J0.a<? super T> aVar) {
        synchronized (this.f16b) {
            try {
                final a<T> aVar2 = this.f16b.get(aVar);
                if (aVar2 != null) {
                    aVar2.c();
                }
                final a<T> aVar3 = new a<>(executor, aVar);
                this.f16b.put(aVar, aVar3);
                E.c.e().execute(new Runnable() { // from class: A.B0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9q.i(aVar2, aVar3);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.J0
    public com.google.common.util.concurrent.q<T> e() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: A.y0
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return this.f420a.k(aVar);
            }
        });
    }

    public void m(T t10) {
        this.f15a.m(b.b(t10));
    }
}
