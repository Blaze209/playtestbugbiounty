package Q;

import androidx.camera.extensions.impl.ExtensionVersionImpl;
import p354x.C3236g0;

/* JADX INFO: compiled from: ExtensionVersion.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile c f7452a;

    /* JADX INFO: compiled from: ExtensionVersion.java */
    private static class a extends c {
        a() {
        }

        @Override // Q.c
        e c() {
            return null;
        }
    }

    /* JADX INFO: compiled from: ExtensionVersion.java */
    private static class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static ExtensionVersionImpl f7453c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f7454b;

        b() {
            if (f7453c == null) {
                f7453c = new ExtensionVersionImpl();
            }
            e eVarM = e.m(f7453c.checkApiVersion(Q.b.a().d()));
            if (eVarM != null && Q.b.a().b().j() == eVarM.j()) {
                this.f7454b = eVarM;
            }
            C3236g0.a("ExtenderVersion", "Selected vendor runtime: " + this.f7454b);
        }

        @Override // Q.c
        e c() {
            return this.f7454b;
        }
    }

    private static c a() {
        if (f7452a != null) {
            return f7452a;
        }
        synchronized (c.class) {
            if (f7452a == null) {
                try {
                    f7452a = new b();
                } catch (NoClassDefFoundError unused) {
                    C3236g0.a("ExtenderVersion", "No versioning extender found. Falling back to default.");
                    f7452a = new a();
                }
            }
        }
        return f7452a;
    }

    public static e b() {
        return a().c();
    }

    public static boolean d(e eVar) {
        return b().b(eVar.j(), eVar.k()) >= 0;
    }

    abstract e c();
}
