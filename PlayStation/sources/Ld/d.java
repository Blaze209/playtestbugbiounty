package Ld;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public class d implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f5670b;

    public d(Lock lock) {
        kotlin.jvm.internal.l.g(lock, "lock");
        this.f5670b = lock;
    }

    protected final Lock a() {
        return this.f5670b;
    }

    @Override // Ld.k
    public void lock() {
        this.f5670b.lock();
    }

    @Override // Ld.k
    public void unlock() {
        this.f5670b.unlock();
    }

    public /* synthetic */ d(Lock lock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
