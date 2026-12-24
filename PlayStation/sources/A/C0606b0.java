package A;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: A.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstantObservable.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0606b0<T> implements J0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0606b0<Object> f155b = new C0606b0<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.util.concurrent.q<T> f156a;

    private C0606b0(T t10) {
        this.f156a = F.n.p(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(J0.a aVar) {
        try {
            aVar.a(this.f156a.get());
        } catch (InterruptedException | ExecutionException e10) {
            aVar.onError(e10);
        }
    }

    public static <U> J0<U> g(U u10) {
        return u10 == null ? f155b : new C0606b0(u10);
    }

    @Override // A.J0
    public void c(Executor executor, final J0.a<? super T> aVar) {
        this.f156a.d(new Runnable() { // from class: A.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f145q.f(aVar);
            }
        }, executor);
    }

    @Override // A.J0
    public com.google.common.util.concurrent.q<T> e() {
        return this.f156a;
    }

    @Override // A.J0
    public void a(J0.a<? super T> aVar) {
    }
}
