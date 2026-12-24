package Z1;

import G1.F;
import p037c1.C;
import p037c1.S;

/* JADX INFO: compiled from: XingFrame.java */
/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.a f12447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f12452f;

    private i(F.a aVar, long j10, long j11, long[] jArr, int i10, int i11) {
        this.f12447a = new F.a(aVar);
        this.f12448b = j10;
        this.f12449c = j11;
        this.f12452f = jArr;
        this.f12450d = i10;
        this.f12451e = i11;
    }

    public static i b(F.a aVar, C c10) {
        long[] jArr;
        int i10;
        int i11;
        int iQ = c10.q();
        int iL = (iQ & 1) != 0 ? c10.L() : -1;
        long J10 = (iQ & 2) != 0 ? c10.J() : -1L;
        if ((iQ & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr2[i12] = c10.H();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iQ & 8) != 0) {
            c10.V(4);
        }
        if (c10.a() >= 24) {
            c10.V(21);
            int iK = c10.K();
            i11 = iK & 4095;
            i10 = (16773120 & iK) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new i(aVar, iL, J10, jArr, i10, i11);
    }

    public long a() {
        long j10 = this.f12448b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        F.a aVar = this.f12447a;
        return S.q1((j10 * ((long) aVar.f2721g)) - 1, aVar.f2718d);
    }
}
