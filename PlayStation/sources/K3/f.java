package K3;

import androidx.core.os.l;

/* JADX INFO: compiled from: LottieTrace.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f4552a = new String[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f4553b = new long[5];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4554c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4555d = 0;

    public void a(String str) {
        int i10 = this.f4554c;
        if (i10 == 5) {
            this.f4555d++;
            return;
        }
        this.f4552a[i10] = str;
        this.f4553b[i10] = System.nanoTime();
        l.a(str);
        this.f4554c++;
    }

    public float b(String str) {
        int i10 = this.f4555d;
        if (i10 > 0) {
            this.f4555d = i10 - 1;
            return 0.0f;
        }
        int i11 = this.f4554c - 1;
        this.f4554c = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f4552a[i11])) {
            l.b();
            return (System.nanoTime() - this.f4553b[this.f4554c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f4552a[this.f4554c] + ".");
    }
}
