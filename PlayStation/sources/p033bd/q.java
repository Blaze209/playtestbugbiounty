package p033bd;

import Mc.f;
import Vc.x0;
import Vc.y0;
import Yd.i;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.g;
import p188ld.j;
import p188ld.w;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends u implements j, A, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f22352a;

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    /* synthetic */ class a extends C2925i implements Function1<Member, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f22353q = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "isSynthetic";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return D.b(Member.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p10) {
            l.g(p10, "p0");
            return Boolean.valueOf(p10.isSynthetic());
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    /* synthetic */ class b extends C2925i implements Function1<Constructor<?>, t> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f22354q = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return D.b(t.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Constructor;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final t invoke(Constructor<?> p10) {
            l.g(p10, "p0");
            return new t(p10);
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    /* synthetic */ class c extends C2925i implements Function1<Member, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f22355q = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "isSynthetic";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return D.b(Member.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p10) {
            l.g(p10, "p0");
            return Boolean.valueOf(p10.isSynthetic());
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    /* synthetic */ class d extends C2925i implements Function1<Field, w> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f22356q = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return D.b(w.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Field;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final w invoke(Field p10) {
            l.g(p10, "p0");
            return new w(p10);
        }
    }

    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    /* synthetic */ class e extends C2925i implements Function1<Method, z> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f22357q = new e();

        e() {
            super(1);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return D.b(z.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Method;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final z invoke(Method p10) {
            l.g(p10, "p0");
            return new z(p10);
        }
    }

    public q(Class<?> klass) {
        l.g(klass, "klass");
        this.f22352a = klass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R(Class cls) {
        String simpleName = cls.getSimpleName();
        l.f(simpleName, "getSimpleName(...)");
        return simpleName.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p323ud.f S(Class cls) {
        String simpleName = cls.getSimpleName();
        if (!p323ud.f.l(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return p323ud.f.j(simpleName);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(q qVar, Method method) {
        if (method.isSynthetic()) {
            return false;
        }
        if (qVar.B()) {
            l.d(method);
            if (qVar.d0(method)) {
                return false;
            }
        }
        return true;
    }

    private final boolean d0(Method method) {
        String name = method.getName();
        if (l.c(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            l.f(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (l.c(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // p188ld.g
    public boolean B() {
        return this.f22352a.isEnum();
    }

    @Override // p033bd.A
    public int E() {
        return this.f22352a.getModifiers();
    }

    @Override // p188ld.g
    public boolean F() throws IllegalAccessException, InvocationTargetException {
        Boolean boolF = C1767b.f22324a.f(this.f22352a);
        if (boolF != null) {
            return boolF.booleanValue();
        }
        return false;
    }

    @Override // p188ld.g
    public boolean I() {
        return this.f22352a.isInterface();
    }

    @Override // p188ld.g
    public p188ld.D J() {
        return null;
    }

    @Override // p188ld.g
    public i<j> O() throws IllegalAccessException, InvocationTargetException {
        Class<?>[] clsArrC = C1767b.f22324a.c(this.f22352a);
        if (clsArrC != null) {
            ArrayList arrayList = new ArrayList(clsArrC.length);
            for (Class<?> cls : clsArrC) {
                arrayList.add(new s(cls));
            }
            i<j> iVarW = C3181o.W(arrayList);
            if (iVarW != null) {
                return iVarW;
            }
        }
        return Yd.l.e();
    }

    @Override // p188ld.g
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public List<t> n() {
        Constructor<?>[] declaredConstructors = this.f22352a.getDeclaredConstructors();
        l.f(declaredConstructors, "getDeclaredConstructors(...)");
        return Yd.l.I(Yd.l.A(Yd.l.r(C3175i.u(declaredConstructors), a.f22353q), b.f22354q));
    }

    @Override // p033bd.j
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Class<?> w() {
        return this.f22352a;
    }

    @Override // p188ld.g
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public List<w> D() {
        Field[] declaredFields = this.f22352a.getDeclaredFields();
        l.f(declaredFields, "getDeclaredFields(...)");
        return Yd.l.I(Yd.l.A(Yd.l.r(C3175i.u(declaredFields), c.f22355q), d.f22356q));
    }

    @Override // p188ld.g
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public List<p323ud.f> L() {
        Class<?>[] declaredClasses = this.f22352a.getDeclaredClasses();
        l.f(declaredClasses, "getDeclaredClasses(...)");
        return Yd.l.I(Yd.l.B(Yd.l.r(C3175i.u(declaredClasses), n.f22349q), o.f22350q));
    }

    @Override // p188ld.g
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public List<z> N() {
        Method[] declaredMethods = this.f22352a.getDeclaredMethods();
        l.f(declaredMethods, "getDeclaredMethods(...)");
        return Yd.l.I(Yd.l.A(Yd.l.q(C3175i.u(declaredMethods), new p(this)), e.f22357q));
    }

    @Override // p188ld.g
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public q j() {
        Class<?> declaringClass = this.f22352a.getDeclaringClass();
        if (declaringClass != null) {
            return new q(declaringClass);
        }
        return null;
    }

    @Override // p188ld.g
    public p323ud.c d() {
        return C1771f.e(this.f22352a).a();
    }

    @Override // p188ld.InterfaceC2972d
    public /* bridge */ /* synthetic */ InterfaceC2969a e(p323ud.c cVar) {
        return e(cVar);
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && l.c(this.f22352a, ((q) obj).f22352a);
    }

    @Override // p188ld.InterfaceC2972d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p188ld.t
    public p323ud.f getName() {
        if (!this.f22352a.isAnonymousClass()) {
            p323ud.f fVarJ = p323ud.f.j(this.f22352a.getSimpleName());
            l.d(fVarJ);
            return fVarJ;
        }
        String name = this.f22352a.getName();
        l.f(name, "getName(...)");
        p323ud.f fVarJ2 = p323ud.f.j(Zd.l.R0(name, ".", null, 2, null));
        l.d(fVarJ2);
        return fVarJ2;
    }

    @Override // p188ld.z
    public List<F> getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f22352a.getTypeParameters();
        l.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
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
            return Modifier.isStatic(iE) ? Zc.c.f12813c : Zc.b.f12812c;
        }
        return Zc.a.f12811c;
    }

    public int hashCode() {
        return this.f22352a.hashCode();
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

    @Override // p188ld.g
    public Collection<w> k() {
        Object[] objArrD = C1767b.f22324a.d(this.f22352a);
        if (objArrD == null) {
            objArrD = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrD.length);
        for (Object obj : objArrD) {
            arrayList.add(new D(obj));
        }
        return arrayList;
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return false;
    }

    @Override // p188ld.g
    public boolean q() {
        return this.f22352a.isAnnotation();
    }

    @Override // p188ld.g
    public Collection<j> r() {
        if (l.c(this.f22352a, Object.class)) {
            return C3181o.l();
        }
        G g10 = new G(2);
        Type genericSuperclass = this.f22352a.getGenericSuperclass();
        g10.a(genericSuperclass != null ? genericSuperclass : Object.class);
        g10.b(this.f22352a.getGenericInterfaces());
        List listO = C3181o.o(g10.d(new Type[g10.c()]));
        ArrayList arrayList = new ArrayList(C3181o.w(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(new s((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p188ld.g
    public boolean t() throws IllegalAccessException, InvocationTargetException {
        Boolean boolE = C1767b.f22324a.e(this.f22352a);
        if (boolE != null) {
            return boolE.booleanValue();
        }
        return false;
    }

    public String toString() {
        return q.class.getName() + ": " + this.f22352a;
    }

    @Override // p188ld.g
    public boolean u() {
        return false;
    }

    @Override // p033bd.j, p188ld.InterfaceC2972d
    public C1772g e(p323ud.c fqName) {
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
