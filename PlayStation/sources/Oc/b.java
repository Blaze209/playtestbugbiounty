package Oc;

import Mc.e;
import Mc.o;
import Mc.p;
import Pc.U0;
import Pc.Y0;
import Vc.EnumC1167f;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: KTypesJvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\"\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LMc/o;", "LMc/d;", "b", "(LMc/o;)LMc/d;", "getJvmErasure$annotations", "(LMc/o;)V", "jvmErasure", "LMc/e;", "a", "(LMc/e;)LMc/d;", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final Mc.d<?> a(e eVar) {
        Object obj;
        Mc.d<?> dVarB;
        l.g(eVar, "<this>");
        if (eVar instanceof Mc.d) {
            return (Mc.d) eVar;
        }
        if (!(eVar instanceof p)) {
            throw new Y0("Cannot calculate JVM erasure for type: " + eVar);
        }
        List<o> upperBounds = ((p) eVar).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            o oVar = (o) next;
            l.e(oVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC1169h interfaceC1169hT = ((U0) oVar).getType().N0().t();
            InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
            if (interfaceC1166e != null && interfaceC1166e.i() != EnumC1167f.INTERFACE && interfaceC1166e.i() != EnumC1167f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        o oVar2 = (o) obj;
        if (oVar2 == null) {
            oVar2 = (o) C3181o.i0(upperBounds);
        }
        return (oVar2 == null || (dVarB = b(oVar2)) == null) ? D.b(Object.class) : dVarB;
    }

    public static final Mc.d<?> b(o oVar) {
        Mc.d<?> dVarA;
        l.g(oVar, "<this>");
        e eVarC = oVar.c();
        if (eVarC != null && (dVarA = a(eVarC)) != null) {
            return dVarA;
        }
        throw new Y0("Cannot calculate JVM erasure for type: " + oVar);
    }
}
