package p081ed;

import Vc.AbstractC1181u;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1186z;
import Vc.y0;
import Wc.c;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p113gd.e;
import p128hd.g;
import p128hd.k;
import p188ld.C;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class V {
    public static final c a(k c10, C wildcardType) {
        c next;
        l.g(c10, "c");
        l.g(wildcardType, "wildcardType");
        if (wildcardType.C() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator<c> it = new g(c10, wildcardType, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            c cVar = next;
            for (p323ud.c cVar2 : B.f()) {
                if (l.c(cVar.d(), cVar2)) {
                    return next;
                }
            }
        }
        next = null;
        return next;
    }

    public static final boolean b(InterfaceC1163b memberDescriptor) {
        l.g(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof InterfaceC1186z) && l.c(memberDescriptor.H0(e.f35339a0), Boolean.TRUE);
    }

    public static final boolean c(D javaTypeEnhancementState) {
        l.g(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.c().invoke(B.e()) == O.STRICT;
    }

    public static final AbstractC1181u d(y0 y0Var) {
        l.g(y0Var, "<this>");
        AbstractC1181u abstractC1181uG = y.g(y0Var);
        l.f(abstractC1181uG, "toDescriptorVisibility(...)");
        return abstractC1181uG;
    }
}
