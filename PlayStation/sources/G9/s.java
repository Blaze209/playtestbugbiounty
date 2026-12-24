package G9;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s extends PhantomReference implements C0720a.InterfaceC0049a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f3409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f3410b;

    /* synthetic */ s(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, r rVar) {
        super(obj, referenceQueue);
        this.f3409a = set;
        this.f3410b = runnable;
    }

    @Override // G9.C0720a.InterfaceC0049a
    public final void a() {
        if (this.f3409a.remove(this)) {
            clear();
            this.f3410b.run();
        }
    }
}
