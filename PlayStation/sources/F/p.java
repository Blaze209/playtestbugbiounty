package F;

import com.google.common.util.concurrent.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: classes.dex */
class p<V> implements q<List<V>> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    List<? extends q<? extends V>> f2147q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    List<V> f2148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f2149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicInteger f2150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final q<List<V>> f2151x = androidx.concurrent.futures.c.a(new a());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.concurrent.futures.c.a<List<V>> f2152y;

    /* JADX INFO: compiled from: ListFuture.java */
    class a implements androidx.concurrent.futures.c.InterfaceC0194c<List<V>> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0194c
        public Object a(androidx.concurrent.futures.c.a<List<V>> aVar) {
            p340w0.f.j(p.this.f2152y == null, "The result can only set once!");
            p.this.f2152y = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            pVar.f2148u = null;
            pVar.f2147q = null;
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f2155q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ q f2156u;

        c(int i10, q qVar) {
            this.f2155q = i10;
            this.f2156u = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.f(this.f2155q, this.f2156u);
        }
    }

    p(List<? extends q<? extends V>> list, boolean z10, Executor executor) {
        this.f2147q = (List) p340w0.f.g(list);
        this.f2148u = new ArrayList(list.size());
        this.f2149v = z10;
        this.f2150w = new AtomicInteger(list.size());
        e(executor);
    }

    private void a() throws InterruptedException {
        List<? extends q<? extends V>> list = this.f2147q;
        if (list == null || isDone()) {
            return;
        }
        for (q<? extends V> qVar : list) {
            while (!qVar.isDone()) {
                try {
                    qVar.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.f2149v) {
                        return;
                    }
                }
            }
        }
    }

    private void e(Executor executor) {
        d(new b(), E.c.b());
        if (this.f2147q.isEmpty()) {
            this.f2152y.c(new ArrayList(this.f2148u));
            return;
        }
        for (int i10 = 0; i10 < this.f2147q.size(); i10++) {
            this.f2148u.add(null);
        }
        List<? extends q<? extends V>> list = this.f2147q;
        for (int i11 = 0; i11 < list.size(); i11++) {
            q<? extends V> qVar = list.get(i11);
            qVar.d(new c(i11, qVar), executor);
        }
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<V> get() throws InterruptedException {
        a();
        return this.f2151x.get();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<V> get(long j10, TimeUnit timeUnit) {
        return this.f2151x.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List<? extends q<? extends V>> list = this.f2147q;
        if (list != null) {
            Iterator<? extends q<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z10);
            }
        }
        return this.f2151x.cancel(z10);
    }

    @Override // com.google.common.util.concurrent.q
    public void d(Runnable runnable, Executor executor) {
        this.f2151x.d(runnable, executor);
    }

    void f(int i10, Future<? extends V> future) {
        List<V> list;
        androidx.concurrent.futures.c.a<List<V>> aVar;
        ArrayList arrayList;
        List<V> list2;
        List<V> list3;
        List<V> list4;
        List<V> list5;
        List<V> list6 = this.f2148u;
        if (isDone() || list6 == null) {
            p340w0.f.j(this.f2149v, "Future was done before all dependencies completed");
            return;
        }
        try {
            p340w0.f.j(future.isDone(), "Tried to set value from future which is not done");
            list6.set(i10, (V) n.m(future));
            int iDecrementAndGet = this.f2150w.decrementAndGet();
            p340w0.f.j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet == 0) {
                if (list5 != null) {
                    aVar = this.f2152y;
                    arrayList = new ArrayList(list5);
                    aVar.c(arrayList);
                }
            }
        } catch (RuntimeException e10) {
            if (this.f2149v) {
                this.f2152y.f(e10);
            }
            int iDecrementAndGet2 = this.f2150w.decrementAndGet();
            p340w0.f.j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet2 == 0) {
                if (list4 != null) {
                    aVar = this.f2152y;
                    arrayList = new ArrayList(list4);
                }
            }
        } catch (ExecutionException e11) {
            if (this.f2149v) {
                this.f2152y.f(e11.getCause());
            }
            int iDecrementAndGet3 = this.f2150w.decrementAndGet();
            p340w0.f.j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet3 == 0) {
                if (list3 != null) {
                    aVar = this.f2152y;
                    arrayList = new ArrayList(list3);
                }
            }
        } catch (Error e12) {
            this.f2152y.f(e12);
            int iDecrementAndGet4 = this.f2150w.decrementAndGet();
            p340w0.f.j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet4 == 0) {
                if (list2 != null) {
                    aVar = this.f2152y;
                    arrayList = new ArrayList(list2);
                }
            }
        } catch (CancellationException unused) {
            if (this.f2149v) {
                cancel(false);
            }
            int iDecrementAndGet5 = this.f2150w.decrementAndGet();
            p340w0.f.j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet5 == 0) {
                if (list != null) {
                    aVar = this.f2152y;
                    arrayList = new ArrayList(list);
                }
            }
        } finally {
            int iDecrementAndGet6 = this.f2150w.decrementAndGet();
            p340w0.f.j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.f2148u;
                if (list7 != null) {
                    this.f2152y.c(new ArrayList(list7));
                } else {
                    p340w0.f.i(isDone());
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f2151x.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f2151x.isDone();
    }
}
