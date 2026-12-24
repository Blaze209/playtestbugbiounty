package Z0;

import T8.AbstractC1093y;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.media3.common.BundleListRetriever;
import java.util.ArrayList;
import p037c1.C1774a;
import p037c1.C1777d;

/* JADX INFO: compiled from: Timeline.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y f11991a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f11992b = p037c1.S.L0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f11993c = p037c1.S.L0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f11994d = p037c1.S.L0(2);

    /* JADX INFO: compiled from: Timeline.java */
    class a extends Y {
        a() {
        }

        @Override // Z0.Y
        public int f(Object obj) {
            return -1;
        }

        @Override // Z0.Y
        public b k(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // Z0.Y
        public int m() {
            return 0;
        }

        @Override // Z0.Y
        public Object q(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // Z0.Y
        public d s(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // Z0.Y
        public int t() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f11995h = p037c1.S.L0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f11996i = p037c1.S.L0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f11997j = p037c1.S.L0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f11998k = p037c1.S.L0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f11999l = p037c1.S.L0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f12000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f12001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f12003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12004e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12005f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private C1257a f12006g = C1257a.f12043g;

        public static b b(Bundle bundle) {
            int i10 = bundle.getInt(f11995h, 0);
            long j10 = bundle.getLong(f11996i, -9223372036854775807L);
            long j11 = bundle.getLong(f11997j, 0L);
            boolean z10 = bundle.getBoolean(f11998k, false);
            Bundle bundle2 = bundle.getBundle(f11999l);
            C1257a c1257aA = bundle2 != null ? C1257a.a(bundle2) : C1257a.f12043g;
            b bVar = new b();
            bVar.w(null, null, i10, j10, j11, c1257aA, z10);
            return bVar;
        }

        public int c(int i10) {
            return this.f12006g.b(i10).f12065b;
        }

        public long d(int i10, int i11) {
            C1257a.C0168a c0168aB = this.f12006g.b(i10);
            if (c0168aB.f12065b != -1) {
                return c0168aB.f12070g[i11];
            }
            return -9223372036854775807L;
        }

        public int e() {
            return this.f12006g.f12050b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return p037c1.S.f(this.f12000a, bVar.f12000a) && p037c1.S.f(this.f12001b, bVar.f12001b) && this.f12002c == bVar.f12002c && this.f12003d == bVar.f12003d && this.f12004e == bVar.f12004e && this.f12005f == bVar.f12005f && p037c1.S.f(this.f12006g, bVar.f12006g);
        }

        public int f(long j10) {
            return this.f12006g.c(j10, this.f12003d);
        }

        public int g(long j10) {
            return this.f12006g.d(j10, this.f12003d);
        }

        public long h(int i10) {
            return this.f12006g.b(i10).f12064a;
        }

        public int hashCode() {
            Object obj = this.f12000a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f12001b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f12002c) * 31;
            long j10 = this.f12003d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f12004e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f12005f ? 1 : 0)) * 31) + this.f12006g.hashCode();
        }

        public long i() {
            return this.f12006g.f12051c;
        }

        public int j(int i10, int i11) {
            C1257a.C0168a c0168aB = this.f12006g.b(i10);
            if (c0168aB.f12065b != -1) {
                return c0168aB.f12069f[i11];
            }
            return 0;
        }

        public long k(int i10) {
            return this.f12006g.b(i10).f12071h;
        }

        public long l() {
            return p037c1.S.M1(this.f12003d);
        }

        public long m() {
            return this.f12003d;
        }

        public int n(int i10) {
            return this.f12006g.b(i10).e();
        }

        public int o(int i10, int i11) {
            return this.f12006g.b(i10).h(i11);
        }

        public long p() {
            return p037c1.S.M1(this.f12004e);
        }

        public long q() {
            return this.f12004e;
        }

        public int r() {
            return this.f12006g.f12053e;
        }

        public boolean s(int i10) {
            return !this.f12006g.b(i10).i();
        }

        public boolean t(int i10) {
            return i10 == e() - 1 && this.f12006g.e(i10);
        }

        public boolean u(int i10) {
            return this.f12006g.b(i10).f12072i;
        }

        public b v(Object obj, Object obj2, int i10, long j10, long j11) {
            return w(obj, obj2, i10, j10, j11, C1257a.f12043g, false);
        }

        public b w(Object obj, Object obj2, int i10, long j10, long j11, C1257a c1257a, boolean z10) {
            this.f12000a = obj;
            this.f12001b = obj2;
            this.f12002c = i10;
            this.f12003d = j10;
            this.f12004e = j11;
            this.f12006g = c1257a;
            this.f12005f = z10;
            return this;
        }

        public Bundle x() {
            Bundle bundle = new Bundle();
            int i10 = this.f12002c;
            if (i10 != 0) {
                bundle.putInt(f11995h, i10);
            }
            long j10 = this.f12003d;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f11996i, j10);
            }
            long j11 = this.f12004e;
            if (j11 != 0) {
                bundle.putLong(f11997j, j11);
            }
            boolean z10 = this.f12005f;
            if (z10) {
                bundle.putBoolean(f11998k, z10);
            }
            if (!this.f12006g.equals(C1257a.f12043g)) {
                bundle.putBundle(f11999l, this.f12006g.g());
            }
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class c extends Y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AbstractC1093y<d> f12007e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AbstractC1093y<b> f12008f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f12009g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f12010h;

        public c(AbstractC1093y<d> abstractC1093y, AbstractC1093y<b> abstractC1093y2, int[] iArr) {
            C1774a.a(abstractC1093y.size() == iArr.length);
            this.f12007e = abstractC1093y;
            this.f12008f = abstractC1093y2;
            this.f12009g = iArr;
            this.f12010h = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f12010h[iArr[i10]] = i10;
            }
        }

        @Override // Z0.Y
        public int e(boolean z10) {
            if (u()) {
                return -1;
            }
            if (z10) {
                return this.f12009g[0];
            }
            return 0;
        }

        @Override // Z0.Y
        public int f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // Z0.Y
        public int g(boolean z10) {
            if (u()) {
                return -1;
            }
            return z10 ? this.f12009g[t() - 1] : t() - 1;
        }

        @Override // Z0.Y
        public int i(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != g(z10)) {
                return z10 ? this.f12009g[this.f12010h[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return e(z10);
            }
            return -1;
        }

        @Override // Z0.Y
        public b k(int i10, b bVar, boolean z10) {
            b bVar2 = this.f12008f.get(i10);
            bVar.w(bVar2.f12000a, bVar2.f12001b, bVar2.f12002c, bVar2.f12003d, bVar2.f12004e, bVar2.f12006g, bVar2.f12005f);
            return bVar;
        }

        @Override // Z0.Y
        public int m() {
            return this.f12008f.size();
        }

        @Override // Z0.Y
        public int p(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != e(z10)) {
                return z10 ? this.f12009g[this.f12010h[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return g(z10);
            }
            return -1;
        }

        @Override // Z0.Y
        public Object q(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // Z0.Y
        public d s(int i10, d dVar, long j10) {
            d dVar2 = this.f12007e.get(i10);
            dVar.h(dVar2.f12027a, dVar2.f12029c, dVar2.f12030d, dVar2.f12031e, dVar2.f12032f, dVar2.f12033g, dVar2.f12034h, dVar2.f12035i, dVar2.f12036j, dVar2.f12038l, dVar2.f12039m, dVar2.f12040n, dVar2.f12041o, dVar2.f12042p);
            dVar.f12037k = dVar2.f12037k;
            return dVar;
        }

        @Override // Z0.Y
        public int t() {
            return this.f12007e.size();
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public Object f12028b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f12030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12031e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f12032f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f12033g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f12034h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f12035i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public A.g f12036j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12037k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f12038l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f12039m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12040n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f12041o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f12042p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f12017q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f12018r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final A f12019s = new A.c().c("androidx.media3.common.Timeline").i(Uri.EMPTY).a();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f12020t = p037c1.S.L0(1);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f12021u = p037c1.S.L0(2);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f12022v = p037c1.S.L0(3);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f12023w = p037c1.S.L0(4);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f12024x = p037c1.S.L0(5);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f12025y = p037c1.S.L0(6);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f12026z = p037c1.S.L0(7);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final String f12011A = p037c1.S.L0(8);

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f12012B = p037c1.S.L0(9);

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final String f12013C = p037c1.S.L0(10);

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final String f12014D = p037c1.S.L0(11);

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final String f12015E = p037c1.S.L0(12);

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final String f12016F = p037c1.S.L0(13);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f12027a = f12017q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A f12029c = f12019s;

        public static d a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f12020t);
            A aB = bundle2 != null ? A.b(bundle2) : A.f11665i;
            long j10 = bundle.getLong(f12021u, -9223372036854775807L);
            long j11 = bundle.getLong(f12022v, -9223372036854775807L);
            long j12 = bundle.getLong(f12023w, -9223372036854775807L);
            boolean z10 = bundle.getBoolean(f12024x, false);
            boolean z11 = bundle.getBoolean(f12025y, false);
            Bundle bundle3 = bundle.getBundle(f12026z);
            A.g gVarB = bundle3 != null ? A.g.b(bundle3) : null;
            boolean z12 = bundle.getBoolean(f12011A, false);
            long j13 = bundle.getLong(f12012B, 0L);
            long j14 = bundle.getLong(f12013C, -9223372036854775807L);
            int i10 = bundle.getInt(f12014D, 0);
            int i11 = bundle.getInt(f12015E, 0);
            long j15 = bundle.getLong(f12016F, 0L);
            d dVar = new d();
            dVar.h(f12018r, aB, null, j10, j11, j12, z10, z11, gVarB, j13, j14, i10, i11, j15);
            dVar.f12037k = z12;
            return dVar;
        }

        public long b() {
            return p037c1.S.n0(this.f12033g);
        }

        public long c() {
            return p037c1.S.M1(this.f12038l);
        }

        public long d() {
            return this.f12038l;
        }

        public long e() {
            return p037c1.S.M1(this.f12039m);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return p037c1.S.f(this.f12027a, dVar.f12027a) && p037c1.S.f(this.f12029c, dVar.f12029c) && p037c1.S.f(this.f12030d, dVar.f12030d) && p037c1.S.f(this.f12036j, dVar.f12036j) && this.f12031e == dVar.f12031e && this.f12032f == dVar.f12032f && this.f12033g == dVar.f12033g && this.f12034h == dVar.f12034h && this.f12035i == dVar.f12035i && this.f12037k == dVar.f12037k && this.f12038l == dVar.f12038l && this.f12039m == dVar.f12039m && this.f12040n == dVar.f12040n && this.f12041o == dVar.f12041o && this.f12042p == dVar.f12042p;
        }

        public long f() {
            return this.f12042p;
        }

        public boolean g() {
            return this.f12036j != null;
        }

        public d h(Object obj, A a10, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, A.g gVar, long j13, long j14, int i10, int i11, long j15) {
            A.h hVar;
            this.f12027a = obj;
            this.f12029c = a10 != null ? a10 : f12019s;
            this.f12028b = (a10 == null || (hVar = a10.f11673b) == null) ? null : hVar.f11779i;
            this.f12030d = obj2;
            this.f12031e = j10;
            this.f12032f = j11;
            this.f12033g = j12;
            this.f12034h = z10;
            this.f12035i = z11;
            this.f12036j = gVar;
            this.f12038l = j13;
            this.f12039m = j14;
            this.f12040n = i10;
            this.f12041o = i11;
            this.f12042p = j15;
            this.f12037k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f12027a.hashCode()) * 31) + this.f12029c.hashCode()) * 31;
            Object obj = this.f12030d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            A.g gVar = this.f12036j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f12031e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f12032f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f12033g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f12034h ? 1 : 0)) * 31) + (this.f12035i ? 1 : 0)) * 31) + (this.f12037k ? 1 : 0)) * 31;
            long j13 = this.f12038l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f12039m;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f12040n) * 31) + this.f12041o) * 31;
            long j15 = this.f12042p;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        public Bundle i() {
            Bundle bundle = new Bundle();
            if (!A.f11665i.equals(this.f12029c)) {
                bundle.putBundle(f12020t, this.f12029c.e());
            }
            long j10 = this.f12031e;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f12021u, j10);
            }
            long j11 = this.f12032f;
            if (j11 != -9223372036854775807L) {
                bundle.putLong(f12022v, j11);
            }
            long j12 = this.f12033g;
            if (j12 != -9223372036854775807L) {
                bundle.putLong(f12023w, j12);
            }
            boolean z10 = this.f12034h;
            if (z10) {
                bundle.putBoolean(f12024x, z10);
            }
            boolean z11 = this.f12035i;
            if (z11) {
                bundle.putBoolean(f12025y, z11);
            }
            A.g gVar = this.f12036j;
            if (gVar != null) {
                bundle.putBundle(f12026z, gVar.c());
            }
            boolean z12 = this.f12037k;
            if (z12) {
                bundle.putBoolean(f12011A, z12);
            }
            long j13 = this.f12038l;
            if (j13 != 0) {
                bundle.putLong(f12012B, j13);
            }
            long j14 = this.f12039m;
            if (j14 != -9223372036854775807L) {
                bundle.putLong(f12013C, j14);
            }
            int i10 = this.f12040n;
            if (i10 != 0) {
                bundle.putInt(f12014D, i10);
            }
            int i11 = this.f12041o;
            if (i11 != 0) {
                bundle.putInt(f12015E, i11);
            }
            long j15 = this.f12042p;
            if (j15 != 0) {
                bundle.putLong(f12016F, j15);
            }
            return bundle;
        }
    }

    protected Y() {
    }

    public static Y b(Bundle bundle) {
        AbstractC1093y abstractC1093yC = c(new S8.f() { // from class: Z0.W
            @Override // S8.f
            public final Object apply(Object obj) {
                return Y.d.a((Bundle) obj);
            }
        }, bundle.getBinder(f11992b));
        AbstractC1093y abstractC1093yC2 = c(new S8.f() { // from class: Z0.X
            @Override // S8.f
            public final Object apply(Object obj) {
                return Y.b.b((Bundle) obj);
            }
        }, bundle.getBinder(f11993c));
        int[] intArray = bundle.getIntArray(f11994d);
        if (intArray == null) {
            intArray = d(abstractC1093yC.size());
        }
        return new c(abstractC1093yC, abstractC1093yC2, intArray);
    }

    private static <T> AbstractC1093y<T> c(S8.f<Bundle, T> fVar, IBinder iBinder) {
        return iBinder == null ? AbstractC1093y.z() : C1777d.d(fVar, BundleListRetriever.a(iBinder));
    }

    private static int[] d(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    public final Y a(int i10) {
        if (t() == 1) {
            return this;
        }
        d dVarS = s(i10, new d(), 0L);
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        int i11 = dVarS.f12040n;
        while (true) {
            int i12 = dVarS.f12041o;
            if (i11 > i12) {
                dVarS.f12041o = i12 - dVarS.f12040n;
                dVarS.f12040n = 0;
                return new c(AbstractC1093y.A(dVarS), aVarS.k(), new int[]{0});
            }
            b bVarK = k(i11, new b(), true);
            bVarK.f12002c = 0;
            aVarS.a(bVarK);
            i11++;
        }
    }

    public int e(boolean z10) {
        return u() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        int iG;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y10 = (Y) obj;
        if (y10.t() != t() || y10.m() != m()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i10 = 0; i10 < t(); i10++) {
            if (!r(i10, dVar).equals(y10.r(i10, dVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < m(); i11++) {
            if (!k(i11, bVar, true).equals(y10.k(i11, bVar2, true))) {
                return false;
            }
        }
        int iE = e(true);
        if (iE != y10.e(true) || (iG = g(true)) != y10.g(true)) {
            return false;
        }
        while (iE != iG) {
            int i12 = i(iE, 0, true);
            if (i12 != y10.i(iE, 0, true)) {
                return false;
            }
            iE = i12;
        }
        return true;
    }

    public abstract int f(Object obj);

    public int g(boolean z10) {
        if (u()) {
            return -1;
        }
        return t() - 1;
    }

    public final int h(int i10, b bVar, d dVar, int i11, boolean z10) {
        int i12 = j(i10, bVar).f12002c;
        if (r(i12, dVar).f12041o != i10) {
            return i10 + 1;
        }
        int i13 = i(i12, i11, z10);
        if (i13 == -1) {
            return -1;
        }
        return r(i13, dVar).f12040n;
    }

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iT = 217 + t();
        for (int i10 = 0; i10 < t(); i10++) {
            iT = (iT * 31) + r(i10, dVar).hashCode();
        }
        int iM = (iT * 31) + m();
        for (int i11 = 0; i11 < m(); i11++) {
            iM = (iM * 31) + k(i11, bVar, true).hashCode();
        }
        int iE = e(true);
        while (iE != -1) {
            iM = (iM * 31) + iE;
            iE = i(iE, 0, true);
        }
        return iM;
    }

    public int i(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == g(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == g(z10) ? e(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public final b j(int i10, b bVar) {
        return k(i10, bVar, false);
    }

    public abstract b k(int i10, b bVar, boolean z10);

    public b l(Object obj, b bVar) {
        return k(f(obj), bVar, true);
    }

    public abstract int m();

    public final Pair<Object, Long> n(d dVar, b bVar, int i10, long j10) {
        return (Pair) C1774a.f(o(dVar, bVar, i10, j10, 0L));
    }

    public final Pair<Object, Long> o(d dVar, b bVar, int i10, long j10, long j11) {
        C1774a.c(i10, 0, t());
        s(i10, dVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = dVar.d();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = dVar.f12040n;
        j(i11, bVar);
        while (i11 < dVar.f12041o && bVar.f12004e != j10) {
            int i12 = i11 + 1;
            if (j(i12, bVar).f12004e > j10) {
                break;
            }
            i11 = i12;
        }
        k(i11, bVar, true);
        long jMin = j10 - bVar.f12004e;
        long j12 = bVar.f12003d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(C1774a.f(bVar.f12001b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int p(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == e(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == e(z10) ? g(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object q(int i10);

    public final d r(int i10, d dVar) {
        return s(i10, dVar, 0L);
    }

    public abstract d s(int i10, d dVar, long j10);

    public abstract int t();

    public final boolean u() {
        return t() == 0;
    }

    public final boolean v(int i10, b bVar, d dVar, int i11, boolean z10) {
        return h(i10, bVar, dVar, i11, z10) == -1;
    }

    public final Bundle w() {
        ArrayList arrayList = new ArrayList();
        int iT = t();
        d dVar = new d();
        for (int i10 = 0; i10 < iT; i10++) {
            arrayList.add(s(i10, dVar, 0L).i());
        }
        ArrayList arrayList2 = new ArrayList();
        int iM = m();
        b bVar = new b();
        for (int i11 = 0; i11 < iM; i11++) {
            arrayList2.add(k(i11, bVar, false).x());
        }
        int[] iArr = new int[iT];
        if (iT > 0) {
            iArr[0] = e(true);
        }
        for (int i12 = 1; i12 < iT; i12++) {
            iArr[i12] = i(iArr[i12 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        bundle.putBinder(f11992b, new BundleListRetriever(arrayList));
        bundle.putBinder(f11993c, new BundleListRetriever(arrayList2));
        bundle.putIntArray(f11994d, iArr);
        return bundle;
    }
}
