package p206n1;

import p037c1.S;

/* JADX INFO: compiled from: Descriptor.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40543c;

    public e(String str, String str2, String str3) {
        this.f40541a = str;
        this.f40542b = str2;
        this.f40543c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return S.f(this.f40541a, eVar.f40541a) && S.f(this.f40542b, eVar.f40542b) && S.f(this.f40543c, eVar.f40543c);
    }

    public int hashCode() {
        int iHashCode = this.f40541a.hashCode() * 31;
        String str = this.f40542b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f40543c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
