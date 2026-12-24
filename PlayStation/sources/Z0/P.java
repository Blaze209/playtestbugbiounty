package Z0;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: PriorityTaskManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11969a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f11970b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11971c = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: PriorityTaskManager.java */
    public static class a extends IOException {
        public a(int i10, int i11) {
            super("Priority too low [priority=" + i10 + ", highest=" + i11 + "]");
        }
    }

    public void a(int i10) {
        synchronized (this.f11969a) {
            this.f11970b.add(Integer.valueOf(i10));
            this.f11971c = Math.max(this.f11971c, i10);
        }
    }

    public void b(int i10) {
        synchronized (this.f11969a) {
            try {
                if (this.f11971c != i10) {
                    throw new a(i10, this.f11971c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(int i10) {
        synchronized (this.f11969a) {
            this.f11970b.remove(Integer.valueOf(i10));
            this.f11971c = this.f11970b.isEmpty() ? Integer.MIN_VALUE : ((Integer) p037c1.S.l(this.f11970b.peek())).intValue();
            this.f11969a.notifyAll();
        }
    }
}
