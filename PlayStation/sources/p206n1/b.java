package p206n1;

import S8.j;

/* JADX INFO: compiled from: BaseUrl.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40513d;

    public b(String str, String str2, int i10, int i11) {
        this.f40510a = str;
        this.f40511b = str2;
        this.f40512c = i10;
        this.f40513d = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f40512c == bVar.f40512c && this.f40513d == bVar.f40513d && j.a(this.f40510a, bVar.f40510a) && j.a(this.f40511b, bVar.f40511b);
    }

    public int hashCode() {
        return j.b(this.f40510a, this.f40511b, Integer.valueOf(this.f40512c), Integer.valueOf(this.f40513d));
    }
}
