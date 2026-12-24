package A;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes.dex */
public interface J0<T> {

    /* JADX INFO: compiled from: Observable.java */
    public interface a<T> {
        void a(T t10);

        void onError(Throwable th);
    }

    void a(a<? super T> aVar);

    void c(Executor executor, a<? super T> aVar);

    com.google.common.util.concurrent.q<T> e();
}
