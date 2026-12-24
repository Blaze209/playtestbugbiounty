package F4;

import L4.k;
import android.net.Uri;

/* JADX INFO: compiled from: SimpleCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f2518b;

    public i(String str) {
        this(str, false);
    }

    @Override // F4.d
    public boolean a(Uri uri) {
        return this.f2517a.contains(uri.toString());
    }

    @Override // F4.d
    public boolean b() {
        return this.f2518b;
    }

    @Override // F4.d
    public String c() {
        return this.f2517a;
    }

    @Override // F4.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f2517a.equals(((i) obj).f2517a);
        }
        return false;
    }

    @Override // F4.d
    public int hashCode() {
        return this.f2517a.hashCode();
    }

    public String toString() {
        return this.f2517a;
    }

    public i(String str, boolean z10) {
        this.f2517a = (String) k.g(str);
        this.f2518b = z10;
    }
}
