package p007a4;

import java.util.Queue;
import p007a4.l;
import p284s4.k;

/* JADX INFO: compiled from: BaseKeyPool.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f13343a = k.f(20);

    c() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f13343a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t10) {
        if (this.f13343a.size() < 20) {
            this.f13343a.offer(t10);
        }
    }
}
