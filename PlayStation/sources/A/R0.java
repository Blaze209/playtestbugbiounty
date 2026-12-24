package A;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p354x.C3236g0;

/* JADX INFO: compiled from: QuirkSettingsHolder.java */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Q0 f66b = Q0.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final R0 f67c = new R0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H0<Q0> f68a = H0.l(f66b);

    /* JADX INFO: compiled from: QuirkSettingsHolder.java */
    private static class a<T> implements J0.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p340w0.a<T> f69a;

        a(p340w0.a<T> aVar) {
            this.f69a = aVar;
        }

        @Override // A.J0.a
        public void a(T t10) {
            this.f69a.accept(t10);
        }

        @Override // A.J0.a
        public void onError(Throwable th) {
            C3236g0.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
        }
    }

    public static R0 b() {
        return f67c;
    }

    public Q0 a() {
        try {
            return this.f68a.e().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    public void c(Executor executor, p340w0.a<Q0> aVar) {
        this.f68a.c(executor, new a(aVar));
    }

    public void d(Q0 q10) {
        this.f68a.k(q10);
    }
}
