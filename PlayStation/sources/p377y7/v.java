package p377y7;

import A7.b;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p272r7.o;
import p392z7.InterfaceC3351d;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f49964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3351d f49965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f49966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f49967d;

    v(Executor executor, InterfaceC3351d interfaceC3351d, x xVar, b bVar) {
        this.f49964a = executor;
        this.f49965b = interfaceC3351d;
        this.f49966c = xVar;
        this.f49967d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d() {
        Iterator<o> it = this.f49965b.d0().iterator();
        while (it.hasNext()) {
            this.f49966c.a(it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f49967d.b(new b.a() { // from class: y7.u
            @Override // A7.b.a
            public final Object c() {
                return this.f49963a.d();
            }
        });
    }

    public void c() {
        this.f49964a.execute(new Runnable() { // from class: y7.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f49962q.e();
            }
        });
    }
}
