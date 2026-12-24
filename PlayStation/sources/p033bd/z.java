package p033bd;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p188ld.B;
import p188ld.InterfaceC2970b;
import p188ld.r;

/* JADX INFO: compiled from: ReflectJavaMethod.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends y implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f22365a;

    public z(Method member) {
        l.g(member, "member");
        this.f22365a = member;
    }

    @Override // p188ld.r
    public boolean M() {
        return s() != null;
    }

    @Override // p033bd.y
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public Method S() {
        return this.f22365a;
    }

    @Override // p188ld.r
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public E getReturnType() {
        E.a aVar = E.f22311a;
        Type genericReturnType = S().getGenericReturnType();
        l.f(genericReturnType, "getGenericReturnType(...)");
        return aVar.a(genericReturnType);
    }

    @Override // p188ld.z
    public List<F> getTypeParameters() {
        TypeVariable<Method>[] typeParameters = S().getTypeParameters();
        l.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    @Override // p188ld.r
    public List<B> h() {
        Type[] genericParameterTypes = S().getGenericParameterTypes();
        l.f(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = S().getParameterAnnotations();
        l.f(parameterAnnotations, "getParameterAnnotations(...)");
        return T(genericParameterTypes, parameterAnnotations, S().isVarArgs());
    }

    @Override // p188ld.r
    public InterfaceC2970b s() {
        Object defaultValue = S().getDefaultValue();
        if (defaultValue != null) {
            return AbstractC1773h.f22341b.a(defaultValue, null);
        }
        return null;
    }
}
