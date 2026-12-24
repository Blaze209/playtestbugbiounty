package Q9;

import G9.AbstractC0725f;
import M7.C0854d;
import M7.C0860j;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1443m;
import androidx.p018lifecycle.y;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p123h8.C2714k5;
import p213n8.AbstractC3022l;
import p213n8.C3012b;
import p213n8.C3025o;
import p213n8.InterfaceC3017g;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class e<DetectionResultT> implements Closeable, InterfaceC1443m {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final C0854d f7546y = new C0854d("MobileVisionBase", "");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f7547z = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f7548q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC0725f f7549u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C3012b f7550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Executor f7551w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AbstractC3022l f7552x;

    public e(AbstractC0725f<DetectionResultT, P9.a> abstractC0725f, Executor executor) {
        this.f7549u = abstractC0725f;
        C3012b c3012b = new C3012b();
        this.f7550v = c3012b;
        this.f7551w = executor;
        abstractC0725f.d();
        this.f7552x = abstractC0725f.a(executor, new Callable() { // from class: Q9.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i10 = e.f7547z;
                return null;
            }
        }, c3012b.b()).e(new InterfaceC3017g() { // from class: Q9.h
            @Override // p213n8.InterfaceC3017g
            public final void onFailure(Exception exc) {
                e.f7546y.d("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    final /* synthetic */ Object A(P9.a aVar) {
        C2714k5 c2714k5A = C2714k5.A("detectorTaskWithResource#run");
        c2714k5A.c();
        try {
            Object objJ = this.f7549u.j(aVar);
            c2714k5A.close();
            return objJ;
        } catch (Throwable th) {
            try {
                c2714k5A.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, L9.a
    @y(AbstractC1440j.a.ON_DESTROY)
    public synchronized void close() {
        if (this.f7548q.getAndSet(true)) {
            return;
        }
        this.f7550v.a();
        this.f7549u.f(this.f7551w);
    }

    public synchronized AbstractC3022l<DetectionResultT> t(final P9.a aVar) {
        C0860j.m(aVar, "InputImage can not be null");
        if (this.f7548q.get()) {
            return C3025o.e(new C9.a("This detector is already closed!", 14));
        }
        if (aVar.j() < 32 || aVar.f() < 32) {
            return C3025o.e(new C9.a("InputImage width and height should be at least 32!", 3));
        }
        return this.f7549u.a(this.f7551w, new Callable() { // from class: Q9.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f7553a.A(aVar);
            }
        }, this.f7550v.b());
    }
}
