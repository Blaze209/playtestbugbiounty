package Wd;

/* JADX INFO: compiled from: exceptionUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final boolean a(Throwable th) {
        kotlin.jvm.internal.l.g(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!kotlin.jvm.internal.l.c(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final RuntimeException b(Throwable e10) throws Throwable {
        kotlin.jvm.internal.l.g(e10, "e");
        throw e10;
    }
}
