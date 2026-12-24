package C1;

import T8.C1094z;
import Z0.A;
import p037c1.C1774a;

/* JADX INFO: compiled from: CmcdConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f1115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1116d;

    /* JADX INFO: compiled from: CmcdConfiguration.java */
    public interface a {
        e a(A a10);
    }

    /* JADX INFO: compiled from: CmcdConfiguration.java */
    public interface b {
        default boolean a(String str) {
            return true;
        }

        default int b(int i10) {
            return -2147483647;
        }

        default C1094z<String, String> c() {
            return C1094z.x();
        }
    }

    public e(String str, String str2, b bVar, int i10) {
        boolean z10 = true;
        C1774a.a(str == null || str.length() <= 64);
        if (str2 != null && str2.length() > 64) {
            z10 = false;
        }
        C1774a.a(z10);
        C1774a.f(bVar);
        this.f1113a = str;
        this.f1114b = str2;
        this.f1115c = bVar;
        this.f1116d = i10;
    }

    public boolean a() {
        return this.f1115c.a("br");
    }

    public boolean b() {
        return this.f1115c.a("bl");
    }

    public boolean c() {
        return this.f1115c.a("bs");
    }

    public boolean d() {
        return this.f1115c.a("cid");
    }

    public boolean e() {
        return this.f1115c.a("dl");
    }

    public boolean f() {
        return this.f1115c.a("rtp");
    }

    public boolean g() {
        return this.f1115c.a("mtp");
    }

    public boolean h() {
        return this.f1115c.a("nor");
    }

    public boolean i() {
        return this.f1115c.a("nrr");
    }

    public boolean j() {
        return this.f1115c.a("d");
    }

    public boolean k() {
        return this.f1115c.a("ot");
    }

    public boolean l() {
        return this.f1115c.a("pr");
    }

    public boolean m() {
        return this.f1115c.a("sid");
    }

    public boolean n() {
        return this.f1115c.a("su");
    }

    public boolean o() {
        return this.f1115c.a("st");
    }

    public boolean p() {
        return this.f1115c.a("sf");
    }

    public boolean q() {
        return this.f1115c.a("tb");
    }
}
