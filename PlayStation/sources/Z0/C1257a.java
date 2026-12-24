package Z0;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import p037c1.C1774a;

/* JADX INFO: renamed from: Z0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdPlaybackState.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1257a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1257a f12043g = new C1257a(null, new C0168a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C0168a f12044h = new C0168a(0).m(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12045i = p037c1.S.L0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f12046j = p037c1.S.L0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f12047k = p037c1.S.L0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f12048l = p037c1.S.L0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0168a[] f12054f;

    /* JADX INFO: renamed from: Z0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdPlaybackState.java */
    public static final class C0168a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f12055j = p037c1.S.L0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f12056k = p037c1.S.L0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f12057l = p037c1.S.L0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f12058m = p037c1.S.L0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f12059n = p037c1.S.L0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f12060o = p037c1.S.L0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f12061p = p037c1.S.L0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f12062q = p037c1.S.L0(7);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final String f12063r = p037c1.S.L0(8);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f12064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final Uri[] f12067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final A[] f12068e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f12069f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f12070g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f12071h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f12072i;

        public C0168a(long j10) {
            this(j10, -1, -1, new int[0], new A[0], new long[0], 0L, false);
        }

        private static long[] b(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static int[] c(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        public static C0168a d(Bundle bundle) {
            long j10 = bundle.getLong(f12055j);
            int i10 = bundle.getInt(f12056k);
            int i11 = bundle.getInt(f12062q);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f12057l);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f12063r);
            int[] intArray = bundle.getIntArray(f12058m);
            long[] longArray = bundle.getLongArray(f12059n);
            long j11 = bundle.getLong(f12060o);
            boolean z10 = bundle.getBoolean(f12061p);
            if (intArray == null) {
                intArray = new int[0];
            }
            return new C0168a(j10, i10, i11, intArray, g(parcelableArrayList2, parcelableArrayList), longArray == null ? new long[0] : longArray, j11, z10);
        }

        private ArrayList<Bundle> f() {
            ArrayList<Bundle> arrayList = new ArrayList<>();
            A[] aArr = this.f12068e;
            int length = aArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                A a10 = aArr[i10];
                arrayList.add(a10 == null ? null : a10.g());
            }
            return arrayList;
        }

        private static A[] g(ArrayList<Bundle> arrayList, ArrayList<Uri> arrayList2) {
            int i10 = 0;
            if (arrayList != null) {
                A[] aArr = new A[arrayList.size()];
                while (i10 < arrayList.size()) {
                    Bundle bundle = arrayList.get(i10);
                    aArr[i10] = bundle == null ? null : A.b(bundle);
                    i10++;
                }
                return aArr;
            }
            if (arrayList2 == null) {
                return new A[0];
            }
            A[] aArr2 = new A[arrayList2.size()];
            while (i10 < arrayList2.size()) {
                Uri uri = arrayList2.get(i10);
                aArr2[i10] = uri == null ? null : A.c(uri);
                i10++;
            }
            return aArr2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean j() {
            return this.f12072i && this.f12064a == Long.MIN_VALUE && this.f12065b == -1;
        }

        public int e() {
            return h(-1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0168a.class != obj.getClass()) {
                return false;
            }
            C0168a c0168a = (C0168a) obj;
            return this.f12064a == c0168a.f12064a && this.f12065b == c0168a.f12065b && this.f12066c == c0168a.f12066c && Arrays.equals(this.f12068e, c0168a.f12068e) && Arrays.equals(this.f12069f, c0168a.f12069f) && Arrays.equals(this.f12070g, c0168a.f12070g) && this.f12071h == c0168a.f12071h && this.f12072i == c0168a.f12072i;
        }

        public int h(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f12069f;
                if (i12 >= iArr.length || this.f12072i || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public int hashCode() {
            int i10 = ((this.f12065b * 31) + this.f12066c) * 31;
            long j10 = this.f12064a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f12068e)) * 31) + Arrays.hashCode(this.f12069f)) * 31) + Arrays.hashCode(this.f12070g)) * 31;
            long j11 = this.f12071h;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f12072i ? 1 : 0);
        }

        public boolean i() {
            if (this.f12065b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f12065b; i10++) {
                int i11 = this.f12069f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean k() {
            return this.f12065b == -1 || e() < this.f12065b;
        }

        public Bundle l() {
            Bundle bundle = new Bundle();
            bundle.putLong(f12055j, this.f12064a);
            bundle.putInt(f12056k, this.f12065b);
            bundle.putInt(f12062q, this.f12066c);
            bundle.putParcelableArrayList(f12057l, new ArrayList<>(Arrays.asList(this.f12067d)));
            bundle.putParcelableArrayList(f12063r, f());
            bundle.putIntArray(f12058m, this.f12069f);
            bundle.putLongArray(f12059n, this.f12070g);
            bundle.putLong(f12060o, this.f12071h);
            bundle.putBoolean(f12061p, this.f12072i);
            return bundle;
        }

        public C0168a m(int i10) {
            int[] iArrC = c(this.f12069f, i10);
            long[] jArrB = b(this.f12070g, i10);
            return new C0168a(this.f12064a, i10, this.f12066c, iArrC, (A[]) Arrays.copyOf(this.f12068e, i10), jArrB, this.f12071h, this.f12072i);
        }

        private C0168a(long j10, int i10, int i11, int[] iArr, A[] aArr, long[] jArr, long j11, boolean z10) {
            int i12 = 0;
            C1774a.a(iArr.length == aArr.length);
            this.f12064a = j10;
            this.f12065b = i10;
            this.f12066c = i11;
            this.f12069f = iArr;
            this.f12068e = aArr;
            this.f12070g = jArr;
            this.f12071h = j11;
            this.f12072i = z10;
            this.f12067d = new Uri[aArr.length];
            while (true) {
                Uri[] uriArr = this.f12067d;
                if (i12 >= uriArr.length) {
                    return;
                }
                A a10 = aArr[i12];
                uriArr[i12] = a10 == null ? null : ((A.h) C1774a.f(a10.f11673b)).f11771a;
                i12++;
            }
        }
    }

    private C1257a(Object obj, C0168a[] c0168aArr, long j10, long j11, int i10) {
        this.f12049a = obj;
        this.f12051c = j10;
        this.f12052d = j11;
        this.f12050b = c0168aArr.length + i10;
        this.f12054f = c0168aArr;
        this.f12053e = i10;
    }

    public static C1257a a(Bundle bundle) {
        C0168a[] c0168aArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f12045i);
        if (parcelableArrayList == null) {
            c0168aArr = new C0168a[0];
        } else {
            C0168a[] c0168aArr2 = new C0168a[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                c0168aArr2[i10] = C0168a.d((Bundle) parcelableArrayList.get(i10));
            }
            c0168aArr = c0168aArr2;
        }
        String str = f12046j;
        C1257a c1257a = f12043g;
        return new C1257a(null, c0168aArr, bundle.getLong(str, c1257a.f12051c), bundle.getLong(f12047k, c1257a.f12052d), bundle.getInt(f12048l, c1257a.f12053e));
    }

    private boolean f(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        C0168a c0168aB = b(i10);
        long j12 = c0168aB.f12064a;
        if (j12 == Long.MIN_VALUE) {
            return j11 == -9223372036854775807L || (c0168aB.f12072i && c0168aB.f12065b == -1) || j10 < j11;
        }
        return j10 < j12;
    }

    public C0168a b(int i10) {
        int i11 = this.f12053e;
        return i10 < i11 ? f12044h : this.f12054f[i10 - i11];
    }

    public int c(long j10, long j11) {
        if (j10 == Long.MIN_VALUE) {
            return -1;
        }
        if (j11 != -9223372036854775807L && j10 >= j11) {
            return -1;
        }
        int i10 = this.f12053e;
        while (i10 < this.f12050b && ((b(i10).f12064a != Long.MIN_VALUE && b(i10).f12064a <= j10) || !b(i10).k())) {
            i10++;
        }
        if (i10 < this.f12050b) {
            return i10;
        }
        return -1;
    }

    public int d(long j10, long j11) {
        int i10 = this.f12050b - 1;
        int i11 = i10 - (e(i10) ? 1 : 0);
        while (i11 >= 0 && f(j10, j11, i11)) {
            i11--;
        }
        if (i11 < 0 || !b(i11).i()) {
            return -1;
        }
        return i11;
    }

    public boolean e(int i10) {
        return i10 == this.f12050b - 1 && b(i10).j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1257a.class != obj.getClass()) {
            return false;
        }
        C1257a c1257a = (C1257a) obj;
        return p037c1.S.f(this.f12049a, c1257a.f12049a) && this.f12050b == c1257a.f12050b && this.f12051c == c1257a.f12051c && this.f12052d == c1257a.f12052d && this.f12053e == c1257a.f12053e && Arrays.equals(this.f12054f, c1257a.f12054f);
    }

    public Bundle g() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (C0168a c0168a : this.f12054f) {
            arrayList.add(c0168a.l());
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(f12045i, arrayList);
        }
        long j10 = this.f12051c;
        C1257a c1257a = f12043g;
        if (j10 != c1257a.f12051c) {
            bundle.putLong(f12046j, j10);
        }
        long j11 = this.f12052d;
        if (j11 != c1257a.f12052d) {
            bundle.putLong(f12047k, j11);
        }
        int i10 = this.f12053e;
        if (i10 != c1257a.f12053e) {
            bundle.putInt(f12048l, i10);
        }
        return bundle;
    }

    public int hashCode() {
        int i10 = this.f12050b * 31;
        Object obj = this.f12049a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f12051c)) * 31) + ((int) this.f12052d)) * 31) + this.f12053e) * 31) + Arrays.hashCode(this.f12054f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f12049a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f12051c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f12054f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f12054f[i10].f12064a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f12054f[i10].f12069f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f12054f[i10].f12069f[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f12054f[i10].f12070g[i11]);
                sb2.append(')');
                if (i11 < this.f12054f[i10].f12069f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f12054f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }
}
