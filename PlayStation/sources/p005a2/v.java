package p005a2;

import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: TrackSampleTable.java */
/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f13249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f13251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f13252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f13254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f13255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f13256h;

    public v(s sVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        C1774a.a(iArr.length == jArr2.length);
        C1774a.a(jArr.length == jArr2.length);
        C1774a.a(iArr2.length == jArr2.length);
        this.f13249a = sVar;
        this.f13251c = jArr;
        this.f13252d = iArr;
        this.f13253e = i10;
        this.f13254f = jArr2;
        this.f13255g = iArr2;
        this.f13256h = j10;
        this.f13250b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j10) {
        for (int iK = S.k(this.f13254f, j10, true, false); iK >= 0; iK--) {
            if ((this.f13255g[iK] & 1) != 0) {
                return iK;
            }
        }
        return -1;
    }

    public int b(long j10) {
        for (int iG = S.g(this.f13254f, j10, true, false); iG < this.f13254f.length; iG++) {
            if ((this.f13255g[iG] & 1) != 0) {
                return iG;
            }
        }
        return -1;
    }
}
