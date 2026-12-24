package p041c5;

import android.os.Looper;

/* JADX INFO: compiled from: DeferredReleaser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f22562a;

    /* JADX INFO: renamed from: c5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeferredReleaser.java */
    public interface InterfaceC0284a {
        void release();
    }

    public static synchronized a b() {
        try {
            if (f22562a == null) {
                f22562a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f22562a;
    }

    static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public abstract void a(InterfaceC0284a interfaceC0284a);

    public abstract void d(InterfaceC0284a interfaceC0284a);
}
