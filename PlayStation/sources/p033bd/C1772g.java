package p033bd;

import Ec.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.InterfaceC2970b;
import p323ud.b;
import p323ud.f;

/* JADX INFO: renamed from: bd.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaAnnotation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1772g extends u implements InterfaceC2969a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Annotation f22340a;

    public C1772g(Annotation annotation) {
        l.g(annotation, "annotation");
        this.f22340a = annotation;
    }

    public final Annotation R() {
        return this.f22340a;
    }

    @Override // p188ld.InterfaceC2969a
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public q z() {
        return new q(a.b(a.a(this.f22340a)));
    }

    @Override // p188ld.InterfaceC2969a
    public Collection<InterfaceC2970b> b() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = a.b(a.a(this.f22340a)).getDeclaredMethods();
        l.f(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            AbstractC1773h.a aVar = AbstractC1773h.f22341b;
            Object objInvoke = method.invoke(this.f22340a, new Object[0]);
            l.f(objInvoke, "invoke(...)");
            arrayList.add(aVar.a(objInvoke, f.j(method.getName())));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1772g) && this.f22340a == ((C1772g) obj).f22340a;
    }

    @Override // p188ld.InterfaceC2969a
    public b f() {
        return C1771f.e(a.b(a.a(this.f22340a)));
    }

    @Override // p188ld.InterfaceC2969a
    public boolean g() {
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.f22340a);
    }

    public String toString() {
        return C1772g.class.getName() + ": " + this.f22340a;
    }

    @Override // p188ld.InterfaceC2969a
    public boolean v() {
        return false;
    }
}
