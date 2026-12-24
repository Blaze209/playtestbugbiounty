package p016ad;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.jvm.internal.C2918b;
import kotlin.jvm.internal.l;
import p033bd.C1771f;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f13413a = new m();

    private m() {
    }

    public final String a(Constructor<?> constructor) {
        l.g(constructor, "constructor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Iterator itA = C2918b.a(constructor.getParameterTypes());
        while (itA.hasNext()) {
            Class cls = (Class) itA.next();
            l.d(cls);
            sb2.append(C1771f.f(cls));
        }
        sb2.append(")V");
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    public final String b(Field field) {
        l.g(field, "field");
        Class<?> type = field.getType();
        l.f(type, "getType(...)");
        return C1771f.f(type);
    }

    public final String c(Method method) {
        l.g(method, "method");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Iterator itA = C2918b.a(method.getParameterTypes());
        while (itA.hasNext()) {
            Class cls = (Class) itA.next();
            l.d(cls);
            sb2.append(C1771f.f(cls));
        }
        sb2.append(")");
        Class<?> returnType = method.getReturnType();
        l.f(returnType, "getReturnType(...)");
        sb2.append(C1771f.f(returnType));
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }
}
