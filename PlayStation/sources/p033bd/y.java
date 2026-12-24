package p033bd;

import Vc.x0;
import Vc.y0;
import Zc.a;
import Zc.b;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p188ld.B;
import p188ld.InterfaceC2969a;
import p188ld.q;
import p277rc.C3175i;
import p277rc.C3181o;
import p323ud.c;
import p323ud.f;
import p323ud.h;

/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y extends u implements j, A, q {
    @Override // p033bd.A
    public int E() {
        return S().getModifiers();
    }

    @Override // p188ld.q
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public q Q() {
        Class<?> declaringClass = S().getDeclaringClass();
        l.f(declaringClass, "getDeclaringClass(...)");
        return new q(declaringClass);
    }

    public abstract Member S();

    protected final List<B> T(Type[] parameterTypes, Annotation[][] parameterAnnotations, boolean z10) throws IllegalAccessException, InvocationTargetException {
        String str;
        l.g(parameterTypes, "parameterTypes");
        l.g(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        List<String> listB = C1768c.f22330a.b(S());
        int size = listB != null ? listB.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        int i10 = 0;
        while (i10 < length) {
            E eA = E.f22311a.a(parameterTypes[i10]);
            if (listB != null) {
                str = (String) C3181o.j0(listB, i10 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + eA + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new G(eA, parameterAnnotations[i10], str, z10 && i10 == C3175i.I(parameterTypes)));
            i10++;
        }
        return arrayList;
    }

    @Override // p188ld.InterfaceC2972d
    public /* bridge */ /* synthetic */ InterfaceC2969a e(c cVar) {
        return e(cVar);
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && l.c(S(), ((y) obj).S());
    }

    @Override // p188ld.InterfaceC2972d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p188ld.t
    public f getName() {
        f fVarJ;
        String name = S().getName();
        return (name == null || (fVarJ = f.j(name)) == null) ? h.f47562b : fVarJ;
    }

    @Override // p188ld.s
    public y0 getVisibility() {
        int iE = E();
        if (Modifier.isPublic(iE)) {
            return x0.h.f10161c;
        }
        if (Modifier.isPrivate(iE)) {
            return x0.e.f10158c;
        }
        if (Modifier.isProtected(iE)) {
            return Modifier.isStatic(iE) ? Zc.c.f12813c : b.f12812c;
        }
        return a.f12811c;
    }

    public int hashCode() {
        return S().hashCode();
    }

    @Override // p188ld.s
    public boolean i() {
        return Modifier.isStatic(E());
    }

    @Override // p188ld.s
    public boolean isAbstract() {
        return Modifier.isAbstract(E());
    }

    @Override // p188ld.s
    public boolean isFinal() {
        return Modifier.isFinal(E());
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return false;
    }

    public String toString() {
        return getClass().getName() + ": " + S();
    }

    @Override // p033bd.j
    public AnnotatedElement w() {
        Member memberS = S();
        l.e(memberS, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberS;
    }

    @Override // p033bd.j, p188ld.InterfaceC2972d
    public C1772g e(c fqName) {
        Annotation[] declaredAnnotations;
        l.g(fqName, "fqName");
        AnnotatedElement annotatedElementW = w();
        if (annotatedElementW == null || (declaredAnnotations = annotatedElementW.getDeclaredAnnotations()) == null) {
            return null;
        }
        return k.a(declaredAnnotations, fqName);
    }

    @Override // p033bd.j, p188ld.InterfaceC2972d
    public List<C1772g> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<C1772g> listB;
        AnnotatedElement annotatedElementW = w();
        return (annotatedElementW == null || (declaredAnnotations = annotatedElementW.getDeclaredAnnotations()) == null || (listB = k.b(declaredAnnotations)) == null) ? C3181o.l() : listB;
    }
}
