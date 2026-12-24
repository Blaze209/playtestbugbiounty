package p213n8;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f40771a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f40772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40773c;

    J() {
    }

    public final void a(I i10) {
        synchronized (this.f40771a) {
            try {
                if (this.f40772b == null) {
                    this.f40772b = new ArrayDeque();
                }
                this.f40772b.add(i10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC3022l abstractC3022l) {
        I i10;
        synchronized (this.f40771a) {
            if (this.f40772b != null && !this.f40773c) {
                this.f40773c = true;
                while (true) {
                    synchronized (this.f40771a) {
                        try {
                            i10 = (I) this.f40772b.poll();
                            if (i10 == null) {
                                this.f40773c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    i10.b(abstractC3022l);
                }
            }
        }
    }
}
