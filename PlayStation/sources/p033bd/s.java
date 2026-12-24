package p033bd;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.i;
import p188ld.j;
import p188ld.x;
import p277rc.C3181o;
import p323ud.c;

/* JADX INFO: compiled from: ReflectJavaClassifierType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends E implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f22359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f22360c;

    public s(Type reflectType) {
        i qVar;
        l.g(reflectType, "reflectType");
        this.f22359b = reflectType;
        Type typeR = R();
        if (typeR instanceof Class) {
            qVar = new q((Class) typeR);
        } else if (typeR instanceof TypeVariable) {
            qVar = new F((TypeVariable) typeR);
        } else {
            if (!(typeR instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeR.getClass() + "): " + typeR);
            }
            Type rawType = ((ParameterizedType) typeR).getRawType();
            l.e(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            qVar = new q((Class) rawType);
        }
        this.f22360c = qVar;
    }

    @Override // p188ld.j
    public List<x> G() {
        List<Type> listH = C1771f.h(R());
        E.a aVar = E.f22311a;
        ArrayList arrayList = new ArrayList(C3181o.w(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p033bd.E
    public Type R() {
        return this.f22359b;
    }

    @Override // p188ld.j
    public i c() {
        return this.f22360c;
    }

    @Override // p033bd.E, p188ld.InterfaceC2972d
    public InterfaceC2969a e(c fqName) {
        l.g(fqName, "fqName");
        return null;
    }

    @Override // p188ld.InterfaceC2972d
    public Collection<InterfaceC2969a> getAnnotations() {
        return C3181o.l();
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return false;
    }

    @Override // p188ld.j
    public String o() {
        return R().toString();
    }

    @Override // p188ld.j
    public boolean x() {
        Type typeR = R();
        if (!(typeR instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) typeR).getTypeParameters();
        l.f(typeParameters, "getTypeParameters(...)");
        return !(typeParameters.length == 0);
    }

    @Override // p188ld.j
    public String y() {
        throw new UnsupportedOperationException("Type not found: " + R());
    }
}
