package p081ed;

import Ud.a;
import kotlin.jvm.internal.l;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: JvmAbi.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f32122a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f32123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f32124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f32125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f32126e;

    static {
        c cVar = new c("kotlin.jvm.JvmField");
        f32123b = cVar;
        b.a aVar = b.f47541d;
        f32124c = aVar.c(cVar);
        f32125d = aVar.c(new c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f32126e = b.a.b(aVar, "kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }

    private H() {
    }

    public static final String b(String propertyName) {
        l.g(propertyName, "propertyName");
        if (f(propertyName)) {
            return propertyName;
        }
        return "get" + a.a(propertyName);
    }

    public static final boolean c(String name) {
        l.g(name, "name");
        return Zd.l.H(name, "get", false, 2, null) || Zd.l.H(name, "is", false, 2, null);
    }

    public static final boolean d(String name) {
        l.g(name, "name");
        return Zd.l.H(name, "set", false, 2, null);
    }

    public static final String e(String propertyName) {
        String strA;
        l.g(propertyName, "propertyName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set");
        if (f(propertyName)) {
            strA = propertyName.substring(2);
            l.f(strA, "substring(...)");
        } else {
            strA = a.a(propertyName);
        }
        sb2.append(strA);
        return sb2.toString();
    }

    public static final boolean f(String name) {
        l.g(name, "name");
        if (!Zd.l.H(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return l.h(97, cCharAt) > 0 || l.h(cCharAt, 122) > 0;
    }

    public final b a() {
        return f32126e;
    }
}
