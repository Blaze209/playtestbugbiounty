package R5;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LruBucketsPoolBackend.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u<T> implements A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<T> f7797a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<T> f7798b = new k<>();

    private T a(T t10) {
        if (t10 != null) {
            synchronized (this) {
                this.f7797a.remove(t10);
            }
        }
        return t10;
    }

    @Override // R5.A
    public void c(T t10) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.f7797a.add(t10);
        }
        if (zAdd) {
            this.f7798b.e(d(t10), t10);
        }
    }

    @Override // R5.A
    public T e() {
        return a(this.f7798b.f());
    }

    @Override // R5.A
    public T get(int i10) {
        return a(this.f7798b.a(i10));
    }
}
