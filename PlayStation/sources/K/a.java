package K;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: ArrayRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<T> f4496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f4497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final c.a<T> f4498d;

    public a(int i10) {
        this(i10, null);
    }

    @Override // K.c
    public T a() {
        T tRemoveLast;
        synchronized (this.f4497c) {
            tRemoveLast = this.f4496b.removeLast();
        }
        return tRemoveLast;
    }

    @Override // K.c
    public void b(T t10) {
        T tA;
        synchronized (this.f4497c) {
            try {
                tA = this.f4496b.size() >= this.f4495a ? a() : null;
                this.f4496b.addFirst(t10);
            } catch (Throwable th) {
                throw th;
            }
        }
        c.a<T> aVar = this.f4498d;
        if (aVar == null || tA == null) {
            return;
        }
        aVar.a(tA);
    }

    @Override // K.c
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f4497c) {
            zIsEmpty = this.f4496b.isEmpty();
        }
        return zIsEmpty;
    }

    public a(int i10, c.a<T> aVar) {
        this.f4497c = new Object();
        this.f4495a = i10;
        this.f4496b = new ArrayDeque<>(i10);
        this.f4498d = aVar;
    }
}
