package p016ad;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final Class<?> a(ClassLoader classLoader, String fqName) {
        l.g(classLoader, "<this>");
        l.g(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
