package p016ad;

import Ad.C0659f;
import Dd.e;
import Ec.a;
import Sc.m;
import Sc.p;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.jvm.internal.C2918b;
import kotlin.jvm.internal.l;
import p033bd.C1771f;
import p218nd.x;
import p277rc.C3175i;
import p323ud.b;
import p323ud.f;
import p323ud.h;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f13399a = new c();

    private c() {
    }

    private final C0659f a(Class<?> cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            b bVarE = C1771f.e(cls);
            b bVarM = Uc.c.f9571a.m(bVarE.a());
            if (bVarM != null) {
                bVarE = bVarM;
            }
            return new C0659f(bVarE, i10);
        }
        if (!l.c(cls, Void.TYPE)) {
            m mVarJ = e.e(cls.getName()).j();
            l.f(mVarJ, "getPrimitiveType(...)");
            return i10 > 0 ? new C0659f(b.f47541d.c(mVarJ.h()), i10 - 1) : new C0659f(b.f47541d.c(mVarJ.k()), i10);
        }
        b.a aVar = b.f47541d;
        p323ud.c cVarL = p.a.f8368f.l();
        l.f(cVarL, "toSafe(...)");
        return new C0659f(aVar.c(cVarL), i10);
    }

    private final void c(Class<?> cls, x.d dVar) throws InvocationTargetException {
        Iterator itA = C2918b.a(cls.getDeclaredConstructors());
        while (itA.hasNext()) {
            Constructor<?> constructor = (Constructor) itA.next();
            f fVar = h.f47570j;
            m mVar = m.f13413a;
            l.d(constructor);
            x.e eVarA = dVar.a(fVar, mVar.a(constructor));
            if (eVarA != null) {
                Iterator itA2 = C2918b.a(constructor.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    l.d(annotation);
                    f(eVarA, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                l.d(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length2 = parameterAnnotations.length;
                    for (int i10 = 0; i10 < length2; i10++) {
                        Iterator itA3 = C2918b.a(parameterAnnotations[i10]);
                        while (itA3.hasNext()) {
                            Annotation annotation2 = (Annotation) itA3.next();
                            Class<?> clsB = a.b(a.a(annotation2));
                            b bVarE = C1771f.e(clsB);
                            l.d(annotation2);
                            x.a aVarB = eVarA.b(i10 + length, bVarE, new b(annotation2));
                            if (aVarB != null) {
                                f13399a.h(aVarB, annotation2, clsB);
                            }
                        }
                    }
                }
                eVarA.a();
            }
        }
    }

    private final void d(Class<?> cls, x.d dVar) throws InvocationTargetException {
        Iterator itA = C2918b.a(cls.getDeclaredFields());
        while (itA.hasNext()) {
            Field field = (Field) itA.next();
            f fVarJ = f.j(field.getName());
            l.f(fVarJ, "identifier(...)");
            m mVar = m.f13413a;
            l.d(field);
            x.c cVarB = dVar.b(fVarJ, mVar.b(field), null);
            if (cVarB != null) {
                Iterator itA2 = C2918b.a(field.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    l.d(annotation);
                    f(cVarB, annotation);
                }
                cVarB.a();
            }
        }
    }

    private final void e(Class<?> cls, x.d dVar) throws InvocationTargetException {
        Iterator itA = C2918b.a(cls.getDeclaredMethods());
        while (itA.hasNext()) {
            Method method = (Method) itA.next();
            f fVarJ = f.j(method.getName());
            l.f(fVarJ, "identifier(...)");
            m mVar = m.f13413a;
            l.d(method);
            x.e eVarA = dVar.a(fVarJ, mVar.c(method));
            if (eVarA != null) {
                Iterator itA2 = C2918b.a(method.getDeclaredAnnotations());
                while (itA2.hasNext()) {
                    Annotation annotation = (Annotation) itA2.next();
                    l.d(annotation);
                    f(eVarA, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                l.f(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    Iterator itA3 = C2918b.a(annotationArr[i10]);
                    while (itA3.hasNext()) {
                        Annotation annotation2 = (Annotation) itA3.next();
                        Class<?> clsB = a.b(a.a(annotation2));
                        b bVarE = C1771f.e(clsB);
                        l.d(annotation2);
                        x.a aVarB = eVarA.b(i10, bVarE, new b(annotation2));
                        if (aVarB != null) {
                            f13399a.h(aVarB, annotation2, clsB);
                        }
                    }
                }
                eVarA.a();
            }
        }
    }

    private final void f(x.c cVar, Annotation annotation) throws InvocationTargetException {
        Class<?> clsB = a.b(a.a(annotation));
        x.a aVarC = cVar.c(C1771f.e(clsB), new b(annotation));
        if (aVarC != null) {
            f13399a.h(aVarC, annotation, clsB);
        }
    }

    private final void g(x.a aVar, f fVar, Object obj) throws InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (l.c(enclosingClass, Class.class)) {
            l.e(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.e(fVar, a((Class) obj));
            return;
        }
        if (i.f13406a.contains(enclosingClass)) {
            aVar.b(fVar, obj);
            return;
        }
        if (C1771f.l(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            l.d(enclosingClass);
            b bVarE = C1771f.e(enclosingClass);
            l.e(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            f fVarJ = f.j(((Enum) obj).name());
            l.f(fVarJ, "identifier(...)");
            aVar.d(fVar, bVarE, fVarJ);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            l.f(interfaces, "getInterfaces(...)");
            Class<?> cls = (Class) C3175i.d0(interfaces);
            l.d(cls);
            x.a aVarC = aVar.c(fVar, C1771f.e(cls));
            if (aVarC == null) {
                return;
            }
            l.e(obj, "null cannot be cast to non-null type kotlin.Annotation");
            h(aVarC, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        x.b bVarF = aVar.f(fVar);
        if (bVarF == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i10 = 0;
        if (componentType.isEnum()) {
            l.d(componentType);
            b bVarE2 = C1771f.e(componentType);
            l.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i10 < length) {
                Object obj2 = objArr[i10];
                l.e(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                f fVarJ2 = f.j(((Enum) obj2).name());
                l.f(fVarJ2, "identifier(...)");
                bVarF.b(bVarE2, fVarJ2);
                i10++;
            }
        } else if (l.c(componentType, Class.class)) {
            l.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i10 < length2) {
                Object obj3 = objArr2[i10];
                l.e(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                bVarF.c(a((Class) obj3));
                i10++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            l.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i10 < length3) {
                Object obj4 = objArr3[i10];
                l.d(componentType);
                x.a aVarD = bVarF.d(C1771f.e(componentType));
                if (aVarD != null) {
                    l.e(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    h(aVarD, (Annotation) obj4, componentType);
                }
                i10++;
            }
        } else {
            l.e(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i10 < length4) {
                bVarF.e(objArr4[i10]);
                i10++;
            }
        }
        bVarF.a();
    }

    private final void h(x.a aVar, Annotation annotation, Class<?> cls) throws InvocationTargetException {
        Iterator itA = C2918b.a(cls.getDeclaredMethods());
        while (itA.hasNext()) {
            Method method = (Method) itA.next();
            try {
                Object objInvoke = method.invoke(annotation, new Object[0]);
                l.d(objInvoke);
                f fVarJ = f.j(method.getName());
                l.f(fVarJ, "identifier(...)");
                g(aVar, fVarJ, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }

    public final void b(Class<?> klass, x.c visitor) {
        l.g(klass, "klass");
        l.g(visitor, "visitor");
        Iterator itA = C2918b.a(klass.getDeclaredAnnotations());
        while (itA.hasNext()) {
            Annotation annotation = (Annotation) itA.next();
            l.d(annotation);
            f(visitor, annotation);
        }
        visitor.a();
    }

    public final void i(Class<?> klass, x.d memberVisitor) {
        l.g(klass, "klass");
        l.g(memberVisitor, "memberVisitor");
        e(klass, memberVisitor);
        c(klass, memberVisitor);
        d(klass, memberVisitor);
    }
}
