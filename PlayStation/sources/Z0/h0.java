package Z0;

import T8.AbstractC1093y;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p037c1.C1774a;
import p037c1.C1777d;

/* JADX INFO: compiled from: Tracks.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f12204b = new h0(AbstractC1093y.z());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12205c = p037c1.S.L0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1093y<a> f12206a;

    /* JADX INFO: compiled from: Tracks.java */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f12207f = p037c1.S.L0(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f12208g = p037c1.S.L0(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f12209h = p037c1.S.L0(3);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f12210i = p037c1.S.L0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f12212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f12213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f12214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f12215e;

        public a(a0 a0Var, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = a0Var.f12075a;
            this.f12211a = i10;
            boolean z11 = false;
            C1774a.a(i10 == iArr.length && i10 == zArr.length);
            this.f12212b = a0Var;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f12213c = z11;
            this.f12214d = (int[]) iArr.clone();
            this.f12215e = (boolean[]) zArr.clone();
        }

        public static a b(Bundle bundle) {
            a0 a0VarB = a0.b((Bundle) C1774a.f(bundle.getBundle(f12207f)));
            return new a(a0VarB, bundle.getBoolean(f12210i, false), (int[]) S8.h.a(bundle.getIntArray(f12208g), new int[a0VarB.f12075a]), (boolean[]) S8.h.a(bundle.getBooleanArray(f12209h), new boolean[a0VarB.f12075a]));
        }

        public a a(String str) {
            return new a(this.f12212b.a(str), this.f12213c, this.f12214d, this.f12215e);
        }

        public a0 c() {
            return this.f12212b;
        }

        public C1276u d(int i10) {
            return this.f12212b.c(i10);
        }

        public int e(int i10) {
            return this.f12214d[i10];
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f12213c == aVar.f12213c && this.f12212b.equals(aVar.f12212b) && Arrays.equals(this.f12214d, aVar.f12214d) && Arrays.equals(this.f12215e, aVar.f12215e);
        }

        public int f() {
            return this.f12212b.f12077c;
        }

        public boolean g() {
            return this.f12213c;
        }

        public boolean h() {
            return W8.a.a(this.f12215e, true);
        }

        public int hashCode() {
            return (((((this.f12212b.hashCode() * 31) + (this.f12213c ? 1 : 0)) * 31) + Arrays.hashCode(this.f12214d)) * 31) + Arrays.hashCode(this.f12215e);
        }

        public boolean i(int i10) {
            return this.f12215e[i10];
        }

        public boolean j(int i10) {
            return k(i10, false);
        }

        public boolean k(int i10, boolean z10) {
            int i11 = this.f12214d[i10];
            return i11 == 4 || (z10 && i11 == 3);
        }

        public Bundle l() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f12207f, this.f12212b.h());
            bundle.putIntArray(f12208g, this.f12214d);
            bundle.putBooleanArray(f12209h, this.f12215e);
            bundle.putBoolean(f12210i, this.f12213c);
            return bundle;
        }
    }

    public h0(List<a> list) {
        this.f12206a = AbstractC1093y.v(list);
    }

    public static h0 a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f12205c);
        return new h0(parcelableArrayList == null ? AbstractC1093y.z() : C1777d.d(new S8.f() { // from class: Z0.f0
            @Override // S8.f
            public final Object apply(Object obj) {
                return h0.a.b((Bundle) obj);
            }
        }, parcelableArrayList));
    }

    public AbstractC1093y<a> b() {
        return this.f12206a;
    }

    public boolean c(int i10) {
        for (int i11 = 0; i11 < this.f12206a.size(); i11++) {
            a aVar = this.f12206a.get(i11);
            if (aVar.h() && aVar.f() == i10) {
                return true;
            }
        }
        return false;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f12205c, C1777d.h(this.f12206a, new S8.f() { // from class: Z0.g0
            @Override // S8.f
            public final Object apply(Object obj) {
                return ((h0.a) obj).l();
            }
        }));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        return this.f12206a.equals(((h0) obj).f12206a);
    }

    public int hashCode() {
        return this.f12206a.hashCode();
    }
}
