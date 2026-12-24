package p037c1;

import java.util.Arrays;

/* JADX INFO: compiled from: TimedValueQueue.java */
/* JADX INFO: loaded from: classes.dex */
public final class H<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f22430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V[] f22431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22433d;

    public H() {
        this(10);
    }

    private void b(long j10, V v10) {
        int i10 = this.f22432c;
        int i11 = this.f22433d;
        V[] vArr = this.f22431b;
        int length = (i10 + i11) % vArr.length;
        this.f22430a[length] = j10;
        vArr[length] = v10;
        this.f22433d = i11 + 1;
    }

    private void d(long j10) {
        int i10 = this.f22433d;
        if (i10 > 0) {
            if (j10 <= this.f22430a[((this.f22432c + i10) - 1) % this.f22431b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f22431b.length;
        if (this.f22433d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) f(i10);
        int i11 = this.f22432c;
        int i12 = length - i11;
        System.arraycopy(this.f22430a, i11, jArr, 0, i12);
        System.arraycopy(this.f22431b, this.f22432c, vArr, 0, i12);
        int i13 = this.f22432c;
        if (i13 > 0) {
            System.arraycopy(this.f22430a, 0, jArr, i12, i13);
            System.arraycopy(this.f22431b, 0, vArr, i12, this.f22432c);
        }
        this.f22430a = jArr;
        this.f22431b = vArr;
        this.f22432c = 0;
    }

    private static <V> V[] f(int i10) {
        return (V[]) new Object[i10];
    }

    private V h(long j10, boolean z10) {
        V vK = null;
        long j11 = Long.MAX_VALUE;
        while (this.f22433d > 0) {
            long j12 = j10 - this.f22430a[this.f22432c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vK = k();
            j11 = j12;
        }
        return vK;
    }

    private V k() {
        C1774a.h(this.f22433d > 0);
        V[] vArr = this.f22431b;
        int i10 = this.f22432c;
        V v10 = vArr[i10];
        vArr[i10] = null;
        this.f22432c = (i10 + 1) % vArr.length;
        this.f22433d--;
        return v10;
    }

    public synchronized void a(long j10, V v10) {
        d(j10);
        e();
        b(j10, v10);
    }

    public synchronized void c() {
        this.f22432c = 0;
        this.f22433d = 0;
        Arrays.fill(this.f22431b, (Object) null);
    }

    public synchronized V g(long j10) {
        return h(j10, false);
    }

    public synchronized V i() {
        return this.f22433d == 0 ? null : k();
    }

    public synchronized V j(long j10) {
        return h(j10, true);
    }

    public synchronized int l() {
        return this.f22433d;
    }

    public H(int i10) {
        this.f22430a = new long[i10];
        this.f22431b = (V[]) f(i10);
    }
}
