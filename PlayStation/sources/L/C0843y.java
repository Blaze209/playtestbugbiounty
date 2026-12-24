package L;

import java.util.Objects;
import java.util.concurrent.Executor;
import p354x.AbstractC3243k;
import p354x.InterfaceC3228c0;

/* JADX INFO: renamed from: L.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InternalImageProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class C0843y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f5359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3228c0 f5360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p340w0.a<Throwable> f5361c;

    public C0843y(AbstractC3243k abstractC3243k) {
        p340w0.f.a(abstractC3243k.g() == 4);
        this.f5359a = abstractC3243k.c();
        InterfaceC3228c0 interfaceC3228c0D = abstractC3243k.d();
        Objects.requireNonNull(interfaceC3228c0D);
        this.f5360b = interfaceC3228c0D;
        this.f5361c = abstractC3243k.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(InterfaceC3228c0.a aVar, androidx.concurrent.futures.c.a aVar2) {
        aVar2.c(this.f5360b.a(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(final InterfaceC3228c0.a aVar, final androidx.concurrent.futures.c.a aVar2) {
        this.f5359a.execute(new Runnable() { // from class: L.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f5354q.c(aVar, aVar2);
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    public InterfaceC3228c0.b e(final InterfaceC3228c0.a aVar) throws p354x.Y {
        try {
            return (InterfaceC3228c0.b) androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: L.x
                @Override // androidx.concurrent.futures.c.InterfaceC0194c
                public final Object a(androidx.concurrent.futures.c.a aVar2) {
                    return this.f5357a.d(aVar, aVar2);
                }
            }).get();
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new p354x.Y(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
