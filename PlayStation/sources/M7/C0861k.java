package M7;

/* JADX INFO: renamed from: M7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0861k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0861k f5962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0862l f5963c = new C0862l(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0862l f5964a;

    private C0861k() {
    }

    public static synchronized C0861k b() {
        try {
            if (f5962b == null) {
                f5962b = new C0861k();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5962b;
    }

    public C0862l a() {
        return this.f5964a;
    }

    public final synchronized void c(C0862l c0862l) {
        try {
            if (c0862l == null) {
                this.f5964a = f5963c;
                return;
            }
            C0862l c0862l2 = this.f5964a;
            if (c0862l2 == null || c0862l2.t() < c0862l.t()) {
                this.f5964a = c0862l;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
