package Z0;

import T8.AbstractC1093y;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import p037c1.C1774a;
import p037c1.C1777d;

/* JADX INFO: compiled from: TrackGroup.java */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12073f = p037c1.S.L0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f12074g = p037c1.S.L0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1276u[] f12078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12079e;

    public a0(C1276u... c1276uArr) {
        this("", c1276uArr);
    }

    public static a0 b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f12073f);
        return new a0(bundle.getString(f12074g, ""), (C1276u[]) (parcelableArrayList == null ? AbstractC1093y.z() : C1777d.d(new S8.f() { // from class: Z0.Z
            @Override // S8.f
            public final Object apply(Object obj) {
                return C1276u.d((Bundle) obj);
            }
        }, parcelableArrayList)).toArray(new C1276u[0]));
    }

    private static void e(String str, String str2, String str3, int i10) {
        p037c1.r.e("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }

    private static String f(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int g(int i10) {
        return i10 | 16384;
    }

    private void i() {
        String strF = f(this.f12078d[0].f12327d);
        int iG = g(this.f12078d[0].f12329f);
        int i10 = 1;
        while (true) {
            C1276u[] c1276uArr = this.f12078d;
            if (i10 >= c1276uArr.length) {
                return;
            }
            if (!strF.equals(f(c1276uArr[i10].f12327d))) {
                C1276u[] c1276uArr2 = this.f12078d;
                e("languages", c1276uArr2[0].f12327d, c1276uArr2[i10].f12327d, i10);
                return;
            } else {
                if (iG != g(this.f12078d[i10].f12329f)) {
                    e("role flags", Integer.toBinaryString(this.f12078d[0].f12329f), Integer.toBinaryString(this.f12078d[i10].f12329f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public a0 a(String str) {
        return new a0(str, this.f12078d);
    }

    public C1276u c(int i10) {
        return this.f12078d[i10];
    }

    public int d(C1276u c1276u) {
        int i10 = 0;
        while (true) {
            C1276u[] c1276uArr = this.f12078d;
            if (i10 >= c1276uArr.length) {
                return -1;
            }
            if (c1276u == c1276uArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f12076b.equals(a0Var.f12076b) && Arrays.equals(this.f12078d, a0Var.f12078d);
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f12078d.length);
        for (C1276u c1276u : this.f12078d) {
            arrayList.add(c1276u.j(true));
        }
        bundle.putParcelableArrayList(f12073f, arrayList);
        bundle.putString(f12074g, this.f12076b);
        return bundle;
    }

    public int hashCode() {
        if (this.f12079e == 0) {
            this.f12079e = ((527 + this.f12076b.hashCode()) * 31) + Arrays.hashCode(this.f12078d);
        }
        return this.f12079e;
    }

    public a0(String str, C1276u... c1276uArr) {
        C1774a.a(c1276uArr.length > 0);
        this.f12076b = str;
        this.f12078d = c1276uArr;
        this.f12075a = c1276uArr.length;
        int iK = I.k(c1276uArr[0].f12337n);
        this.f12077c = iK == -1 ? I.k(c1276uArr[0].f12336m) : iK;
        i();
    }
}
