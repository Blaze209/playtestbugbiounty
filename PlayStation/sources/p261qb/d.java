package p261qb;

import android.annotation.SuppressLint;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p201mb.b;

/* JADX INFO: compiled from: ApiExecutorService.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    private final HashMap<Integer, a<?>> f45237a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f45238b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f45239c;

    /* JADX INFO: compiled from: ApiExecutorService.java */
    private final class a<V> implements Callable<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e<V> f45240a;

        public a(e<V> eVar) {
            this.f45240a = eVar;
        }

        public e<V> a() {
            return this.f45240a;
        }

        @Override // java.util.concurrent.Callable
        public V call() throws Exception {
            try {
                this.f45240a.n(d.this.f45239c);
                V vB = this.f45240a.b(d.this.f45239c);
                synchronized (d.this.f45237a) {
                    d.this.f45237a.remove(Integer.valueOf(hashCode()));
                }
                return this.f45240a.k(d.this.f45239c, vB);
            } catch (Throwable th) {
                synchronized (d.this.f45237a) {
                    d.this.f45237a.remove(Integer.valueOf(hashCode()));
                    if (!(th instanceof Exception)) {
                        throw new ExecutionException(th);
                    }
                    Exception exc = th;
                    V vJ = this.f45240a.j(d.this.f45239c, exc);
                    if (vJ != null) {
                        return vJ;
                    }
                    throw exc;
                }
            }
        }
    }

    public d(b bVar) {
        this.f45239c = bVar;
    }

    public <V> c<V> b(e<V> eVar) {
        synchronized (this.f45237a) {
            a<?> aVar = new a<>(eVar);
            eVar.h(new c<>(this.f45238b.submit(aVar)));
            this.f45237a.put(Integer.valueOf(aVar.hashCode()), aVar);
        }
        return eVar.e();
    }

    public void c(boolean z10) {
        synchronized (this.f45237a) {
            try {
                Iterator<Map.Entry<Integer, a<?>>> it = this.f45237a.entrySet().iterator();
                while (it.hasNext()) {
                    c<?> cVarE = it.next().getValue().a().e();
                    if (cVarE != null) {
                        cVarE.cancel(z10);
                    }
                }
                this.f45237a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
