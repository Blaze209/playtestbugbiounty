package A;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p354x.C3234f0;
import p354x.C3236g0;
import p354x.C3253s;

/* JADX INFO: compiled from: CameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f54a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, J> f55b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<J> f56c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.common.util.concurrent.q<Void> f57d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f58e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object f(androidx.concurrent.futures.c.a aVar) {
        synchronized (this.f54a) {
            this.f58e = aVar;
        }
        return "CameraRepository-deinit";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(J j10) {
        synchronized (this.f54a) {
            try {
                this.f56c.remove(j10);
                if (this.f56c.isEmpty()) {
                    p340w0.f.g(this.f58e);
                    this.f58e.c(null);
                    this.f58e = null;
                    this.f57d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.common.util.concurrent.q<Void> c() {
        synchronized (this.f54a) {
            try {
                if (this.f55b.isEmpty()) {
                    com.google.common.util.concurrent.q<Void> qVarP = this.f57d;
                    if (qVarP == null) {
                        qVarP = F.n.p(null);
                    }
                    return qVarP;
                }
                com.google.common.util.concurrent.q<Void> qVarA = this.f57d;
                if (qVarA == null) {
                    qVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: A.N
                        @Override // androidx.concurrent.futures.c.InterfaceC0194c
                        public final Object a(androidx.concurrent.futures.c.a aVar) {
                            return this.f50a.f(aVar);
                        }
                    });
                    this.f57d = qVarA;
                }
                this.f56c.addAll(this.f55b.values());
                for (final J j10 : this.f55b.values()) {
                    j10.release().d(new Runnable() { // from class: A.O
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f51q.g(j10);
                        }
                    }, E.c.b());
                }
                this.f55b.clear();
                return qVarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public LinkedHashSet<J> d() {
        LinkedHashSet<J> linkedHashSet;
        synchronized (this.f54a) {
            linkedHashSet = new LinkedHashSet<>(this.f55b.values());
        }
        return linkedHashSet;
    }

    public void e(H h10) {
        synchronized (this.f54a) {
            try {
                for (String str : h10.a()) {
                    C3236g0.a("CameraRepository", "Added camera: " + str);
                    this.f55b.put(str, h10.b(str));
                }
            } catch (C3253s e10) {
                throw new C3234f0(e10);
            }
        }
    }
}
