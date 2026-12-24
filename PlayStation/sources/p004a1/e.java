package p004a1;

import java.nio.ShortBuffer;
import java.util.Arrays;
import p037c1.C1774a;

/* JADX INFO: compiled from: Sonic.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f13028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f13029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f13030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f13031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f13032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f13033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final short[] f13034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[] f13035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f13037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f13038m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[] f13039n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f13040o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13041p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13042q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13043r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13044s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f13045t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f13046u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13047v;

    public e(int i10, int i11, float f10, float f11, int i12) {
        this.f13026a = i10;
        this.f13027b = i11;
        this.f13028c = f10;
        this.f13029d = f11;
        this.f13030e = i10 / i12;
        this.f13031f = i10 / 400;
        int i13 = i10 / 65;
        this.f13032g = i13;
        int i14 = i13 * 2;
        this.f13033h = i14;
        this.f13034i = new short[i14];
        this.f13035j = new short[i14 * i11];
        this.f13037l = new short[i14 * i11];
        this.f13039n = new short[i14 * i11];
    }

    private void a(float f10, int i10) {
        int i11;
        int i12;
        if (this.f13038m == i10) {
            return;
        }
        int i13 = this.f13026a;
        int i14 = (int) (i13 / f10);
        while (true) {
            if (i14 <= 16384 && i13 <= 16384) {
                break;
            }
            i14 /= 2;
            i13 /= 2;
        }
        o(i10);
        int i15 = 0;
        while (true) {
            int i16 = this.f13040o;
            if (i15 >= i16 - 1) {
                u(i16 - 1);
                return;
            }
            while (true) {
                i11 = this.f13041p;
                int i17 = (i11 + 1) * i14;
                i12 = this.f13042q;
                if (i17 <= i12 * i13) {
                    break;
                }
                this.f13037l = f(this.f13037l, this.f13038m, 1);
                int i18 = 0;
                while (true) {
                    int i19 = this.f13027b;
                    if (i18 < i19) {
                        this.f13037l[(this.f13038m * i19) + i18] = n(this.f13039n, (i19 * i15) + i18, i13, i14);
                        i18++;
                    }
                }
                this.f13042q++;
                this.f13038m++;
            }
            int i20 = i11 + 1;
            this.f13041p = i20;
            if (i20 == i13) {
                this.f13041p = 0;
                C1774a.h(i12 == i14);
                this.f13042q = 0;
            }
            i15++;
        }
    }

    private void b(float f10) {
        int iW;
        int i10 = this.f13036k;
        if (i10 < this.f13033h) {
            return;
        }
        int i11 = 0;
        do {
            if (this.f13043r > 0) {
                iW = c(i11);
            } else {
                int iG = g(this.f13035j, i11);
                iW = ((double) f10) > 1.0d ? iG + w(this.f13035j, i11, f10, iG) : m(this.f13035j, i11, f10, iG);
            }
            i11 += iW;
        } while (this.f13033h + i11 <= i10);
        v(i11);
    }

    private int c(int i10) {
        int iMin = Math.min(this.f13033h, this.f13043r);
        d(this.f13035j, i10, iMin);
        this.f13043r -= iMin;
        return iMin;
    }

    private void d(short[] sArr, int i10, int i11) {
        short[] sArrF = f(this.f13037l, this.f13038m, i11);
        this.f13037l = sArrF;
        int i12 = this.f13027b;
        System.arraycopy(sArr, i10 * i12, sArrF, this.f13038m * i12, i12 * i11);
        this.f13038m += i11;
    }

    private void e(short[] sArr, int i10, int i11) {
        int i12 = this.f13033h / i11;
        int i13 = this.f13027b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f13034i[i16] = (short) (i17 / i14);
        }
    }

    private short[] f(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f13027b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    private int g(short[] sArr, int i10) {
        int iH;
        int i11 = this.f13026a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f13027b == 1 && i12 == 1) {
            iH = h(sArr, i10, this.f13031f, this.f13032g);
        } else {
            e(sArr, i10, i12);
            int iH2 = h(this.f13034i, 0, this.f13031f / i12, this.f13032g / i12);
            if (i12 != 1) {
                int i13 = iH2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f13031f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f13032g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f13027b == 1) {
                    iH = h(sArr, i10, i15, i16);
                } else {
                    e(sArr, i10, 1);
                    iH = h(this.f13034i, 0, i15, i16);
                }
            } else {
                iH = iH2;
            }
        }
        int i19 = q(this.f13046u, this.f13047v) ? this.f13044s : iH;
        this.f13045t = this.f13046u;
        this.f13044s = iH;
        return i19;
    }

    private int h(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f13027b;
        int i14 = 255;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int iAbs = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
            }
            if (iAbs * i16 < i15 * i11) {
                i16 = i11;
                i15 = iAbs;
            }
            if (iAbs * i14 > i17 * i11) {
                i14 = i11;
                i17 = iAbs;
            }
            i11++;
        }
        this.f13046u = i15 / i16;
        this.f13047v = i17 / i14;
        return i16;
    }

    private int m(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 < 0.5f) {
            i12 = (int) ((i11 * f10) / (1.0f - f10));
        } else {
            this.f13043r = (int) ((i11 * ((2.0f * f10) - 1.0f)) / (1.0f - f10));
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrF = f(this.f13037l, this.f13038m, i13);
        this.f13037l = sArrF;
        int i14 = this.f13027b;
        System.arraycopy(sArr, i10 * i14, sArrF, this.f13038m * i14, i14 * i11);
        p(i12, this.f13027b, this.f13037l, this.f13038m + i11, sArr, i10 + i11, sArr, i10);
        this.f13038m += i13;
        return i12;
    }

    private short n(short[] sArr, int i10, int i11, int i12) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.f13027b];
        int i13 = this.f13042q * i11;
        int i14 = this.f13041p;
        int i15 = i14 * i12;
        int i16 = (i14 + 1) * i12;
        int i17 = i16 - i13;
        int i18 = i16 - i15;
        return (short) (((s10 * i17) + ((i18 - i17) * s11)) / i18);
    }

    private void o(int i10) {
        int i11 = this.f13038m - i10;
        short[] sArrF = f(this.f13039n, this.f13040o, i11);
        this.f13039n = sArrF;
        short[] sArr = this.f13037l;
        int i12 = this.f13027b;
        System.arraycopy(sArr, i10 * i12, sArrF, this.f13040o * i12, i12 * i11);
        this.f13038m = i10;
        this.f13040o += i11;
    }

    private static void p(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr2[i18] * (i10 - i19)) + (sArr3[i17] * i19)) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    private boolean q(int i10, int i11) {
        return i10 != 0 && this.f13044s != 0 && i11 <= i10 * 3 && i10 * 2 > this.f13045t * 3;
    }

    private void r() {
        int i10 = this.f13038m;
        float f10 = this.f13028c;
        float f11 = this.f13029d;
        float f12 = f10 / f11;
        float f13 = this.f13030e * f11;
        double d10 = f12;
        if (d10 > 1.00001d || d10 < 0.99999d) {
            b(f12);
        } else {
            d(this.f13035j, 0, this.f13036k);
            this.f13036k = 0;
        }
        if (f13 != 1.0f) {
            a(f13, i10);
        }
    }

    private void u(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.f13039n;
        int i11 = this.f13027b;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.f13040o - i10) * i11);
        this.f13040o -= i10;
    }

    private void v(int i10) {
        int i11 = this.f13036k - i10;
        short[] sArr = this.f13035j;
        int i12 = this.f13027b;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.f13036k = i11;
    }

    private int w(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 >= 2.0f) {
            i12 = (int) (i11 / (f10 - 1.0f));
        } else {
            this.f13043r = (int) ((i11 * (2.0f - f10)) / (f10 - 1.0f));
            i12 = i11;
        }
        short[] sArrF = f(this.f13037l, this.f13038m, i12);
        this.f13037l = sArrF;
        p(i12, this.f13027b, sArrF, this.f13038m, sArr, i10, sArr, i10 + i11);
        this.f13038m += i12;
        return i12;
    }

    public void i() {
        this.f13036k = 0;
        this.f13038m = 0;
        this.f13040o = 0;
        this.f13041p = 0;
        this.f13042q = 0;
        this.f13043r = 0;
        this.f13044s = 0;
        this.f13045t = 0;
        this.f13046u = 0;
        this.f13047v = 0;
    }

    public void j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f13027b, this.f13038m);
        shortBuffer.put(this.f13037l, 0, this.f13027b * iMin);
        int i10 = this.f13038m - iMin;
        this.f13038m = i10;
        short[] sArr = this.f13037l;
        int i11 = this.f13027b;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }

    public int k() {
        return this.f13038m * this.f13027b * 2;
    }

    public int l() {
        return this.f13036k * this.f13027b * 2;
    }

    public void s() {
        int i10;
        int i11 = this.f13036k;
        float f10 = this.f13028c;
        float f11 = this.f13029d;
        int i12 = this.f13038m + ((int) ((((i11 / (f10 / f11)) + this.f13040o) / (this.f13030e * f11)) + 0.5f));
        this.f13035j = f(this.f13035j, i11, (this.f13033h * 2) + i11);
        int i13 = 0;
        while (true) {
            i10 = this.f13033h;
            int i14 = this.f13027b;
            if (i13 >= i10 * 2 * i14) {
                break;
            }
            this.f13035j[(i14 * i11) + i13] = 0;
            i13++;
        }
        this.f13036k += i10 * 2;
        r();
        if (this.f13038m > i12) {
            this.f13038m = i12;
        }
        this.f13036k = 0;
        this.f13043r = 0;
        this.f13040o = 0;
    }

    public void t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.f13027b;
        int i11 = iRemaining / i10;
        short[] sArrF = f(this.f13035j, this.f13036k, i11);
        this.f13035j = sArrF;
        shortBuffer.get(sArrF, this.f13036k * this.f13027b, ((i10 * i11) * 2) / 2);
        this.f13036k += i11;
        r();
    }
}
