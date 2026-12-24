package U;

import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: U.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Quality_ConstantQuality.java */
/* JADX INFO: loaded from: classes.dex */
final class C1114j extends C1129x.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f9242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f9243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<Size> f9244l;

    C1114j(int i10, String str, List<Size> list) {
        this.f9242j = i10;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f9243k = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.f9244l = list;
    }

    @Override // U.C1129x.b
    public String c() {
        return this.f9243k;
    }

    @Override // U.C1129x.b
    public List<Size> d() {
        return this.f9244l;
    }

    @Override // U.C1129x.b
    public int e() {
        return this.f9242j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1129x.b)) {
            return false;
        }
        C1129x.b bVar = (C1129x.b) obj;
        return this.f9242j == bVar.e() && this.f9243k.equals(bVar.c()) && this.f9244l.equals(bVar.d());
    }

    public int hashCode() {
        return ((((this.f9242j ^ 1000003) * 1000003) ^ this.f9243k.hashCode()) * 1000003) ^ this.f9244l.hashCode();
    }

    public String toString() {
        return "ConstantQuality{value=" + this.f9242j + ", name=" + this.f9243k + ", typicalSizes=" + this.f9244l + "}";
    }
}
