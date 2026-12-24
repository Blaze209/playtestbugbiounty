package W8;

import S8.n;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: ImmutableIntArray.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final e f10307w = new e(new int[0]);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int[] f10308q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final transient int f10309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f10310v;

    private e(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static e a(int[] iArr) {
        return iArr.length == 0 ? f10307w : new e(Arrays.copyOf(iArr, iArr.length));
    }

    public static e e() {
        return f10307w;
    }

    public int b(int i10) {
        n.h(i10, d());
        return this.f10308q[this.f10309u + i10];
    }

    public boolean c() {
        return this.f10310v == this.f10309u;
    }

    public int d() {
        return this.f10310v - this.f10309u;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (d() != eVar.d()) {
            return false;
        }
        for (int i10 = 0; i10 < d(); i10++) {
            if (b(i10) != eVar.b(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iH = 1;
        for (int i10 = this.f10309u; i10 < this.f10310v; i10++) {
            iH = (iH * 31) + f.h(this.f10308q[i10]);
        }
        return iH;
    }

    public String toString() {
        if (c()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(d() * 5);
        sb2.append('[');
        sb2.append(this.f10308q[this.f10309u]);
        int i10 = this.f10309u;
        while (true) {
            i10++;
            if (i10 >= this.f10310v) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f10308q[i10]);
        }
    }

    private e(int[] iArr, int i10, int i11) {
        this.f10308q = iArr;
        this.f10309u = i10;
        this.f10310v = i11;
    }
}
