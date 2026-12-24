package p033bd;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p188ld.B;
import p188ld.k;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: ReflectJavaConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends y implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Constructor<?> f22361a;

    public t(Constructor<?> member) {
        l.g(member, "member");
        this.f22361a = member;
    }

    @Override // p033bd.y
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public Constructor<?> S() {
        return this.f22361a;
    }

    @Override // p188ld.z
    public List<F> getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = S().getTypeParameters();
        l.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    @Override // p188ld.k
    public List<B> h() {
        Type[] genericParameterTypes = S().getGenericParameterTypes();
        l.d(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return C3181o.l();
        }
        Class<?> declaringClass = S().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) C3175i.n(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = S().getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + S());
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            l.d(parameterAnnotations);
            parameterAnnotations = (Annotation[][]) C3175i.n(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
        }
        l.d(genericParameterTypes);
        l.d(parameterAnnotations);
        return T(genericParameterTypes, parameterAnnotations, S().isVarArgs());
    }
}
