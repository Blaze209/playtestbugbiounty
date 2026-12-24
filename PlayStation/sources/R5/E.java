package R5;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: PoolParams.java */
/* JADX INFO: loaded from: classes2.dex */
public class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseIntArray f7756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7760g;

    public E(int i10, int i11, SparseIntArray sparseIntArray) {
        this(i10, i11, sparseIntArray, 0, Integer.MAX_VALUE, -1);
    }

    public E(int i10, int i11, SparseIntArray sparseIntArray, int i12, int i13, int i14) {
        L4.k.i(i10 >= 0 && i11 >= i10);
        this.f7755b = i10;
        this.f7754a = i11;
        this.f7756c = sparseIntArray;
        this.f7757d = i12;
        this.f7758e = i13;
        this.f7760g = i14;
    }
}
