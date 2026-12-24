package p058d6;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ClassFinder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ld6/a;", "", "<init>", "()V", "", "a", "()Z", "", "className", "Ljava/lang/Class;", "b", "(Ljava/lang/String;)Ljava/lang/Class;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f31007a = new a();

    private a() {
    }

    public static final boolean a() {
        return false;
    }

    public static final Class<?> b(String className) {
        l.g(className, "className");
        if (a()) {
            return Class.forName(className);
        }
        return null;
    }
}
