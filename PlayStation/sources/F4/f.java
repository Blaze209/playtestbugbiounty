package F4;

import L4.k;
import android.net.Uri;
import java.util.List;

/* JADX INFO: compiled from: MultiCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<d> f2514a;

    public f(List<d> list) {
        this.f2514a = (List) k.g(list);
    }

    @Override // F4.d
    public boolean a(Uri uri) {
        for (int i10 = 0; i10 < this.f2514a.size(); i10++) {
            if (this.f2514a.get(i10).a(uri)) {
                return true;
            }
        }
        return false;
    }

    @Override // F4.d
    public boolean b() {
        return false;
    }

    @Override // F4.d
    public String c() {
        return this.f2514a.get(0).c();
    }

    public List<d> d() {
        return this.f2514a;
    }

    @Override // F4.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f2514a.equals(((f) obj).f2514a);
        }
        return false;
    }

    @Override // F4.d
    public int hashCode() {
        return this.f2514a.hashCode();
    }

    public String toString() {
        return "MultiCacheKey:" + this.f2514a.toString();
    }
}
