package p102g2;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import p037c1.C;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p054d2.d;
import p054d2.r;

/* JADX INFO: compiled from: PgsParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f33789a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f33790b = new C();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0403a f33791c = new C0403a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f33792d;

    /* JADX INFO: renamed from: g2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PgsParser.java */
    private static final class C0403a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C f33793a = new C();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f33794b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f33795c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f33796d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f33797e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f33798f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f33799g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f33800h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f33801i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(C c10, int i10) {
            int iK;
            if (i10 < 4) {
                return;
            }
            c10.V(3);
            int i11 = i10 - 4;
            if ((c10.H() & 128) != 0) {
                if (i11 < 7 || (iK = c10.K()) < 4) {
                    return;
                }
                this.f33800h = c10.N();
                this.f33801i = c10.N();
                this.f33793a.Q(iK - 4);
                i11 = i10 - 11;
            }
            int iF = this.f33793a.f();
            int iG = this.f33793a.g();
            if (iF >= iG || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iG - iF);
            c10.l(this.f33793a.e(), iF, iMin);
            this.f33793a.U(iF + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(C c10, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f33796d = c10.N();
            this.f33797e = c10.N();
            c10.V(11);
            this.f33798f = c10.N();
            this.f33799g = c10.N();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(C c10, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            c10.V(2);
            Arrays.fill(this.f33794b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iH = c10.H();
                int iH2 = c10.H();
                int iH3 = c10.H();
                int iH4 = c10.H();
                double d10 = iH2;
                double d11 = iH3 - 128;
                double d12 = iH4 - 128;
                this.f33794b[iH] = (S.s((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (c10.H() << 24) | (S.s((int) ((1.402d * d11) + d10), 0, 255) << 16) | S.s((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f33795c = true;
        }

        public p021b1.a d() {
            int iH;
            if (this.f33796d == 0 || this.f33797e == 0 || this.f33800h == 0 || this.f33801i == 0 || this.f33793a.g() == 0 || this.f33793a.f() != this.f33793a.g() || !this.f33795c) {
                return null;
            }
            this.f33793a.U(0);
            int i10 = this.f33800h * this.f33801i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int iH2 = this.f33793a.H();
                if (iH2 != 0) {
                    iH = i11 + 1;
                    iArr[i11] = this.f33794b[iH2];
                } else {
                    int iH3 = this.f33793a.H();
                    if (iH3 != 0) {
                        iH = ((iH3 & 64) == 0 ? iH3 & 63 : ((iH3 & 63) << 8) | this.f33793a.H()) + i11;
                        Arrays.fill(iArr, i11, iH, (iH3 & 128) == 0 ? this.f33794b[0] : this.f33794b[this.f33793a.H()]);
                    }
                }
                i11 = iH;
            }
            return new b1.a.b().f(Bitmap.createBitmap(iArr, this.f33800h, this.f33801i, Bitmap.Config.ARGB_8888)).k(this.f33798f / this.f33796d).l(0).h(this.f33799g / this.f33797e, 0).i(0).n(this.f33800h / this.f33796d).g(this.f33801i / this.f33797e).a();
        }

        public void h() {
            this.f33796d = 0;
            this.f33797e = 0;
            this.f33798f = 0;
            this.f33799g = 0;
            this.f33800h = 0;
            this.f33801i = 0;
            this.f33793a.Q(0);
            this.f33795c = false;
        }
    }

    private void d(C c10) {
        if (c10.a() <= 0 || c10.j() != 120) {
            return;
        }
        if (this.f33792d == null) {
            this.f33792d = new Inflater();
        }
        if (S.K0(c10, this.f33790b, this.f33792d)) {
            c10.S(this.f33790b.e(), this.f33790b.g());
        }
    }

    private static p021b1.a e(C c10, C0403a c0403a) {
        int iG = c10.g();
        int iH = c10.H();
        int iN = c10.N();
        int iF = c10.f() + iN;
        p021b1.a aVarD = null;
        if (iF > iG) {
            c10.U(iG);
            return null;
        }
        if (iH != 128) {
            switch (iH) {
                case 20:
                    c0403a.g(c10, iN);
                    break;
                case 21:
                    c0403a.e(c10, iN);
                    break;
                case 22:
                    c0403a.f(c10, iN);
                    break;
            }
        } else {
            aVarD = c0403a.d();
            c0403a.h();
        }
        c10.U(iF);
        return aVarD;
    }

    @Override // p054d2.r
    public void b(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1782i<d> interfaceC1782i) {
        this.f33789a.S(bArr, i11 + i10);
        this.f33789a.U(i10);
        d(this.f33789a);
        this.f33791c.h();
        ArrayList arrayList = new ArrayList();
        while (this.f33789a.a() >= 3) {
            p021b1.a aVarE = e(this.f33789a, this.f33791c);
            if (aVarE != null) {
                arrayList.add(aVarE);
            }
        }
        interfaceC1782i.accept(new d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p054d2.r
    public int c() {
        return 2;
    }
}
