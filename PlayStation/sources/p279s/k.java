package p279s;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45899a;

    /* JADX INFO: compiled from: OutputConfigurationCompat.java */
    interface a {
        Surface a();

        void b(long j10);

        void c(Surface surface);

        void d(long j10);

        String e();

        void f();

        void g(String str);

        void h(int i10);

        Object i();
    }

    public k(int i10, Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f45899a = new o(i10, surface);
        } else if (i11 >= 28) {
            this.f45899a = new n(i10, surface);
        } else {
            this.f45899a = new m(i10, surface);
        }
    }

    public static k j(Object obj) {
        a aVarL;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            aVarL = o.m((OutputConfiguration) obj);
        } else {
            aVarL = i10 >= 28 ? n.l((OutputConfiguration) obj) : m.k((OutputConfiguration) obj);
        }
        if (aVarL == null) {
            return null;
        }
        return new k(aVarL);
    }

    public void a(Surface surface) {
        this.f45899a.c(surface);
    }

    public void b() {
        this.f45899a.f();
    }

    public String c() {
        return this.f45899a.e();
    }

    public Surface d() {
        return this.f45899a.a();
    }

    public void e(long j10) {
        this.f45899a.d(j10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f45899a.equals(((k) obj).f45899a);
        }
        return false;
    }

    public void f(int i10) {
        this.f45899a.h(i10);
    }

    public void g(String str) {
        this.f45899a.g(str);
    }

    public void h(long j10) {
        this.f45899a.b(j10);
    }

    public int hashCode() {
        return this.f45899a.hashCode();
    }

    public Object i() {
        return this.f45899a.i();
    }

    private k(a aVar) {
        this.f45899a = aVar;
    }
}
