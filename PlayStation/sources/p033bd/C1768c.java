package p033bd;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: bd.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes3.dex */
final class C1768c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1768c f22330a = new C1768c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f22331b;

    /* JADX INFO: renamed from: bd.c$a */
    /* JADX INFO: compiled from: ReflectJavaMember.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f22332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f22333b;

        public a(Method method, Method method2) {
            this.f22332a = method;
            this.f22333b = method2;
        }

        public final Method a() {
            return this.f22333b;
        }

        public final Method b() {
            return this.f22332a;
        }
    }

    private C1768c() {
    }

    public final a a(Member member) {
        l.g(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", new Class[0]), C1771f.j(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    public final List<String> b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodA;
        l.g(member, "member");
        a aVarA = f22331b;
        if (aVarA == null) {
            synchronized (this) {
                aVarA = f22331b;
                if (aVarA == null) {
                    aVarA = f22330a.a(member);
                    f22331b = aVarA;
                }
            }
        }
        Method methodB = aVarA.b();
        if (methodB == null || (methodA = aVarA.a()) == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(member, new Object[0]);
        l.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodA.invoke(obj, new Object[0]);
            l.e(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
