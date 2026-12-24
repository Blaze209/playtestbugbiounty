package Ad;

import Md.AbstractC0880f0;
import Md.U;
import Vc.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: ConstantValueFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f557a = new i();

    private i() {
    }

    private final C0655b c(List<?> list, I i10, Sc.m mVar) {
        List listP0 = C3181o.P0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            g gVarF = f(this, it.next(), null, 2, null);
            if (gVarF != null) {
                arrayList.add(gVarF);
            }
        }
        if (i10 == null) {
            return new C0655b(arrayList, new h(mVar));
        }
        AbstractC0880f0 abstractC0880f0O = i10.q().O(mVar);
        kotlin.jvm.internal.l.f(abstractC0880f0O, "getPrimitiveArrayKotlinType(...)");
        return new A(arrayList, abstractC0880f0O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U d(Sc.m mVar, I it) {
        kotlin.jvm.internal.l.g(it, "it");
        AbstractC0880f0 abstractC0880f0O = it.q().O(mVar);
        kotlin.jvm.internal.l.f(abstractC0880f0O, "getPrimitiveArrayKotlinType(...)");
        return abstractC0880f0O;
    }

    public static /* synthetic */ g f(i iVar, Object obj, I i10, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            i10 = null;
        }
        return iVar.e(obj, i10);
    }

    public final C0655b b(List<? extends g<?>> value, U type) {
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(type, "type");
        return new A(value, type);
    }

    public final g<?> e(Object obj, I i10) {
        if (obj instanceof Byte) {
            return new C0657d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new x(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new n(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new u(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C0658e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new m(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C0656c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new y((String) obj);
        }
        if (obj instanceof byte[]) {
            return c(C3175i.k0((byte[]) obj), i10, Sc.m.BYTE);
        }
        if (obj instanceof short[]) {
            return c(C3175i.r0((short[]) obj), i10, Sc.m.SHORT);
        }
        if (obj instanceof int[]) {
            return c(C3175i.o0((int[]) obj), i10, Sc.m.INT);
        }
        if (obj instanceof long[]) {
            return c(C3175i.p0((long[]) obj), i10, Sc.m.LONG);
        }
        if (obj instanceof char[]) {
            return c(C3175i.l0((char[]) obj), i10, Sc.m.CHAR);
        }
        if (obj instanceof float[]) {
            return c(C3175i.n0((float[]) obj), i10, Sc.m.FLOAT);
        }
        if (obj instanceof double[]) {
            return c(C3175i.m0((double[]) obj), i10, Sc.m.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return c(C3175i.s0((boolean[]) obj), i10, Sc.m.BOOLEAN);
        }
        if (obj == null) {
            return new v();
        }
        return null;
    }
}
