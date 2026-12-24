package B1;

import Z0.C1276u;
import Z0.a0;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: B1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseTrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0687c implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a0 f761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1276u[] f765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f767g;

    public AbstractC0687c(a0 a0Var, int... iArr) {
        this(a0Var, iArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int v(C1276u c1276u, C1276u c1276u2) {
        return c1276u2.f12332i - c1276u.f12332i;
    }

    @Override // B1.z
    public boolean b(int i10, long j10) {
        return this.f766f[i10] > j10;
    }

    @Override // B1.C
    public final int d(C1276u c1276u) {
        for (int i10 = 0; i10 < this.f762b; i10++) {
            if (this.f765e[i10] == c1276u) {
                return i10;
            }
        }
        return -1;
    }

    @Override // B1.C
    public final a0 e() {
        return this.f761a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC0687c abstractC0687c = (AbstractC0687c) obj;
        return this.f761a.equals(abstractC0687c.f761a) && Arrays.equals(this.f763c, abstractC0687c.f763c);
    }

    @Override // B1.C
    public final C1276u h(int i10) {
        return this.f765e[i10];
    }

    public int hashCode() {
        if (this.f767g == 0) {
            this.f767g = (System.identityHashCode(this.f761a) * 31) + Arrays.hashCode(this.f763c);
        }
        return this.f767g;
    }

    @Override // B1.C
    public final int i(int i10) {
        return this.f763c[i10];
    }

    @Override // B1.z
    public int j(long j10, List<? extends p386z1.m> list) {
        return list.size();
    }

    @Override // B1.z
    public final int l() {
        return this.f763c[f()];
    }

    @Override // B1.C
    public final int length() {
        return this.f763c.length;
    }

    @Override // B1.z
    public final C1276u m() {
        return this.f765e[f()];
    }

    @Override // B1.z
    public boolean o(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zB = b(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f762b && !zB) {
            zB = (i11 == i10 || b(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zB) {
            return false;
        }
        long[] jArr = this.f766f;
        jArr[i10] = Math.max(jArr[i10], S.e(jElapsedRealtime, j10, Long.MAX_VALUE));
        return true;
    }

    @Override // B1.C
    public final int t(int i10) {
        for (int i11 = 0; i11 < this.f762b; i11++) {
            if (this.f763c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public AbstractC0687c(a0 a0Var, int[] iArr, int i10) {
        int i11 = 0;
        C1774a.h(iArr.length > 0);
        this.f764d = i10;
        this.f761a = (a0) C1774a.f(a0Var);
        int length = iArr.length;
        this.f762b = length;
        this.f765e = new C1276u[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.f765e[i12] = a0Var.c(iArr[i12]);
        }
        Arrays.sort(this.f765e, new Comparator() { // from class: B1.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC0687c.v((C1276u) obj, (C1276u) obj2);
            }
        });
        this.f763c = new int[this.f762b];
        while (true) {
            int i13 = this.f762b;
            if (i11 >= i13) {
                this.f766f = new long[i13];
                return;
            } else {
                this.f763c[i11] = a0Var.d(this.f765e[i11]);
                i11++;
            }
        }
    }

    @Override // B1.z
    public void disable() {
    }

    @Override // B1.z
    public void enable() {
    }

    @Override // B1.z
    public void p(float f10) {
    }
}
