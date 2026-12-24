package Oc;

import Mc.g;
import Pc.A;
import Pc.j1;
import Qc.h;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: KCallablesJvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\",\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LMc/c;", "", "value", "a", "(LMc/c;)Z", "setAccessible", "(LMc/c;Z)V", "isAccessible", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    public static final boolean a(Mc.c<?> cVar) {
        h<?> hVarS;
        l.g(cVar, "<this>");
        if (cVar instanceof Mc.h) {
            Mc.l lVar = (Mc.l) cVar;
            Field fieldB = c.b(lVar);
            if (!(fieldB != null ? fieldB.isAccessible() : true)) {
                return false;
            }
            Method methodC = c.c(lVar);
            if (!(methodC != null ? methodC.isAccessible() : true)) {
                return false;
            }
            Method methodE = c.e((Mc.h) cVar);
            if (!(methodE != null ? methodE.isAccessible() : true)) {
                return false;
            }
        } else if (cVar instanceof Mc.l) {
            Mc.l lVar2 = (Mc.l) cVar;
            Field fieldB2 = c.b(lVar2);
            if (!(fieldB2 != null ? fieldB2.isAccessible() : true)) {
                return false;
            }
            Method methodC2 = c.c(lVar2);
            if (!(methodC2 != null ? methodC2.isAccessible() : true)) {
                return false;
            }
        } else if (cVar instanceof Mc.l.b) {
            Field fieldB3 = c.b(((Mc.l.b) cVar).h());
            if (!(fieldB3 != null ? fieldB3.isAccessible() : true)) {
                return false;
            }
            Method methodD = c.d((g) cVar);
            if (!(methodD != null ? methodD.isAccessible() : true)) {
                return false;
            }
        } else if (cVar instanceof Mc.h.a) {
            Field fieldB4 = c.b(((Mc.h.a) cVar).h());
            if (!(fieldB4 != null ? fieldB4.isAccessible() : true)) {
                return false;
            }
            Method methodD2 = c.d((g) cVar);
            if (!(methodD2 != null ? methodD2.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(cVar instanceof g)) {
                throw new UnsupportedOperationException("Unknown callable: " + cVar + " (" + cVar.getClass() + ')');
            }
            g gVar = (g) cVar;
            Method methodD3 = c.d(gVar);
            if (!(methodD3 != null ? methodD3.isAccessible() : true)) {
                return false;
            }
            A<?> aB = j1.b(cVar);
            Member memberB = (aB == null || (hVarS = aB.S()) == null) ? null : hVarS.b();
            AccessibleObject accessibleObject = memberB instanceof AccessibleObject ? (AccessibleObject) memberB : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            Constructor constructorA = c.a(gVar);
            if (!(constructorA != null ? constructorA.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }
}
