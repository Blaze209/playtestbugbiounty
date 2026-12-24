package p033bd;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.f;
import p277rc.C3181o;

/* JADX INFO: compiled from: ReflectJavaArrayType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends E implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f22345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E f22346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Collection<InterfaceC2969a> f22347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f22348e;

    public m(Type reflectType) {
        E eA;
        l.g(reflectType, "reflectType");
        this.f22345b = reflectType;
        Type typeR = R();
        if (!(typeR instanceof GenericArrayType)) {
            if (typeR instanceof Class) {
                Class cls = (Class) typeR;
                if (cls.isArray()) {
                    E.a aVar = E.f22311a;
                    Class<?> componentType = cls.getComponentType();
                    l.f(componentType, "getComponentType(...)");
                    eA = aVar.a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + R().getClass() + "): " + R());
        }
        E.a aVar2 = E.f22311a;
        Type genericComponentType = ((GenericArrayType) typeR).getGenericComponentType();
        l.f(genericComponentType, "getGenericComponentType(...)");
        eA = aVar2.a(genericComponentType);
        this.f22346c = eA;
        this.f22347d = C3181o.l();
    }

    @Override // p033bd.E
    protected Type R() {
        return this.f22345b;
    }

    @Override // p188ld.f
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public E m() {
        return this.f22346c;
    }

    @Override // p188ld.InterfaceC2972d
    public Collection<InterfaceC2969a> getAnnotations() {
        return this.f22347d;
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return this.f22348e;
    }
}
