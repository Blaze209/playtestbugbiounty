package androidx.media3.session;

import android.content.ComponentName;
import android.os.Bundle;

/* JADX INFO: compiled from: SessionToken.java */
/* JADX INFO: loaded from: classes.dex */
public final class b7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f19093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19094c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19095a;

    /* JADX INFO: compiled from: SessionToken.java */
    interface a {
        int a();

        ComponentName b();

        Object c();

        String d();

        boolean e();

        int f();

        Bundle g();

        Bundle getExtras();

        int getType();

        String i();
    }

    static {
        Z0.F.a("media3.session");
        f19093b = p037c1.S.L0(0);
        f19094c = p037c1.S.L0(1);
    }

    b7(int i10, int i11, int i12, int i13, String str, IMediaSession iMediaSession, Bundle bundle) {
        this.f19095a = new c7(i10, i11, i12, i13, str, iMediaSession, bundle);
    }

    Object a() {
        return this.f19095a.c();
    }

    ComponentName b() {
        return this.f19095a.b();
    }

    public Bundle c() {
        return this.f19095a.getExtras();
    }

    public int d() {
        return this.f19095a.f();
    }

    public String e() {
        return this.f19095a.i();
    }

    public boolean equals(Object obj) {
        if (obj instanceof b7) {
            return this.f19095a.equals(((b7) obj).f19095a);
        }
        return false;
    }

    public String f() {
        return this.f19095a.d();
    }

    public int g() {
        return this.f19095a.getType();
    }

    public int h() {
        return this.f19095a.a();
    }

    public int hashCode() {
        return this.f19095a.hashCode();
    }

    boolean i() {
        return this.f19095a.e();
    }

    public Bundle j() {
        Bundle bundle = new Bundle();
        if (this.f19095a instanceof c7) {
            bundle.putInt(f19093b, 0);
        } else {
            bundle.putInt(f19093b, 1);
        }
        bundle.putBundle(f19094c, this.f19095a.g());
        return bundle;
    }

    public String toString() {
        return this.f19095a.toString();
    }
}
