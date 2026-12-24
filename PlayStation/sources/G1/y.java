package G1;

import Z0.C1276u;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlacStreamMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f2906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f2907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Z0.H f2908l;

    /* JADX INFO: compiled from: FlacStreamMetadata.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f2909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f2910b;

        public a(long[] jArr, long[] jArr2) {
            this.f2909a = jArr;
            this.f2910b = jArr2;
        }
    }

    public y(byte[] bArr, int i10) {
        p037c1.B b10 = new p037c1.B(bArr);
        b10.p(i10 * 8);
        this.f2897a = b10.h(16);
        this.f2898b = b10.h(16);
        this.f2899c = b10.h(24);
        this.f2900d = b10.h(24);
        int iH = b10.h(20);
        this.f2901e = iH;
        this.f2902f = j(iH);
        this.f2903g = b10.h(3) + 1;
        int iH2 = b10.h(5) + 1;
        this.f2904h = iH2;
        this.f2905i = e(iH2);
        this.f2906j = b10.j(36);
        this.f2907k = null;
        this.f2908l = null;
    }

    private static int e(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int j(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public y a(List<S1.a> list) {
        return new y(this.f2897a, this.f2898b, this.f2899c, this.f2900d, this.f2901e, this.f2903g, this.f2904h, this.f2906j, this.f2907k, h(new Z0.H(list)));
    }

    public y b(a aVar) {
        return new y(this.f2897a, this.f2898b, this.f2899c, this.f2900d, this.f2901e, this.f2903g, this.f2904h, this.f2906j, aVar, this.f2908l);
    }

    public y c(List<String> list) {
        return new y(this.f2897a, this.f2898b, this.f2899c, this.f2900d, this.f2901e, this.f2903g, this.f2904h, this.f2906j, this.f2907k, h(S.d(list)));
    }

    public long d() {
        long j10;
        long j11;
        int i10 = this.f2900d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f2899c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f2897a;
            j10 = ((((i11 != this.f2898b || i11 <= 0) ? 4096L : i11) * ((long) this.f2903g)) * ((long) this.f2904h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public long f() {
        long j10 = this.f2906j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f2901e);
    }

    public C1276u g(byte[] bArr, Z0.H h10) {
        bArr[4] = -128;
        int i10 = this.f2900d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new C1276u.b().o0("audio/flac").f0(i10).N(this.f2903g).p0(this.f2901e).i0(p037c1.S.o0(this.f2904h)).b0(Collections.singletonList(bArr)).h0(h(h10)).K();
    }

    public Z0.H h(Z0.H h10) {
        Z0.H h11 = this.f2908l;
        return h11 == null ? h10 : h11.b(h10);
    }

    public long i(long j10) {
        return p037c1.S.t((j10 * ((long) this.f2901e)) / 1000000, 0L, this.f2906j - 1);
    }

    private y(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, Z0.H h10) {
        this.f2897a = i10;
        this.f2898b = i11;
        this.f2899c = i12;
        this.f2900d = i13;
        this.f2901e = i14;
        this.f2902f = j(i14);
        this.f2903g = i15;
        this.f2904h = i16;
        this.f2905i = e(i16);
        this.f2906j = j10;
        this.f2907k = aVar;
        this.f2908l = h10;
    }
}
