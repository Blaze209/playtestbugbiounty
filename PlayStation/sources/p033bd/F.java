package p033bd;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.y;
import p277rc.C3181o;
import p323ud.c;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaTypeParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends u implements j, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeVariable<?> f22312a;

    public F(TypeVariable<?> typeVariable) {
        l.g(typeVariable, "typeVariable");
        this.f22312a = typeVariable;
    }

    @Override // p188ld.y
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public List<s> getUpperBounds() {
        Type[] bounds = this.f22312a.getBounds();
        l.f(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new s(type));
        }
        s sVar = (s) C3181o.F0(arrayList);
        return l.c(sVar != null ? sVar.R() : null, Object.class) ? C3181o.l() : arrayList;
    }

    @Override // p188ld.InterfaceC2972d
    public /* bridge */ /* synthetic */ InterfaceC2969a e(c cVar) {
        return e(cVar);
    }

    public boolean equals(Object obj) {
        return (obj instanceof F) && l.c(this.f22312a, ((F) obj).f22312a);
    }

    @Override // p188ld.InterfaceC2972d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p188ld.t
    public f getName() {
        f fVarJ = f.j(this.f22312a.getName());
        l.f(fVarJ, "identifier(...)");
        return fVarJ;
    }

    public int hashCode() {
        return this.f22312a.hashCode();
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return false;
    }

    public String toString() {
        return F.class.getName() + ": " + this.f22312a;
    }

    @Override // p033bd.j
    public AnnotatedElement w() {
        TypeVariable<?> typeVariable = this.f22312a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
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
