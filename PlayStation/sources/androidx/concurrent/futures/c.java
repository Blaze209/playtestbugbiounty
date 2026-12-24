package androidx.concurrent.futures;

import com.google.common.util.concurrent.q;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f15244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.d<Void> f15245c = androidx.concurrent.futures.d.z();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f15246d;

        a() {
        }

        private void e() {
            this.f15243a = null;
            this.f15244b = null;
            this.f15245c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.concurrent.futures.d<Void> dVar = this.f15245c;
            if (dVar != null) {
                dVar.d(runnable, executor);
            }
        }

        void b() {
            this.f15243a = null;
            this.f15244b = null;
            this.f15245c.v(null);
        }

        public boolean c(T t10) {
            this.f15246d = true;
            d<T> dVar = this.f15244b;
            boolean z10 = dVar != null && dVar.b(t10);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean d() {
            this.f15246d = true;
            d<T> dVar = this.f15244b;
            boolean z10 = dVar != null && dVar.a(true);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean f(Throwable th) {
            this.f15246d = true;
            d<T> dVar = this.f15244b;
            boolean z10 = dVar != null && dVar.c(th);
            if (z10) {
                e();
            }
            return z10;
        }

        protected void finalize() {
            androidx.concurrent.futures.d<Void> dVar;
            d<T> dVar2 = this.f15244b;
            if (dVar2 != null && !dVar2.isDone()) {
                dVar2.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f15243a));
            }
            if (this.f15246d || (dVar = this.f15245c) == null) {
                return;
            }
            dVar.v(null);
        }
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public interface InterfaceC0194c<T> {
        Object a(a<T> aVar);
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    private static final class d<T> implements q<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final WeakReference<a<T>> f15247q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f15248u = new a();

        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String q() {
                a<T> aVar = d.this.f15247q.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f15243a + "]";
            }
        }

        d(a<T> aVar) {
            this.f15247q = new WeakReference<>(aVar);
        }

        boolean a(boolean z10) {
            return this.f15248u.cancel(z10);
        }

        boolean b(T t10) {
            return this.f15248u.v(t10);
        }

        boolean c(Throwable th) {
            return this.f15248u.w(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a<T> aVar = this.f15247q.get();
            boolean zCancel = this.f15248u.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        @Override // com.google.common.util.concurrent.q
        public void d(Runnable runnable, Executor executor) {
            this.f15248u.d(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public T get() {
            return this.f15248u.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f15248u.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f15248u.isDone();
        }

        public String toString() {
            return this.f15248u.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, TimeUnit timeUnit) {
            return this.f15248u.get(j10, timeUnit);
        }
    }

    public static <T> q<T> a(InterfaceC0194c<T> interfaceC0194c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f15244b = dVar;
        aVar.f15243a = interfaceC0194c.getClass();
        try {
            Object objA = interfaceC0194c.a(aVar);
            if (objA != null) {
                aVar.f15243a = objA;
            }
        } catch (Exception e10) {
            dVar.c(e10);
        }
        return dVar;
    }
}
