package p024b4;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p284s4.j;

/* JADX INFO: compiled from: DiskCacheWriteLocker.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f21867a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f21868b = new b();

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f21869a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21870b;

        a() {
        }
    }

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f21871a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f21871a) {
                aVarPoll = this.f21871a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void b(a aVar) {
            synchronized (this.f21871a) {
                try {
                    if (this.f21871a.size() < 10) {
                        this.f21871a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = this.f21867a.get(str);
                if (aVarA == null) {
                    aVarA = this.f21868b.a();
                    this.f21867a.put(str, aVarA);
                }
                aVarA.f21870b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f21869a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) j.d(this.f21867a.get(str));
                int i10 = aVar.f21870b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f21870b);
                }
                int i11 = i10 - 1;
                aVar.f21870b = i11;
                if (i11 == 0) {
                    a aVarRemove = this.f21867a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f21868b.b(aVarRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f21869a.unlock();
    }
}
