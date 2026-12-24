package R5;

import android.util.SparseArray;
import java.util.LinkedList;

/* JADX INFO: compiled from: BucketMap.java */
/* JADX INFO: loaded from: classes2.dex */
public class k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SparseArray<a<T>> f7775a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a<T> f7776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a<T> f7777c;

    /* JADX INFO: compiled from: BucketMap.java */
    static class a<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a<I> f7778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinkedList<I> f7780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<I> f7781d;

        public String toString() {
            return "LinkedEntry(key: " + this.f7779b + ")";
        }

        private a(a<I> aVar, int i10, LinkedList<I> linkedList, a<I> aVar2) {
            this.f7778a = aVar;
            this.f7779b = i10;
            this.f7780c = linkedList;
            this.f7781d = aVar2;
        }
    }

    private void b(a<T> aVar) {
        if (aVar == null || !aVar.f7780c.isEmpty()) {
            return;
        }
        d(aVar);
        this.f7775a.remove(aVar.f7779b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(a<T> aVar) {
        if (this.f7776b == aVar) {
            return;
        }
        d(aVar);
        a<T> aVar2 = this.f7776b;
        if (aVar2 == 0) {
            this.f7776b = aVar;
            this.f7777c = aVar;
        } else {
            aVar.f7781d = aVar2;
            aVar2.f7778a = aVar;
            this.f7776b = aVar;
        }
    }

    private synchronized void d(a<T> aVar) {
        try {
            a aVar2 = (a<T>) aVar.f7778a;
            a aVar3 = (a<T>) aVar.f7781d;
            if (aVar2 != null) {
                aVar2.f7781d = aVar3;
            }
            if (aVar3 != null) {
                aVar3.f7778a = aVar2;
            }
            aVar.f7778a = null;
            aVar.f7781d = null;
            if (aVar == this.f7776b) {
                this.f7776b = aVar3;
            }
            if (aVar == this.f7777c) {
                this.f7777c = aVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized T a(int i10) {
        a<T> aVar = this.f7775a.get(i10);
        if (aVar == null) {
            return null;
        }
        T tPollFirst = aVar.f7780c.pollFirst();
        c(aVar);
        return tPollFirst;
    }

    public synchronized void e(int i10, T t10) {
        try {
            a<T> aVar = this.f7775a.get(i10);
            if (aVar == null) {
                aVar = new a<>(null, i10, new LinkedList(), null);
                this.f7775a.put(i10, aVar);
            }
            aVar.f7780c.addLast(t10);
            c(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized T f() {
        a<T> aVar = this.f7777c;
        if (aVar == null) {
            return null;
        }
        T tPollLast = aVar.f7780c.pollLast();
        b(aVar);
        return tPollLast;
    }
}
