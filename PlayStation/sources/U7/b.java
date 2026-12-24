package U7;

import M7.C0860j;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f9526b = Executors.defaultThreadFactory();

    public b(String str) {
        C0860j.m(str, "Name must not be null");
        this.f9525a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f9526b.newThread(new c(runnable, 0));
        threadNewThread.setName(this.f9525a);
        return threadNewThread;
    }
}
