package p146j1;

import Z0.C1276u;
import p037c1.C1774a;

/* JADX INFO: compiled from: DecoderReuseEvaluation.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1276u f37490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1276u f37491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37493e;

    public c(String str, C1276u c1276u, C1276u c1276u2, int i10, int i11) {
        C1774a.a(i10 == 0 || i11 == 0);
        this.f37489a = C1774a.d(str);
        this.f37490b = (C1276u) C1774a.f(c1276u);
        this.f37491c = (C1276u) C1774a.f(c1276u2);
        this.f37492d = i10;
        this.f37493e = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f37492d == cVar.f37492d && this.f37493e == cVar.f37493e && this.f37489a.equals(cVar.f37489a) && this.f37490b.equals(cVar.f37490b) && this.f37491c.equals(cVar.f37491c);
    }

    public int hashCode() {
        return ((((((((527 + this.f37492d) * 31) + this.f37493e) * 31) + this.f37489a.hashCode()) * 31) + this.f37490b.hashCode()) * 31) + this.f37491c.hashCode();
    }
}
