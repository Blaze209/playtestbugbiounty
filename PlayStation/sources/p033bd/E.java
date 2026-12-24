package p033bd;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.x;
import p323ud.b;
import p323ud.c;

/* JADX INFO: compiled from: ReflectJavaType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class E implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22311a = new a(null);

    /* JADX INFO: compiled from: ReflectJavaType.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final E a(Type type) {
            E mVar;
            l.g(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                mVar = new m(type);
            } else {
                mVar = type instanceof WildcardType ? new H((WildcardType) type) : new s(type);
            }
            return mVar;
        }

        private a() {
        }
    }

    protected abstract Type R();

    @Override // p188ld.InterfaceC2972d
    public InterfaceC2969a e(c fqName) {
        Object obj;
        Object next;
        b bVarF;
        l.g(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                bVarF = ((InterfaceC2969a) next).f();
            }
            return (InterfaceC2969a) obj;
        } while (!l.c(bVarF != null ? bVarF.a() : null, fqName));
        obj = next;
        return (InterfaceC2969a) obj;
    }

    public boolean equals(Object obj) {
        return (obj instanceof E) && l.c(R(), ((E) obj).R());
    }

    public int hashCode() {
        return R().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + R();
    }
}
