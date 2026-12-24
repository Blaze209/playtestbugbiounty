package G9;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: G9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0720a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue f3346a = new ReferenceQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f3347b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: G9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public interface InterfaceC0049a {
        void a();
    }

    private C0720a() {
    }

    public static C0720a a() {
        C0720a c0720a = new C0720a();
        c0720a.b(c0720a, new Runnable() { // from class: G9.p
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = c0720a.f3346a;
        final Set set = c0720a.f3347b;
        Thread thread = new Thread(new Runnable() { // from class: G9.q
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((s) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return c0720a;
    }

    public InterfaceC0049a b(Object obj, Runnable runnable) {
        s sVar = new s(obj, this.f3346a, this.f3347b, runnable, null);
        this.f3347b.add(sVar);
        return sVar;
    }
}
