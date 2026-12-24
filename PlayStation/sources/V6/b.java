package V6;

import W6.h;
import com.facebook.soloader.E;
import com.facebook.soloader.x;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObserverHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReference<a[]> f9822a = new AtomicReference<>();

    public static void a(Throwable th) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.l(th);
            }
        }
    }

    public static void b() {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.e();
            }
        }
    }

    public static void c(Throwable th, boolean z10) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.g(th, z10);
            }
        }
    }

    public static void d(String str, int i10) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.k(str, i10);
            }
        }
    }

    public static void e(Throwable th, boolean z10) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.j(th, z10);
            }
        }
    }

    public static void f(String str, String str2, int i10) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.b(str, str2, i10);
            }
        }
    }

    public static void g(Throwable th) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.c(th);
            }
        }
    }

    public static void h(h hVar) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.f(hVar);
            }
        }
    }

    public static void i(Throwable th) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.a(th);
            }
        }
    }

    public static void j(x xVar, String str, int i10) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.h(xVar, str, i10);
            }
        }
    }

    public static void k(Throwable th) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.d(th);
            }
        }
    }

    public static void l(E e10) {
        a[] aVarArr = f9822a.get();
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.i(e10);
            }
        }
    }
}
