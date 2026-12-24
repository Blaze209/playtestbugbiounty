package p005a2;

import Z0.C1276u;

/* JADX INFO: compiled from: Track.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1276u f13220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f13222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f13223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f13224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t[] f13225k;

    public s(int i10, int i11, long j10, long j11, long j12, C1276u c1276u, int i12, t[] tVarArr, int i13, long[] jArr, long[] jArr2) {
        this.f13215a = i10;
        this.f13216b = i11;
        this.f13217c = j10;
        this.f13218d = j11;
        this.f13219e = j12;
        this.f13220f = c1276u;
        this.f13221g = i12;
        this.f13225k = tVarArr;
        this.f13224j = i13;
        this.f13222h = jArr;
        this.f13223i = jArr2;
    }

    public t a(int i10) {
        t[] tVarArr = this.f13225k;
        if (tVarArr == null) {
            return null;
        }
        return tVarArr[i10];
    }
}
